# تولید فایل‌های صوتی آفلاین یوزی (Fenrir)

این ابزار روی کامپیوتر یا سرور (خارج از محدودیت شبکه‌ای گوشی) تمام **۶۳ جمله ثابت هسته‌ای** یوزی را با همان مدل `gemini-3.8-flash-tts`، صدای `Fenrir` و زبان فارسی `fa-IR` تولید می‌کند و داخل پوشه زیر می‌ریزد:

```
app/src/main/assets/yoozi_voice/
```

اپ اندروید به‌صورت خودکار تمام فایل‌های `.ogg`، `.m4a`، `.mp3` یا `.wav` داخل این پوشه را می‌شناسد و بدون نیاز به اینترنت، Firebase یا App Check پخش می‌کند.

## مراحل اجرا

1. متغیر محیطی `GEMINI_API_KEY` را تنظیم کن (کلید را هیچ‌وقت داخل کد ننویس):
   ```bash
   export GEMINI_API_KEY="YOUR_KEY"
   ```
2. (پیشنهادی برای حجم کم APK) مطمئن شو `ffmpeg` نصب است تا فایل‌ها به OGG Opus حدود ۲۸ کیلوبیت بر ثانیه فشرده شوند (مجموع کل ۶۳ فایل حدود ۱.۵ تا ۲ مگابایت).
3. اسکریپت را اجرا کن:
   ```bash
   python3 tools/yoozi_voice/generate_yoozi_voice.py
   ```
   اگر `ffmpeg` نصب نباشد، فایل‌ها به‌صورت خودکار با پسوند `.wav` ذخیره می‌شوند و اپ همان‌ها را هم پخش می‌کند.
4. پروژه را دوباره بیلد بگیر و APK را نصب کن.

## نکات
- برای پیش‌نمایش لیست فایل‌ها بدون مصرف API:
  ```bash
  python3 tools/yoozi_voice/generate_yoozi_voice.py --dry-run
  ```
- برای تولید فقط چند فایل خاص:
  ```bash
  python3 tools/yoozi_voice/generate_yoozi_voice.py --only yoozi_welcome_main,praise_01
  ```
