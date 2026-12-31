#!/usr/bin/env python3
"""
Generate bundled offline Persian voice clips for Yoozi using Gemini 3.8 Flash TTS (voice: Fenrir).

Requirements:
  - Python 3.9+ (uses only stdlib; no pip packages needed)
  - GEMINI_API_KEY set in environment (never hardcode API keys!)
  - Optional: ffmpeg installed to compress WAV -> compact OGG Opus (28 kbps mono)

Usage:
  export GEMINI_API_KEY="YOUR_KEY"
  python3 tools/yoozi_voice/generate_yoozi_voice.py

Options:
  --manifest PATH   Path to manifest JSON (default: tools/yoozi_voice/yoozi_voice_manifest.json)
  --output DIR      Output directory (default: app/src/main/assets/yoozi_voice)
  --only id1,id2    Generate only specific clip IDs
  --format ogg|wav  Output format (default: ogg if ffmpeg is installed, otherwise wav)
  --overwrite       Regenerate files even if they already exist
  --delay SEC       Delay between API calls (default: 1.0)
  --dry-run         List clips without calling the API
"""

from __future__ import annotations

import argparse
import base64
import http.client
import json
import os
import shutil
import struct
import subprocess
import sys
import tempfile
import time
import urllib.error
import urllib.request
from pathlib import Path


def is_riff_wav(data: bytes) -> bool:
    return len(data) >= 12 and data[:4] == b"RIFF" and data[8:12] == b"WAVE"


def parse_wav_pcm(data: bytes) -> tuple[int, int, int, bytes] | None:
    if not is_riff_wav(data):
        return None
    offset = 12
    sample_rate = 24000
    channels = 1
    bits = 16
    while offset + 8 <= len(data):
        chunk_id = data[offset : offset + 4]
        chunk_size = struct.unpack_from("<I", data, offset + 4)[0]
        body_start = offset + 8
        if body_start > len(data):
            return None
        if chunk_id == b"fmt " and body_start + 16 <= len(data):
            channels = max(1, struct.unpack_from("<H", data, body_start + 2)[0])
            sample_rate = max(8000, struct.unpack_from("<I", data, body_start + 4)[0])
            bits = max(8, struct.unpack_from("<H", data, body_start + 14)[0])
        elif chunk_id == b"data":
            safe_len = min(chunk_size, len(data) - body_start)
            return sample_rate, channels, bits, data[body_start : body_start + safe_len]
        padded = chunk_size + (chunk_size % 2)
        offset = body_start + padded
    return None


def wrap_pcm_as_wav(pcm_bytes: bytes, sample_rate: int = 24000, channels: int = 1, bits: int = 16) -> bytes:
    byte_rate = sample_rate * channels * bits // 8
    block_align = channels * bits // 8
    data_size = len(pcm_bytes)
    header = struct.pack(
        "<4sI4s4sIHHIIHH4sI",
        b"RIFF",
        36 + data_size,
        b"WAVE",
        b"fmt ",
        16,
        1,
        channels,
        sample_rate,
        byte_rate,
        block_align,
        bits,
        b"data",
        data_size,
    )
    return header + pcm_bytes


def merge_audio_parts_to_wav(raw_parts: list[bytes], mime_type: str) -> bytes:
    if len(raw_parts) == 1 and is_riff_wav(raw_parts[0]):
        return raw_parts[0]

    if len(raw_parts) > 1 and all(is_riff_wav(part) for part in raw_parts):
        parsed = [parse_wav_pcm(part) for part in raw_parts]
        valid = [item for item in parsed if item is not None]
        if valid:
            sample_rate, channels, bits, _ = valid[0]
            merged_pcm = b"".join(item[3] for item in valid)
            if merged_pcm:
                return wrap_pcm_as_wav(merged_pcm, sample_rate=sample_rate, channels=channels, bits=bits)
        return raw_parts[0]

    merged = b"".join(raw_parts)
    if is_riff_wav(merged):
        return merged

    sample_rate = 24000
    if "rate=" in mime_type:
        try:
            sample_rate = int(mime_type.split("rate=")[1].split(";")[0].strip())
        except ValueError:
            sample_rate = 24000
    return wrap_pcm_as_wav(merged, sample_rate=sample_rate)


def redact_secret(text: str, api_key: str) -> str:
    if api_key and api_key in text:
        return text.replace(api_key, "***")
    return text


def should_retry_without_speech_metadata(http_code: int, err_body: str) -> bool:
    if http_code != 400:
        return False
    lower = err_body.lower()
    return any(
        token in lower
        for token in ("speechmetadata", "speech_metadata", "unknown name", "invalid json payload")
    )


def send_tts_request(
    api_key: str,
    model: str,
    voice: str,
    language_code: str,
    style: str | None,
    text: str,
) -> dict:
    url = f"https://generativelanguage.googleapis.com/v1beta/models/{model}:generateContent"
    part: dict = {"text": text}
    if style:
        part["speechMetadata"] = {"style": style}

    payload = {
        "contents": [
            {
                "role": "user",
                "parts": [part],
            }
        ],
        "generationConfig": {
            "responseModalities": ["AUDIO"],
            "speechConfig": {
                "voiceConfig": {"prebuiltVoiceConfig": {"voiceName": voice}},
                "languageCode": language_code,
            },
        },
    }
    data = json.dumps(payload, ensure_ascii=False).encode("utf-8")
    req = urllib.request.Request(
        url,
        data=data,
        headers={
            "Content-Type": "application/json; charset=utf-8",
            "x-goog-api-key": api_key,
        },
        method="POST",
    )
    with urllib.request.urlopen(req, timeout=60) as resp:
        return json.loads(resp.read().decode("utf-8"))


RETRYABLE_HTTP_CODES = {500, 502, 503, 504}
FATAL_HTTP_CODES = {401, 403, 404}


class QuotaExceededError(RuntimeError):
    """Raised when the Gemini API returns HTTP 429 quota/rate-limit exhaustion."""

    def __init__(self, message: str, retry_after: str | None = None, quota_hint: str = ""):
        super().__init__(message)
        self.retry_after = retry_after
        self.quota_hint = quota_hint


class FatalApiError(RuntimeError):
    """Raised on non-retryable auth/model errors (401, 403, 404) to stop batch hammering."""


class LocalConversionError(RuntimeError):
    """Raised on local audio conversion, encoding, or file write errors (not Google API errors)."""


def classify_429(err_body: str, retry_after: str | None) -> str:
    lower = err_body.lower()
    if any(tok in lower for tok in ("perday", "per day", "daily", "requests_per_day", "rpd")):
        return "daily quota exhausted (retry after daily reset)"
    if any(tok in lower for tok in ("perminute", "per minute", "rpm", "rate limit", "ratelimit")):
        hint = "per-minute rate limit (increase delay_seconds)"
        if retry_after:
            hint += f"; Retry-After={retry_after}s"
        return hint
    if retry_after:
        return f"quota/rate limit; Retry-After={retry_after}s"
    return "quota/rate limit reached (check RPM/RPD quota in AI Studio / Google Cloud)"


def verify_output_file(path: Path, fmt: str) -> tuple[bool, str]:
    if not path.exists():
        return False, "missing"
    size = path.stat().st_size
    if size <= 200:
        return False, f"too small ({size} B)"
    with path.open("rb") as fh:
        header = fh.read(64)
    if fmt == "ogg":
        if len(header) < 4 or header[:4] != b"OggS":
            return False, "invalid OGG header"
        if b"OpusHead" not in header:
            return False, "missing OpusHead header"
    elif fmt == "wav":
        if not is_riff_wav(header):
            return False, "invalid WAV header"
    return True, f"{size} B"


def verify_manifest_outputs(clips: list[dict], output_dir: Path, fmt: str) -> tuple[int, list[str]]:
    invalid: list[str] = []
    total_bytes = 0
    for clip in clips:
        cid = clip["id"]
        dest = output_dir / f"{cid}.{fmt}"
        ok, detail = verify_output_file(dest, fmt)
        if not ok:
            invalid.append(f"{dest.name} ({detail})")
        else:
            total_bytes += dest.stat().st_size
    total_mb = total_bytes / (1024 * 1024)
    valid_count = len(clips) - len(invalid)
    print(f"Verification: {valid_count}/{len(clips)} valid .{fmt} files | Total size: {total_mb:.2f} MB")
    return total_bytes, invalid


def synthesize_clip(
    api_key: str,
    model: str,
    voice: str,
    language_code: str,
    style: str | None,
    text: str,
    max_attempts: int = 3,
    speech_metadata_state: dict[str, bool] | None = None,
) -> tuple[list[bytes], str]:
    body: dict | None = None
    last_error: Exception | None = None
    use_style = style if (speech_metadata_state is None or speech_metadata_state.get("enabled", True)) else None

    for attempt in range(1, max_attempts + 1):
        try:
            body = send_tts_request(api_key, model, voice, language_code, use_style, text)
            break
        except urllib.error.HTTPError as e:
            err_body = redact_secret(e.read().decode("utf-8", errors="replace")[:400], api_key)
            retry_after = e.headers.get("Retry-After") if e.headers else None
            if e.code == 429:
                raise QuotaExceededError(
                    f"HTTP 429: {err_body}",
                    retry_after=retry_after,
                    quota_hint=classify_429(err_body, retry_after),
                ) from e
            if e.code in FATAL_HTTP_CODES:
                raise FatalApiError(f"HTTP {e.code}: {err_body}") from e
            if use_style and should_retry_without_speech_metadata(e.code, err_body):
                print("         INFO Retrying without speechMetadata (disabling it for remaining clips)...", flush=True)
                if speech_metadata_state is not None:
                    speech_metadata_state["enabled"] = False
                use_style = None
                try:
                    body = send_tts_request(api_key, model, voice, language_code, None, text)
                    break
                except urllib.error.HTTPError as retry_err:
                    retry_body = redact_secret(retry_err.read().decode("utf-8", errors="replace")[:400], api_key)
                    retry_after_2 = retry_err.headers.get("Retry-After") if retry_err.headers else None
                    if retry_err.code == 429:
                        raise QuotaExceededError(
                            f"HTTP 429: {retry_body}",
                            retry_after=retry_after_2,
                            quota_hint=classify_429(retry_body, retry_after_2),
                        ) from retry_err
                    if retry_err.code in FATAL_HTTP_CODES:
                        raise FatalApiError(f"HTTP {retry_err.code}: {retry_body}") from retry_err
                    if retry_err.code in RETRYABLE_HTTP_CODES and attempt < max_attempts:
                        wait_s = 3 * attempt
                        print(f"         WARN HTTP {retry_err.code}; waiting {wait_s}s (attempt {attempt}/{max_attempts})", flush=True)
                        time.sleep(wait_s)
                        last_error = RuntimeError(f"HTTP {retry_err.code}: {retry_body}")
                        continue
                    raise RuntimeError(f"HTTP {retry_err.code}: {retry_body}") from retry_err
            elif e.code in RETRYABLE_HTTP_CODES and attempt < max_attempts:
                wait_s = 3 * attempt
                print(f"         WARN HTTP {e.code}; waiting {wait_s}s (attempt {attempt}/{max_attempts})", flush=True)
                time.sleep(wait_s)
                last_error = RuntimeError(f"HTTP {e.code}: {err_body}")
                continue
            else:
                raise RuntimeError(f"HTTP {e.code}: {err_body}") from e
        except (urllib.error.URLError, TimeoutError, ConnectionError, http.client.HTTPException) as e:
            msg = redact_secret(str(e), api_key)
            if attempt < max_attempts:
                wait_s = 3 * attempt
                print(f"         WARN Network error; waiting {wait_s}s (attempt {attempt}/{max_attempts})", flush=True)
                time.sleep(wait_s)
                last_error = RuntimeError(f"Network error: {msg}")
                continue
            raise RuntimeError(f"Network error: {msg}") from e

    if body is None:
        raise last_error or RuntimeError("Empty response after retries")

    candidates = body.get("candidates") or []
    parts = (((candidates[0] if candidates else {}).get("content") or {}).get("parts")) or []
    audio_parts = [p["inlineData"] for p in parts if "inlineData" in p and p["inlineData"].get("data")]
    if not audio_parts:
        raise RuntimeError(f"No inlineData audio returned for text: {text[:40]!r}")

    mime_type = str(audio_parts[0].get("mimeType") or "audio/wav").lower()
    raw_parts = [base64.b64decode(p["data"]) for p in audio_parts]
    return raw_parts, mime_type


def convert_to_ogg_opus(wav_bytes: bytes, dest: Path) -> None:
    tmp_wav_path: Path | None = None
    tmp_ogg_path: Path | None = None
    try:
        with tempfile.NamedTemporaryFile(suffix=".wav", delete=False) as tmp_wav:
            tmp_wav.write(wav_bytes)
            tmp_wav_path = Path(tmp_wav.name)
        with tempfile.NamedTemporaryFile(dir=dest.parent, suffix=".ogg.tmp", delete=False) as tmp_ogg:
            tmp_ogg_path = Path(tmp_ogg.name)
        proc = subprocess.run(
            [
                "ffmpeg",
                "-y",
                "-loglevel",
                "error",
                "-i",
                str(tmp_wav_path),
                "-ac",
                "1",
                "-c:a",
                "libopus",
                "-b:a",
                "28k",
                "-vbr",
                "on",
                "-application",
                "voip",
                "-f",
                "ogg",
                str(tmp_ogg_path),
            ],
            capture_output=True,
            text=True,
        )
        if proc.returncode != 0:
            detail = (proc.stderr or proc.stdout or f"exit code {proc.returncode}").strip()[:400]
            raise LocalConversionError(f"FFmpeg conversion failed: {detail}")
        ok, detail = verify_output_file(tmp_ogg_path, "ogg")
        if not ok:
            raise LocalConversionError(f"Encoded OGG verification failed: {detail}")
        os.replace(tmp_ogg_path, dest)
        tmp_ogg_path = None
    except LocalConversionError:
        raise
    except OSError as exc:
        raise LocalConversionError(f"Local FFmpeg/IO error: {exc}") from exc
    finally:
        if tmp_wav_path is not None:
            tmp_wav_path.unlink(missing_ok=True)
        if tmp_ogg_path is not None:
            tmp_ogg_path.unlink(missing_ok=True)


def main() -> int:
    parser = argparse.ArgumentParser(description="Generate offline Yoozi voice assets.")
    parser.add_argument("--manifest", default="tools/yoozi_voice/yoozi_voice_manifest.json")
    parser.add_argument("--model", default="", help="Override TTS model ID without editing manifest")
    parser.add_argument("--output", default="")
    parser.add_argument("--only", default="", help="Comma-separated clip IDs to generate")
    parser.add_argument("--format", choices=["auto", "ogg", "wav"], default="auto")
    parser.add_argument("--overwrite", action="store_true")
    parser.add_argument("--delay", type=float, default=1.5)
    parser.add_argument(
        "--max-consecutive-failures",
        type=int,
        default=3,
        help="Stop batch cleanly after this many consecutive non-429 failures (default: 3; 0 disables)",
    )
    parser.add_argument("--allow-partial", action="store_true", help="Exit 0 when some clips remain missing (e.g., after HTTP 429 quota limit)")
    parser.add_argument("--verify-only", action="store_true", help="Validate existing output files without calling the API")
    parser.add_argument("--dry-run", action="store_true")
    args = parser.parse_args()

    manifest_path = Path(args.manifest)
    manifest = json.loads(manifest_path.read_text(encoding="utf-8"))
    model = args.model.strip() or manifest["model"]
    voice = manifest["voice"]
    language_code = manifest["language_code"]
    style = manifest["style"]
    output_dir = Path(args.output or manifest["output_dir"])
    clips = manifest["clips"]

    if args.only.strip():
        allowed = {x.strip() for x in args.only.split(",") if x.strip()}
        clips = [c for c in clips if c["id"] in allowed]
        if not clips:
            print(f"Error: No clips matched --only={args.only!r}", file=sys.stderr)
            return 2

    has_ffmpeg = shutil.which("ffmpeg") is not None
    fmt = "ogg" if (args.format == "ogg" or (args.format == "auto" and has_ffmpeg)) else "wav"
    if fmt == "ogg" and not has_ffmpeg and not args.verify_only and not args.dry_run:
        print("Error: --format ogg requires ffmpeg in PATH.", file=sys.stderr)
        return 2

    print(
        f"Manifest: {manifest_path} ({len(clips)} clips) | "
        f"Model: {model} | Voice: {voice} | Lang: {language_code} | Format: {fmt}"
    )
    if args.dry_run:
        for c in clips:
            print(f"  - {c['id']}.{fmt}: {c['text']}")
        return 0

    if args.verify_only:
        _, invalid = verify_manifest_outputs(clips, output_dir, fmt)
        missing = [item for item in invalid if "(missing)" in item]
        corrupt = [item for item in invalid if "(missing)" not in item]
        if corrupt:
            print("Corrupt existing files:", ", ".join(corrupt), file=sys.stderr)
            return 1
        if missing:
            print(f"Missing files ({len(missing)}): " + ", ".join(missing))
            if not args.allow_partial:
                return 1
        return 0

    api_key = os.environ.get("GEMINI_API_KEY", "").strip()
    if not api_key:
        print("Error: GEMINI_API_KEY environment variable is not set.", file=sys.stderr)
        return 2

    output_dir.mkdir(parents=True, exist_ok=True)
    generated = 0
    already_valid: list[str] = []
    pending_clips: list[dict] = []
    for clip in clips:
        dest = output_dir / f"{clip['id']}.{fmt}"
        if not args.overwrite:
            existing_ok, _ = verify_output_file(dest, fmt)
            if existing_ok:
                already_valid.append(dest.name)
                continue
        pending_clips.append(clip)

    skipped = len(already_valid)
    print(
        f"Pre-scan: {skipped}/{len(clips)} already valid (preserved, skipped) | "
        f"{len(pending_clips)} pending to generate"
    )
    if already_valid and skipped <= 20:
        print("Preserved valid files: " + ", ".join(already_valid))

    api_failed: list[str] = []
    local_failed: list[str] = []
    quota_hit = False
    quota_hint = ""
    fatal_error: str | None = None
    local_error: str | None = None
    consecutive_api_failures = 0
    stopped_by_failures = False
    speech_metadata_state = {"enabled": bool(style)}

    for idx, clip in enumerate(pending_clips, start=1):
        cid = clip["id"]
        text = clip["text"].strip()
        dest = output_dir / f"{cid}.{fmt}"

        print(f"[{idx}/{len(pending_clips)}] GEN  {dest.name} ...", flush=True)
        try:
            raw_parts, mime_type = synthesize_clip(
                api_key,
                model,
                voice,
                language_code,
                style,
                text,
                speech_metadata_state=speech_metadata_state,
            )
            try:
                wav_bytes = merge_audio_parts_to_wav(raw_parts, mime_type)
                if fmt == "ogg":
                    convert_to_ogg_opus(wav_bytes, dest)
                else:
                    with tempfile.NamedTemporaryFile(dir=dest.parent, suffix=".wav.tmp", delete=False) as tmp_out:
                        tmp_out.write(wav_bytes)
                        tmp_out_path = Path(tmp_out.name)
                    try:
                        ok_tmp, detail_tmp = verify_output_file(tmp_out_path, "wav")
                        if not ok_tmp:
                            raise LocalConversionError(f"Encoded WAV verification failed: {detail_tmp}")
                        os.replace(tmp_out_path, dest)
                    finally:
                        tmp_out_path.unlink(missing_ok=True)
                ok, detail = verify_output_file(dest, fmt)
                if not ok:
                    dest.unlink(missing_ok=True)
                    raise LocalConversionError(f"Output verification failed: {detail}")
            except LocalConversionError:
                raise
            except Exception as conv_exc:
                raise LocalConversionError(f"Local audio processing failed: {conv_exc}") from conv_exc
            print(f"         OK   ({max(1, dest.stat().st_size // 1024)} KB)")
            generated += 1
            consecutive_api_failures = 0
        except QuotaExceededError as exc:
            if not (dest.exists() and verify_output_file(dest, fmt)[0]):
                dest.unlink(missing_ok=True)
            quota_hit = True
            quota_hint = exc.quota_hint
            print(
                f"         STOP [API] Quota limit reached (HTTP 429) on {cid}: {redact_secret(str(exc), api_key)}",
                file=sys.stderr,
            )
            if quota_hint:
                print(f"         HINT {quota_hint}", file=sys.stderr)
            print("Stopping generation gracefully so valid files can be verified and saved.", flush=True)
            break
        except FatalApiError as exc:
            if not (dest.exists() and verify_output_file(dest, fmt)[0]):
                dest.unlink(missing_ok=True)
            fatal_error = redact_secret(str(exc), api_key)
            print(f"         STOP [API] Fatal API error on {cid}: {fatal_error}", file=sys.stderr)
            print("Stopping immediately to avoid wasting API requests.", flush=True)
            break
        except LocalConversionError as exc:
            if not (dest.exists() and verify_output_file(dest, fmt)[0]):
                dest.unlink(missing_ok=True)
            local_error = redact_secret(str(exc), api_key)
            local_failed.append(cid)
            print(
                f"         STOP [LOCAL] Audio conversion/write error on {cid} (not a Google API error): {local_error}",
                file=sys.stderr,
            )
            print("Stopping immediately so no more API requests are wasted until local conversion is fixed.", flush=True)
            break
        except Exception as exc:
            if not (dest.exists() and verify_output_file(dest, fmt)[0]):
                dest.unlink(missing_ok=True)
            print(f"         FAIL [API] {cid}: {redact_secret(str(exc), api_key)}", file=sys.stderr)
            api_failed.append(cid)
            consecutive_api_failures += 1
            if args.max_consecutive_failures > 0 and consecutive_api_failures >= args.max_consecutive_failures:
                stopped_by_failures = True
                print(
                    f"         STOP [API] {consecutive_api_failures} consecutive API failures reached; stopping to protect API quota.",
                    file=sys.stderr,
                )
                break

        if idx < len(pending_clips) and args.delay > 0:
            time.sleep(args.delay)

    print(
        f"\nDone. generated={generated}, skipped={skipped}, api_failed={len(api_failed)}, "
        f"local_failed={len(local_failed)}, quota_hit={quota_hit}, "
        f"stopped_by_failures={stopped_by_failures}, fatal_error={bool(fatal_error)}"
    )
    _, invalid = verify_manifest_outputs(clips, output_dir, fmt)
    missing = [item for item in invalid if "(missing)" in item]
    corrupt = [item for item in invalid if "(missing)" not in item]

    summary_path = os.environ.get("GITHUB_STEP_SUMMARY", "").strip()
    if summary_path:
        valid_count = len(clips) - len(invalid)
        status_note = (
            "Complete"
            if not invalid
            else (
                f"Stopped (local conversion error: {local_error})"
                if local_error
                else (
                    f"Stopped (HTTP 429: {quota_hint})"
                    if quota_hit and quota_hint
                    else (
                        "Stopped (HTTP 429 quota reached)"
                        if quota_hit
                        else (
                            f"Stopped (fatal API error: {fatal_error})"
                            if fatal_error
                            else (
                                f"Stopped ({consecutive_api_failures} consecutive API failures; quota protected)"
                                if stopped_by_failures
                                else "Partial (some clips remaining)"
                            )
                        )
                    )
                )
            )
        )
        lines = [
            "### Yoozi Voice Generation Summary",
            f"- **Model:** `{model}` | **Voice:** `{voice}` | **Lang:** `{language_code}` | **Format:** `{fmt}`",
            f"- **Status:** {status_note}",
            f"- **Valid files ready:** {valid_count}/{len(clips)}",
            f"- **Generated this run:** {generated} | **Skipped (already valid):** {skipped} | **Missing:** {len(missing)} | **API failed:** {len(api_failed)} | **Local failed:** {len(local_failed)}",
        ]
        if missing:
            lines.append("- **Next step:** Run the workflow again after quota resets (or fix the reported error) to generate only the missing clips.")
        with open(summary_path, "a", encoding="utf-8") as fh:
            fh.write("\n".join(lines) + "\n")

    if corrupt:
        print("Corrupt files:", ", ".join(corrupt), file=sys.stderr)
        return 1
    if local_error:
        print("Local failed IDs:", ", ".join(local_failed), file=sys.stderr)
        return 1
    if fatal_error:
        return 1
    if api_failed:
        print("API failed IDs:", ", ".join(api_failed), file=sys.stderr)
        if not args.allow_partial:
            return 1
    if quota_hit and args.allow_partial:
        return 0
    if missing and not args.allow_partial:
        print("Missing files:", ", ".join(missing), file=sys.stderr)
        return 1
    if quota_hit:
        return 1
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
