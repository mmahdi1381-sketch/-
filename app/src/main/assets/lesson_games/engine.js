/* Panjomestan Offline Lesson Game Engine — 8 interactive game mechanics + Web Audio SFX */
(function () {
  "use strict";

  const GAME_TYPE_META = {
    memory: { label: "بازی حافظه تصویری و مفهومی", icon: "🃏", color: "#F28C38" },
    match:  { label: "تطبیق مفاهیم و تعریف‌ها", icon: "🔗", color: "#20B8B0" },
    word:   { label: "کشف کلمه و حروف درهم", icon: "🧩", color: "#8B5CF6" },
    order:  { label: "پازل و جورچین ترتیب", icon: "📶", color: "#2563EB" },
    sort:   { label: "دسته‌بندی و مرتب‌سازی سریع", icon: "🗂️", color: "#0D9488" },
    blank:  { label: "جای خالی و تکمیل نکته", icon: "✍️", color: "#D97706" },
    speed:  { label: "چالش سرعت و دقت", icon: "⚡", color: "#E11D48" },
    quiz:   { label: "مسابقه و آزمون تعاملی", icon: "🏆", color: "#173B67" }
  };

  const SUBJECT_META = {
    MATH:    { label: "ریاضی", accent: "#20B8B0" },
    SCIENCE: { label: "علوم تجربی", accent: "#22A559" },
    PERSIAN: { label: "فارسی", accent: "#E05656" },
    SOCIAL:  { label: "مطالعات اجتماعی", accent: "#F28C38" },
    HEDIEHA: { label: "هدیه‌های آسمان", accent: "#2563EB" },
    ART:     { label: "هنر", accent: "#9333EA" }
  };

  const PRAISE = [
    "آفرین قهرمان! خیلی تمیز زدی! 🌟",
    "هورا! مغزت مثل برق کار می‌کنه! ⚡",
    "یوزی برات دست می‌زنه! فوق‌العاده بود! 🎉",
    "دقیقاً درسته! چه دقتی! 👏",
    "شاهکار کردی! برو بریم بعدی! 🚀"
  ];

  const ENCOURAGE = [
    "اشکالی نداره، با هم یاد می‌گیریم! 💪",
    "نزدیک بود! به نکته یوزی دقت کن. 😊",
    "دوباره تلاش کن، تو می‌تونی! ✨"
  ];

  const PERSIAN_DIGITS = ["۰","۱","۲","۳","۴","۵","۶","۷","۸","۹"];
  const OPTION_LETTERS = ["الف", "ب", "ج", "د"];

  function toFa(n) {
    return String(n ?? "").replace(/\d/g, d => PERSIAN_DIGITS[+d]);
  }

  function escapeHtml(s) {
    return String(s ?? "")
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;")
      .replace(/'/g, "&#39;");
  }

  function formatMathText(raw) {
    const escaped = escapeHtml(toFa(raw));
    return escaped
      .replace(/\[([0-9۰-۹]+)\s+([^\[\]\/]+)\/([^\[\]\/]+)\]/g, function (_, whole, num, den) {
        return '<span class="mixed"><span class="whole">' + whole + '</span><span class="frac"><span class="num">' + num + '</span><span class="den">' + den + '</span></span></span>';
      })
      .replace(/\[([^\[\]\/]+)\/([^\[\]\/]+)\]/g, function (_, num, den) {
        return '<span class="frac"><span class="num">' + num + '</span><span class="den">' + den + '</span></span>';
      });
  }

  function hasMathMarkup(s) {
    return /\[[^\[\]\/]+\/[^\[\]\/]+\]/.test(String(s || ""));
  }

  function renderRich(s) {
    if (!s) return "";
    if (hasMathMarkup(s)) {
      return '<span class="math-expr">' + formatMathText(s) + '</span>';
    }
    return formatMathText(s);
  }

  function shuffle(arr) {
    const a = arr.slice();
    for (let i = a.length - 1; i > 0; i--) {
      const j = Math.floor(Math.random() * (i + 1));
      [a[i], a[j]] = [a[j], a[i]];
    }
    return a;
  }

  function pick(arr) {
    return arr[Math.floor(Math.random() * arr.length)];
  }

  // Web Audio API Sound Synthesizer (100% offline, zero external files)
  let audioCtx = null;
  let soundEnabled = true;

  function ensureAudio() {
    if (!audioCtx && (window.AudioContext || window.webkitAudioContext)) {
      try {
        audioCtx = new (window.AudioContext || window.webkitAudioContext)();
      } catch (_) {}
    }
    if (audioCtx && audioCtx.state === "suspended") {
      try { audioCtx.resume(); } catch (_) {}
    }
  }

  function playTone(freq, dur, type, gainVal, delay) {
    if (!soundEnabled) return;
    ensureAudio();
    if (!audioCtx) return;
    try {
      const t = audioCtx.currentTime + (delay || 0);
      const osc = audioCtx.createOscillator();
      const gain = audioCtx.createGain();
      osc.type = type || "triangle";
      osc.frequency.setValueAtTime(freq, t);
      gain.gain.setValueAtTime(0.001, t);
      gain.gain.exponentialRampToValueAtTime(gainVal || 0.14, t + 0.02);
      gain.gain.exponentialRampToValueAtTime(0.001, t + dur);
      osc.connect(gain);
      gain.connect(audioCtx.destination);
      osc.start(t);
      osc.stop(t + dur + 0.02);
    } catch (_) {}
  }

  function playSfx(kind) {
    try {
      if (window.PanjomestanBridge && typeof window.PanjomestanBridge.onPlaySfx === "function") {
        window.PanjomestanBridge.onPlaySfx(kind);
      }
    } catch (_) {}
    if (!soundEnabled) return;
    if (kind === "tap") {
      playTone(520, 0.08, "sine", 0.09, 0);
    } else if (kind === "flip") {
      playTone(390, 0.09, "triangle", 0.08, 0);
      playTone(620, 0.08, "sine", 0.06, 0.04);
    } else if (kind === "correct") {
      playTone(523.25, 0.14, "triangle", 0.14, 0);
      playTone(659.25, 0.14, "triangle", 0.14, 0.08);
      playTone(783.99, 0.22, "triangle", 0.15, 0.16);
    } else if (kind === "wrong") {
      playTone(260, 0.16, "sawtooth", 0.07, 0);
      playTone(205, 0.22, "sawtooth", 0.06, 0.12);
    } else if (kind === "win") {
      [523.25, 659.25, 783.99, 1046.5].forEach((f, i) => {
        playTone(f, 0.26, "triangle", 0.15, i * 0.11);
      });
    }
  }

  // DOM Elements
  const $ = id => document.getElementById(id);
  const screenIntro = $("screenIntro");
  const screenGame = $("screenGame");
  const screenResult = $("screenResult");
  const gameArea = $("gameArea");
  const feedbackBar = $("feedbackBar");
  const timerTrack = $("timerTrack");
  const timerFill = $("timerFill");
  const modalBackdrop = $("modalBackdrop");

  let activeLesson = null;
  let stages = [];
  let stageIdx = 0;
  let score = 0;
  let totalPoints = 0;
  let correctActions = 0;
  let totalAttempts = 0;
  let streak = 0;
  let bestStreak = 0;
  let activeTimer = null;
  let currentHint = "";
  let reportedCompletion = false;
  let pendingTimeout = null;

  function clearTimers() {
    if (activeTimer) {
      clearInterval(activeTimer);
      activeTimer = null;
    }
    if (pendingTimeout) {
      clearTimeout(pendingTimeout);
      pendingTimeout = null;
    }
    timerTrack.style.display = "none";
  }

  function showScreen(el) {
    [screenIntro, screenGame, screenResult].forEach(s => s.classList.remove("active"));
    el.classList.add("active");
    window.scrollTo({ top: 0, behavior: "instant" });
  }

  function setFeedback(kind, title, sub) {
    if (!kind) {
      feedbackBar.className = "feedback-bar";
      return;
    }
    feedbackBar.className = "feedback-bar show " + kind;
    $("feedbackEmoji").textContent = kind === "ok" ? "🎉" : "💡";
    $("feedbackTitle").textContent = toFa(title);
    $("feedbackSub").textContent = toFa(sub || "");
  }

  function updateHud() {
    $("hudScore").textContent = toFa(score);
    $("hudStreak").textContent = toFa(streak);
    const pill = $("hudStreakPill");
    if (streak >= 2) {
      pill.classList.remove("pop");
      void pill.offsetWidth;
      pill.classList.add("pop");
    }
    $("hudStageText").textContent = "مرحله " + toFa(stageIdx + 1) + " از " + toFa(stages.length);
    const pct = Math.min(100, Math.round(((stageIdx) / Math.max(1, stages.length)) * 100));
    $("hudProgress").style.width = Math.max(8, pct) + "%";
  }

  function recordOutcome(ok, points, customSub) {
    totalAttempts++;
    if (ok) {
      correctActions++;
      streak++;
      if (streak > bestStreak) bestStreak = streak;
      const bonus = streak >= 3 ? 2 : 0;
      score += (points || 10) + bonus;
      playSfx("correct");
      setFeedback("ok", pick(PRAISE), customSub || (streak >= 2 ? "زنجیره " + toFa(streak) + " پاسخ درست پیاپی! 🔥" : ""));
    } else {
      streak = 0;
      playSfx("wrong");
      setFeedback("no", pick(ENCOURAGE), customSub || "");
    }
    updateHud();
  }

  function advanceStage(delayMs) {
    clearTimers();
    pendingTimeout = setTimeout(function () {
      stageIdx++;
      if (stageIdx >= stages.length) {
        finishGame();
      } else {
        renderCurrentStage();
      }
    }, delayMs || 950);
  }

  // ── 1. MEMORY GAME ──
  function renderMemoryStage(stage) {
    const pairs = stage.pairs.slice(0, 4);
    const cards = [];
    pairs.forEach((p, idx) => {
      cards.push({ id: "a_" + idx, pairId: idx, kind: "a", text: p[0] });
      cards.push({ id: "b_" + idx, pairId: idx, kind: "b", text: p[1] });
    });
    const deck = shuffle(cards);
    let flipped = [];
    let matchedCount = 0;
    let locked = false;

    const grid = document.createElement("div");
    grid.className = "memory-grid";
    gameArea.innerHTML = "";
    gameArea.appendChild(grid);

    deck.forEach(item => {
      const card = document.createElement("button");
      card.type = "button";
      card.className = "memory-card kind-" + item.kind;
      card.innerHTML =
        '<div class="memory-card-inner">' +
          '<div class="memory-face memory-front">؟<small>' + (item.kind === "a" ? "مفهوم" : "پاسخ") + '</small></div>' +
          '<div class="memory-face memory-back">' + renderRich(item.text) + '</div>' +
        '</div>';

      card.addEventListener("click", function () {
        if (locked || card.classList.contains("flipped") || card.classList.contains("matched")) return;
        playSfx("flip");
        card.classList.add("flipped");
        flipped.push({ card, item });
        if (flipped.length === 2) {
          locked = true;
          const [c1, c2] = flipped;
          if (c1.item.pairId === c2.item.pairId && c1.item.kind !== c2.item.kind) {
            setTimeout(() => {
              c1.card.classList.add("matched");
              c2.card.classList.add("matched");
              matchedCount++;
              recordOutcome(true, 10, "جفت درست پیدا شد! (" + toFa(matchedCount) + " از " + toFa(pairs.length) + ")");
              flipped = [];
              locked = false;
              if (matchedCount >= pairs.length) {
                advanceStage(900);
              }
            }, 340);
          } else {
            recordOutcome(false, 0, "این دو کارت جفت نیستند؛ جایشان را به خاطر بسپار!");
            setTimeout(() => {
              c1.card.classList.remove("flipped");
              c2.card.classList.remove("flipped");
              flipped = [];
              locked = false;
            }, 850);
          }
        }
      });
      grid.appendChild(card);
    });
  }

  // ── 2. MATCHING COLUMNS ──
  function renderMatchStage(stage) {
    const pairs = stage.pairs.slice(0, 5);
    const leftItems = shuffle(pairs.map((p, idx) => ({ idx, text: p[0] })));
    const rightItems = shuffle(pairs.map((p, idx) => ({ idx, text: p[1] })));

    let selectedLeft = null;
    let selectedRight = null;
    let matched = 0;

    const wrap = document.createElement("div");
    wrap.className = "match-wrap";
    const colL = document.createElement("div");
    colL.className = "match-col";
    colL.innerHTML = '<div class="match-col-title">' + escapeHtml(toFa(stage.leftTitle || "مفهوم")) + '</div>';
    const colR = document.createElement("div");
    colR.className = "match-col";
    colR.innerHTML = '<div class="match-col-title">' + escapeHtml(toFa(stage.rightTitle || "معنی / پاسخ")) + '</div>';

    wrap.appendChild(colL);
    wrap.appendChild(colR);
    gameArea.innerHTML = "";
    gameArea.appendChild(wrap);

    function checkMatch() {
      if (!selectedLeft || !selectedRight) return;
      const l = selectedLeft;
      const r = selectedRight;
      if (l.idx === r.idx) {
        l.el.classList.remove("selected");
        r.el.classList.remove("selected");
        l.el.classList.add("matched");
        r.el.classList.add("matched");
        matched++;
        recordOutcome(true, 10, "تطبیق درست! (" + toFa(matched) + " از " + toFa(pairs.length) + ")");
        selectedLeft = null;
        selectedRight = null;
        if (matched >= pairs.length) {
          advanceStage(850);
        }
      } else {
        l.el.classList.add("wrong");
        r.el.classList.add("wrong");
        recordOutcome(false, 0, "این دو گزینه به هم مربوط نیستند؛ دوباره انتخاب کن.");
        setTimeout(() => {
          l.el.classList.remove("selected", "wrong");
          r.el.classList.remove("selected", "wrong");
        }, 420);
        selectedLeft = null;
        selectedRight = null;
      }
    }

    leftItems.forEach(item => {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.className = "match-item";
      btn.innerHTML = renderRich(item.text);
      btn.addEventListener("click", () => {
        if (btn.classList.contains("matched")) return;
        playSfx("tap");
        colL.querySelectorAll(".match-item").forEach(b => b.classList.remove("selected"));
        btn.classList.add("selected");
        selectedLeft = { idx: item.idx, el: btn };
        checkMatch();
      });
      colL.appendChild(btn);
    });

    rightItems.forEach(item => {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.className = "match-item";
      btn.innerHTML = renderRich(item.text);
      btn.addEventListener("click", () => {
        if (btn.classList.contains("matched")) return;
        playSfx("tap");
        colR.querySelectorAll(".match-item").forEach(b => b.classList.remove("selected"));
        btn.classList.add("selected");
        selectedRight = { idx: item.idx, el: btn };
        checkMatch();
      });
      colR.appendChild(btn);
    });
  }

  // ── 3. WORD DISCOVERY ──
  function renderWordStage(stage) {
    const answerRaw = String(stage.answer || "").trim();
    const chars = Array.from(answerRaw);
    const needed = chars.filter(ch => ch !== " " && ch !== "\u200c");
    const extraPool = ["ا", "م", "ر", "س", "ن", "د", "ت", "ک", "ل", "ب", "ی", "و"];
    const distractors = shuffle(extraPool.filter(c => !needed.includes(c))).slice(0, Math.min(3, Math.max(2, 9 - needed.length)));
    const tiles = shuffle(needed.concat(distractors)).map((ch, idx) => ({ id: idx, ch, used: false }));
    let picked = [];

    const card = document.createElement("div");
    card.className = "word-card";
    card.innerHTML =
      '<div class="word-clue">🔎 سرنخ: ' + escapeHtml(toFa(stage.clue)) + '</div>' +
      '<div class="answer-slots" id="wordSlots"></div>' +
      '<div class="letter-bank" id="wordBank"></div>' +
      '<div class="word-controls">' +
        '<button type="button" class="btn-ghost" id="btnWordClear">پاک کردن</button>' +
        '<button type="button" class="btn-ghost" id="btnWordCheck">بررسی پاسخ ✓</button>' +
      '</div>';
    gameArea.innerHTML = "";
    gameArea.appendChild(card);

    const slotsEl = $("wordSlots");
    const bankEl = $("wordBank");

    function renderSlots() {
      slotsEl.innerHTML = "";
      let pIdx = 0;
      chars.forEach(ch => {
        if (ch === " " || ch === "\u200c") {
          const sp = document.createElement("span");
          sp.className = "letter-slot space-slot";
          slotsEl.appendChild(sp);
        } else {
          const sl = document.createElement("button");
          sl.type = "button";
          const pickedTile = picked[pIdx];
          sl.className = "letter-slot" + (pickedTile ? "" : " empty");
          sl.textContent = pickedTile ? pickedTile.ch : "ـ";
          if (pickedTile) {
            const captureIdx = pIdx;
            sl.addEventListener("click", () => {
              playSfx("tap");
              picked[captureIdx].used = false;
              picked.splice(captureIdx, 1);
              renderSlots();
              renderBank();
            });
          }
          slotsEl.appendChild(sl);
          pIdx++;
        }
      });
    }

    function renderBank() {
      bankEl.innerHTML = "";
      tiles.forEach(tile => {
        const b = document.createElement("button");
        b.type = "button";
        b.className = "letter-tile" + (tile.used ? " used" : "");
        b.textContent = tile.ch;
        b.addEventListener("click", () => {
          if (tile.used || picked.length >= needed.length) return;
          playSfx("tap");
          tile.used = true;
          picked.push(tile);
          renderSlots();
          renderBank();
          if (picked.length === needed.length) {
            setTimeout(checkWord, 220);
          }
        });
        bankEl.appendChild(b);
      });
    }

    function checkWord() {
      const attempt = picked.map(t => t.ch).join("");
      const target = needed.join("");
      if (attempt === target) {
        recordOutcome(true, 15, stage.explanation || ("کلمه درست: " + answerRaw));
        advanceStage(1200);
      } else {
        recordOutcome(false, 0, "جای بعضی حرف‌ها عوض شده! حرف را لمس کن تا برداشته شود.");
      }
    }

    $("btnWordClear").addEventListener("click", () => {
      playSfx("tap");
      tiles.forEach(t => { t.used = false; });
      picked = [];
      renderSlots();
      renderBank();
    });

    $("btnWordCheck").addEventListener("click", checkWord);

    renderSlots();
    renderBank();
  }

  // ── 4. ORDER / SEQUENCE PUZZLE ──
  function renderOrderStage(stage) {
    const correct = stage.items.slice();
    const pool = shuffle(correct.map((text, idx) => ({ idx, text })));
    let chosen = [];

    const pickedBox = document.createElement("div");
    pickedBox.className = "order-picked-box";
    const poolBox = document.createElement("div");
    poolBox.className = "order-list";
    const controls = document.createElement("div");
    controls.className = "word-controls";
    controls.innerHTML =
      '<button type="button" class="btn-ghost" id="btnOrderReset">چینش مجدد</button>' +
      '<button type="button" class="btn-ghost" id="btnOrderCheck">بررسی ترتیب ✓</button>';

    gameArea.innerHTML = "";
    gameArea.appendChild(pickedBox);
    gameArea.appendChild(poolBox);
    gameArea.appendChild(controls);

    function draw() {
      pickedBox.innerHTML = '<div class="order-picked-label">ترتیب انتخابی تو (' + toFa(chosen.length) + ' از ' + toFa(correct.length) + '):</div>';
      chosen.forEach((item, pos) => {
        const b = document.createElement("button");
        b.type = "button";
        b.className = "order-item picked";
        b.innerHTML = '<span class="order-num">' + toFa(pos + 1) + '</span><span>' + renderRich(item.text) + '</span>';
        b.addEventListener("click", () => {
          playSfx("tap");
          chosen.splice(pos, 1);
          draw();
        });
        pickedBox.appendChild(b);
      });

      poolBox.innerHTML = "";
      pool.forEach(item => {
        if (chosen.some(c => c.idx === item.idx)) return;
        const b = document.createElement("button");
        b.type = "button";
        b.className = "order-item";
        b.innerHTML = '<span class="order-num">+</span><span>' + renderRich(item.text) + '</span>';
        b.addEventListener("click", () => {
          playSfx("tap");
          chosen.push(item);
          draw();
          if (chosen.length === correct.length) {
            setTimeout(checkOrder, 260);
          }
        });
        poolBox.appendChild(b);
      });
    }

    function checkOrder() {
      if (chosen.length < correct.length) {
        setFeedback("no", "هنوز همه گزینه‌ها انتخاب نشده‌اند!", "تمام موارد را به ترتیب لمس کن.");
        return;
      }
      const ok = chosen.every((c, pos) => c.idx === pos);
      const els = pickedBox.querySelectorAll(".order-item");
      chosen.forEach((c, pos) => {
        if (els[pos]) els[pos].classList.add(c.idx === pos ? "correct" : "wrong");
      });
      if (ok) {
        recordOutcome(true, 15, stage.explanation || "ترتیب کاملاً درست بود!");
        advanceStage(1200);
      } else {
        recordOutcome(false, 0, "روی موارد اشتباه بزن تا برگردند و دوباره مرتب کن.");
      }
    }

    $("btnOrderReset").addEventListener("click", () => {
      playSfx("tap");
      chosen = [];
      draw();
    });
    $("btnOrderCheck").addEventListener("click", checkOrder);
    draw();
  }

  // ── 5. SORTING / CATEGORIZATION ──
  function renderSortStage(stage) {
    const items = shuffle(stage.items.slice());
    let i = 0;

    function drawItem() {
      if (i >= items.length) {
        advanceStage(600);
        return;
      }
      const cur = items[i];
      gameArea.innerHTML =
        '<div class="sort-card">' +
          '<div class="sort-counter">کارت ' + toFa(i + 1) + ' از ' + toFa(items.length) + '</div>' +
          '<div class="sort-item-text">' + renderRich(cur.text) + '</div>' +
        '</div>' +
        '<div class="sort-bins">' +
          '<button type="button" class="sort-bin bin-0" data-bin="0">' +
            '<span class="sort-bin-icon">' + escapeHtml(stage.bins[0].icon || "📦") + '</span>' +
            '<span>' + escapeHtml(toFa(stage.bins[0].label)) + '</span>' +
          '</button>' +
          '<button type="button" class="sort-bin bin-1" data-bin="1">' +
            '<span class="sort-bin-icon">' + escapeHtml(stage.bins[1].icon || "🧺") + '</span>' +
            '<span>' + escapeHtml(toFa(stage.bins[1].label)) + '</span>' +
          '</button>' +
        '</div>';

      gameArea.querySelectorAll(".sort-bin").forEach(btn => {
        btn.addEventListener("click", () => {
          const pickedBin = Number(btn.getAttribute("data-bin"));
          const ok = pickedBin === cur.bin;
          btn.classList.add(ok ? "correct" : "wrong");
          recordOutcome(ok, 8, cur.note || ("دسته درست: " + stage.bins[cur.bin].label));
          gameArea.querySelectorAll(".sort-bin").forEach(b => { b.disabled = true; });
          pendingTimeout = setTimeout(() => {
            i++;
            drawItem();
          }, ok ? 820 : 1150);
        });
      });
    }
    drawItem();
  }

  // ── 6. FILL IN THE BLANK ──
  function renderBlankStage(stage) {
    const parts = String(stage.sentence || "").split("____");
    const before = parts[0] || "";
    const after = parts.slice(1).join("____");
    let locked = false;

    const card = document.createElement("div");
    card.className = "blank-card";
    card.innerHTML =
      renderRich(before) +
      '<span class="blank-gap" id="blankSlot">؟</span>' +
      renderRich(after);

    const grid = document.createElement("div");
    grid.className = "options-grid";
    gameArea.innerHTML = "";
    gameArea.appendChild(card);
    gameArea.appendChild(grid);

    const opts = shuffle(stage.options.map((text, idx) => ({ text, isCorrect: idx === stage.correctIndex })));
    opts.forEach((opt, i) => {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.className = "opt-btn";
      btn.innerHTML = '<span class="opt-badge">' + OPTION_LETTERS[i % 4] + '</span><span style="flex:1">' + renderRich(opt.text) + '</span>';
      btn.addEventListener("click", () => {
        if (locked) return;
        locked = true;
        const slot = $("blankSlot");
        slot.innerHTML = renderRich(opt.text);
        slot.className = "blank-gap " + (opt.isCorrect ? "filled-ok" : "filled-no");
        grid.querySelectorAll(".opt-btn").forEach((b, k) => {
          b.classList.add("locked");
          if (opts[k].isCorrect) b.classList.add("correct");
        });
        if (!opt.isCorrect) btn.classList.add("wrong");
        recordOutcome(opt.isCorrect, 12, stage.explanation || "");
        advanceStage(opt.isCorrect ? 1050 : 1450);
      });
      grid.appendChild(btn);
    });
  }

  // ── 7 & 8. QUIZ / SPEED CHALLENGE ──
  function renderQuizStage(stage, isSpeed) {
    let locked = false;
    gameArea.innerHTML = "";

    if (stage.formula) {
      const fb = document.createElement("div");
      fb.className = "formula-box";
      fb.innerHTML = '<span class="math-expr">' + formatMathText(stage.formula) + '</span>';
      gameArea.appendChild(fb);
    }

    const optsRaw = stage.options || [];
    const indexed = optsRaw.map((text, idx) => ({ text, isCorrect: idx === stage.correctIndex }));
    const opts = optsRaw.length === 2 ? indexed : shuffle(indexed);

    const grid = document.createElement("div");
    grid.className = "options-grid" + (opts.length === 2 ? " speed-two" : "");
    gameArea.appendChild(grid);

    if (isSpeed) {
      const maxMs = (stage.timeSec || 12) * 1000;
      const start = Date.now();
      timerTrack.style.display = "block";
      timerFill.style.width = "100%";
      activeTimer = setInterval(() => {
        const left = Math.max(0, maxMs - (Date.now() - start));
        timerFill.style.width = ((left / maxMs) * 100) + "%";
        if (left <= 0 && !locked) {
          locked = true;
          clearTimers();
          grid.querySelectorAll(".opt-btn").forEach((b, k) => {
            b.classList.add("locked");
            if (opts[k].isCorrect) b.classList.add("correct");
          });
          recordOutcome(false, 0, "زمان تمام شد! " + (stage.explanation || ""));
          advanceStage(1350);
        }
      }, 80);
    }

    opts.forEach((opt, i) => {
      const btn = document.createElement("button");
      btn.type = "button";
      btn.className = "opt-btn";
      if (opts.length === 2) {
        btn.innerHTML = '<span>' + renderRich(opt.text) + '</span>';
      } else {
        btn.innerHTML = '<span class="opt-badge">' + OPTION_LETTERS[i % 4] + '</span><span style="flex:1">' + renderRich(opt.text) + '</span>';
      }
      btn.addEventListener("click", () => {
        if (locked) return;
        locked = true;
        clearTimers();
        grid.querySelectorAll(".opt-btn").forEach((b, k) => {
          b.classList.add("locked");
          if (opts[k].isCorrect) b.classList.add("correct");
        });
        if (!opt.isCorrect) btn.classList.add("wrong");
        recordOutcome(opt.isCorrect, isSpeed ? 14 : 12, stage.explanation || "");
        advanceStage(opt.isCorrect ? 950 : 1450);
      });
      grid.appendChild(btn);
    });
  }

  function renderCurrentStage() {
    clearTimers();
    setFeedback(null);
    const stage = stages[stageIdx];
    const meta = GAME_TYPE_META[stage.type] || GAME_TYPE_META.quiz;
    currentHint = stage.hint || activeLesson.hint || activeLesson.keyPoint || "با دقت به نکته طلایی درس فکر کن!";

    document.documentElement.style.setProperty("--accent", meta.color);
    $("stageTag").textContent = meta.icon + " " + meta.label;
    $("stagePrompt").innerHTML = renderRich(stage.prompt || "");
    updateHud();

    if (stage.type === "memory") renderMemoryStage(stage);
    else if (stage.type === "match") renderMatchStage(stage);
    else if (stage.type === "word") renderWordStage(stage);
    else if (stage.type === "order") renderOrderStage(stage);
    else if (stage.type === "sort") renderSortStage(stage);
    else if (stage.type === "blank") renderBlankStage(stage);
    else if (stage.type === "speed") renderQuizStage(stage, true);
    else renderQuizStage(stage, false);
  }

  function spawnConfetti() {
    const layer = $("confettiLayer");
    layer.innerHTML = "";
    const colors = ["#FFC857", "#20B8B0", "#F28C38", "#173B67", "#22A559", "#E05656"];
    for (let i = 0; i < 36; i++) {
      const p = document.createElement("span");
      p.className = "confetti-piece";
      p.style.left = (Math.random() * 100) + "%";
      p.style.background = colors[i % colors.length];
      p.style.animationDelay = (Math.random() * 1.1) + "s";
      p.style.animationDuration = (2.1 + Math.random() * 1.4) + "s";
      layer.appendChild(p);
    }
  }

  function finishGame() {
    clearTimers();
    playSfx("win");
    $("hudProgress").style.width = "100%";
    const acc = Math.round((correctActions / Math.max(1, totalAttempts)) * 100);
    const starCount = acc >= 80 ? 3 : acc >= 55 ? 2 : 1;
    const baseStars = activeLesson.starReward || 12;
    const baseXp = activeLesson.xpReward || 35;
    const earnedStars = Math.max(6, Math.round(baseStars * (0.65 + 0.35 * (acc / 100))) + (bestStreak >= 3 ? 3 : 0));
    const earnedXp = Math.max(20, Math.round(baseXp * (0.7 + 0.3 * (acc / 100))) + bestStreak * 4);

    $("resultTitle").textContent = starCount === 3 ? "فوق‌العاده بود قهرمان! 🏆" : starCount === 2 ? "آفرین! خیلی خوب بود! 🌟" : "تلاشت عالی بود! 💪";
    $("resultSubtitle").textContent = "بازی «" + toFa(activeLesson.gameTitle || activeLesson.title) + "» را با موفقیت به پایان رساندی!";
    $("resStarsEarned").textContent = "+" + toFa(earnedStars);
    $("resXpEarned").textContent = "+" + toFa(earnedXp);
    $("resAccuracy").textContent = toFa(acc) + "٪";
    $("resStreak").textContent = toFa(bestStreak);

    const starEls = $("resultStars").querySelectorAll(".star-item");
    starEls.forEach((s, idx) => {
      s.classList.remove("lit");
      if (idx < starCount) {
        setTimeout(() => s.classList.add("lit"), 180 + idx * 180);
      }
    });

    spawnConfetti();
    showScreen(screenResult);

    if (!reportedCompletion) {
      reportedCompletion = true;
      try {
        if (window.PanjomestanBridge && typeof window.PanjomestanBridge.onGameComplete === "function") {
          window.PanjomestanBridge.onGameComplete(
            correctActions,
            Math.max(1, totalAttempts),
            earnedStars,
            earnedXp,
            bestStreak
          );
        }
      } catch (_) {}
    }
  }

  function startGame() {
    clearTimers();
    playSfx("tap");
    stageIdx = 0;
    score = 0;
    correctActions = 0;
    totalAttempts = 0;
    streak = 0;
    bestStreak = 0;
    reportedCompletion = false;
    stages = (activeLesson.stages || []).slice();
    totalPoints = stages.length * 15;
    showScreen(screenGame);
    renderCurrentStage();
  }

  function openModal(title, body) {
    $("modalTitle").textContent = toFa(title);
    $("modalBody").textContent = toFa(body);
    modalBackdrop.classList.add("open");
  }

  function closeModal() {
    modalBackdrop.classList.remove("open");
  }

  function handleBack() {
    clearTimers();
    playSfx("tap");
    try {
      if (window.PanjomestanBridge && typeof window.PanjomestanBridge.onClose === "function") {
        window.PanjomestanBridge.onClose();
        return;
      }
    } catch (_) {}
    if (screenGame.classList.contains("active") || screenResult.classList.contains("active")) {
      showScreen(screenIntro);
    } else if (history.length > 1) {
      history.back();
    }
  }

  function toggleSound() {
    soundEnabled = !soundEnabled;
    $("iconSoundOn").style.display = soundEnabled ? "block" : "none";
    $("iconSoundOff").style.display = soundEnabled ? "none" : "block";
    if (soundEnabled) playSfx("tap");
  }

  function init() {
    const params = new URLSearchParams(window.location.search);
    const lessonId = params.get("lessonId");
    const soundParam = params.get("sound");
    if (soundParam === "0" || soundParam === "false") {
      soundEnabled = false;
      $("iconSoundOn").style.display = "none";
      $("iconSoundOff").style.display = "block";
    }

    const db = window.PANJOMESTAN_GAMES || {};
    const keys = Object.keys(db);
    activeLesson = (lessonId && db[lessonId]) ? db[lessonId] : (keys.length ? db[keys[0]] : null);

    if (!activeLesson) {
      $("topLessonTitle").textContent = "بازی یافت نشد";
      $("introTitle").textContent = "اطلاعات این درس بارگذاری نشد";
      return;
    }

    const sm = SUBJECT_META[activeLesson.subjectId] || { label: "پنجمستان", accent: "#20B8B0" };
    const gm = GAME_TYPE_META[activeLesson.primaryType] || GAME_TYPE_META.quiz;

    $("topSubjectChip").textContent = sm.label;
    $("topSubjectChip").style.color = sm.accent;
    $("topLessonTitle").textContent = toFa(activeLesson.title);

    $("introGameType").textContent = gm.icon + " " + gm.label;
    $("introTitle").textContent = toFa(activeLesson.gameTitle || activeLesson.title);
    $("introDesc").textContent = toFa(activeLesson.gameDesc || "با انجام این چالش تعاملی، نکات کلیدی درس را مثل آب خوردن یاد بگیر!");
    $("introStages").textContent = toFa((activeLesson.stages || []).length) + " مرحله";
    $("introStars").textContent = "+" + toFa(activeLesson.starReward || 12) + " ستاره";
    $("introXp").textContent = "+" + toFa(activeLesson.xpReward || 35) + " XP";
    $("introKeypoint").textContent = toFa(activeLesson.keyPoint || "");

    $("btnBack").addEventListener("click", handleBack);
    $("btnDoneBack").addEventListener("click", handleBack);
    $("btnSound").addEventListener("click", toggleSound);
    $("btnStart").addEventListener("click", startGame);
    $("btnReplay").addEventListener("click", startGame);
    $("btnRestartMid").addEventListener("click", startGame);
    $("btnHelp").addEventListener("click", () => {
      playSfx("tap");
      openModal("راهنمای بازی با یوزی", activeLesson.helpText || currentHint || "مراحل را یکی‌یکی با دقت انجام بده تا ستاره و امتیاز تجربه بگیری!");
    });
    $("btnHint").addEventListener("click", () => {
      playSfx("tap");
      openModal("نکته راهنمای یوزی 💡", currentHint || activeLesson.keyPoint || "با دقت دوباره گزینه‌ها را بخوان!");
    });
    $("btnCloseModal").addEventListener("click", closeModal);
    modalBackdrop.addEventListener("click", e => { if (e.target === modalBackdrop) closeModal(); });

    showScreen(screenIntro);
  }

  document.addEventListener("DOMContentLoaded", init);
})();
