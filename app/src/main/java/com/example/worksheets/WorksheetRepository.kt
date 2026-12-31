package com.example.worksheets

import android.content.Context
import com.example.data.seed.SeedContent
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.ui.components.LessonCoverRegistry
import org.json.JSONObject

object WorksheetRepository {

    private val STOP_WORDS = setOf(
        "است", "هست", "دارد", "شود", "کرد", "برای", "این", "آن", "در", "از", "به",
        "با", "بر", "تا", "یا", "هم", "اگر", "اما", "ولی", "چون", "باشد", "باشند",
        "کنند", "می‌شود", "می‌کند", "می‌کنند", "یک", "دو", "سه", "چهار", "پنج", "همه"
    )

    @Volatile
    private var cachedGamesJson: JSONObject? = null

    private fun loadGamesJson(context: Context): JSONObject {
        cachedGamesJson?.let { return it }
        val parsed = runCatching {
            val raw = context.assets.open("lesson_games/games_data.js")
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }
            val start = raw.indexOf('{')
            val end = raw.lastIndexOf('}')
            if (start >= 0 && end > start) JSONObject(raw.substring(start, end + 1)) else JSONObject()
        }.getOrDefault(JSONObject())
        cachedGamesJson = parsed
        return parsed
    }

    fun sanitizeFilePart(raw: String): String {
        return raw
            .replace(Regex("[\\\\/:*?\"<>|\\s]+"), "_")
            .replace(Regex("_+"), "_")
            .trim('_')
            .take(42)
    }

    fun bookBundles(): List<BookWorksheetBundle> {
        return SeedContent.subjects.map { subject ->
            val count = subject.chapters.sumOf { it.lessons.size }
            val safeTitle = sanitizeFilePart(subject.titleFa)
            BookWorksheetBundle(
                subjectId = subject.id,
                titleFa = subject.titleFa,
                lessonCount = count,
                totalPages = count * 2,
                zipFileNameFa = "کاربرگ‌های_${safeTitle}_پنجم.zip"
            )
        }
    }

    fun showcaseAssetForSubject(context: Context, subjectId: SubjectId): String? {
        val name = "worksheet_${subjectId.key}.pdf"
        val path = "worksheets/$name"
        return runCatching {
            context.assets.open(path).use { }
            path
        }.getOrNull()
    }

    fun buildAll(context: Context, subjectFilter: SubjectId? = null): List<WorksheetContent> {
        val lessons = if (subjectFilter == null) {
            SeedContent.allLessons
        } else {
            SeedContent.subjectById(subjectFilter).chapters.flatMap { it.lessons }
        }
        return lessons.map { buildForLesson(context, it) }
    }

    fun buildForLesson(context: Context, lesson: LessonModel): WorksheetContent {
        val subject = SeedContent.subjectById(lesson.subjectId)
        val gamesRoot = loadGamesJson(context)
        val gameObj = gamesRoot.optJSONObject(lesson.id)
        val stages = gameObj?.optJSONArray("stages")

        // Find chapter ID for real chapter questions
        val chapterId = subject.chapters.firstOrNull { ch ->
            ch.lessons.any { it.id == lesson.id }
        }?.id

        val coverSpec = LessonCoverRegistry.specFor(lesson)
        val visualRes = lesson.formulaImageRes
            ?: lesson.exerciseImageRes
            ?: lesson.extraImages.firstOrNull()?.first
            ?: coverSpec.imageRes

        // 1. Multiple Choice (lesson's real exercise + 1 real chapter question)
        val mcqs = mutableListOf(
            WorksheetChoiceQuestion(
                promptFa = lesson.exercisePromptFa,
                formula = lesson.exerciseFormula,
                options = lesson.exerciseOptions,
                correctIndex = lesson.correctOptionIndex
            )
        )
        val chapterQs = if (chapterId != null) {
            SeedContent.questionsForChapter(chapterId)
        } else {
            SeedContent.quizQuestions.filter { it.subjectId == lesson.subjectId }
        }
        val lessonSpecificQ = SeedContent.questionsForLesson(lesson.id).firstOrNull { q ->
            q.formulaImageRes == null && q.promptFa != lesson.exercisePromptFa && q.options.size >= 2
        }
        val extraQ = lessonSpecificQ ?: chapterQs.firstOrNull { q ->
            q.formulaImageRes == null &&
                q.promptFa != lesson.exercisePromptFa &&
                q.options.size >= 2
        }
        if (extraQ != null) {
            mcqs.add(
                WorksheetChoiceQuestion(
                    promptFa = extraQ.promptFa,
                    formula = extraQ.mathFormula,
                    options = extraQ.options.take(4),
                    correctIndex = extraQ.correctIndex
                )
            )
        }

        // 2. Matching pairs (pull from lesson's real game stages or derive from chapter)
        val matchPairs = mutableListOf<WorksheetMatchPair>()
        if (stages != null) {
            for (i in 0 until stages.length()) {
                val st = stages.optJSONObject(i) ?: continue
                val type = st.optString("type")
                if (type == "match" || type == "memory") {
                    val arr = st.optJSONArray("pairs") ?: continue
                    for (j in 0 until minOf(4, arr.length())) {
                        val p = arr.optJSONArray(j) ?: continue
                        val l = p.optString(0).trim()
                        val r = p.optString(1).trim()
                        if (l.isNotEmpty() && r.isNotEmpty()) {
                            matchPairs.add(WorksheetMatchPair(l, r))
                        }
                    }
                    if (matchPairs.size >= 3) break
                }
            }
        }
        if (matchPairs.size < 3) {
            matchPairs.clear()
            matchPairs.add(
                WorksheetMatchPair(
                    shortText(lesson.titleFa, 28),
                    shortText(lesson.exerciseOptions.getOrNull(lesson.correctOptionIndex) ?: lesson.keyPointFa, 32)
                )
            )
            chapterQs.filter { it.formulaImageRes == null && it.promptFa != lesson.exercisePromptFa }
                .take(3)
                .forEach { q ->
                    matchPairs.add(
                        WorksheetMatchPair(
                            shortText(q.promptFa, 34),
                            shortText(q.options.getOrNull(q.correctIndex) ?: "", 28)
                        )
                    )
                }
            while (matchPairs.size < 3) {
                matchPairs.add(WorksheetMatchPair("نکته طلایی درس", shortText(lesson.keyPointFa, 32)))
                break
            }
        }

        // 3. Classification / Summary Table (pull from `sort` stage or build lesson structured table)
        var tableData: WorksheetTableData? = null
        if (stages != null) {
            for (i in 0 until stages.length()) {
                val st = stages.optJSONObject(i) ?: continue
                if (st.optString("type") == "sort") {
                    val bins = st.optJSONArray("bins")
                    val items = st.optJSONArray("items")
                    if (bins != null && bins.length() >= 2 && items != null && items.length() >= 2) {
                        val b0 = bins.optJSONObject(0)?.optString("label") ?: "دسته اول"
                        val b1 = bins.optJSONObject(1)?.optString("label") ?: "دسته دوم"
                        val c0 = mutableListOf<String>()
                        val c1 = mutableListOf<String>()
                        for (k in 0 until items.length()) {
                            val itObj = items.optJSONObject(k) ?: continue
                            val txt = shortText(itObj.optString("text"), 30)
                            if (itObj.optInt("bin") == 0) c0.add(txt) else c1.add(txt)
                        }
                        val rows = mutableListOf<Pair<String, String>>()
                        val maxR = maxOf(c0.size, c1.size, 3).coerceAtMost(4)
                        for (r in 0 until maxR) {
                            rows.add((c0.getOrNull(r) ?: "...") to (c1.getOrNull(r) ?: "..."))
                        }
                        tableData = WorksheetTableData(
                            titleFa = "جدول دسته‌بندی درس",
                            colRightHeader = b0,
                            colLeftHeader = b1,
                            rows = rows
                        )
                        break
                    }
                }
            }
        }
        if (tableData == null) {
            tableData = WorksheetTableData(
                titleFa = "جدول مرور مفاهیم کلیدی",
                colRightHeader = "مفهوم / موضوع",
                colLeftHeader = "توضیح و مثال من",
                rows = listOf(
                    "موضوع اصلی درس" to shortText(lesson.titleFa, 32),
                    "نکته طلایی" to "................................",
                    "یک مثال از زندگی واقعی" to "................................"
                )
            )
        }

        // 4. Fill in the blank (use real `blank` stage or derive cleanly from lesson.keyPointFa)
        var fillSentence = ""
        if (stages != null) {
            for (i in 0 until stages.length()) {
                val st = stages.optJSONObject(i) ?: continue
                if (st.optString("type") == "blank") {
                    fillSentence = st.optString("sentence")
                    break
                }
            }
        }
        if (fillSentence.isBlank()) {
            val words = Regex("[\u0600-\u06FF]{4,9}").findAll(lesson.keyPointFa)
                .map { it.value }
                .filter { it !in STOP_WORDS }
                .toList()
            val target = words.getOrNull(words.size / 2)
            fillSentence = if (target != null) {
                lesson.keyPointFa.replaceFirst(target, "________")
            } else {
                "مهم‌ترین نکته این درس آن است که: ________"
            }
        }

        // 5. Riddle / Challenge (pull from `word` stage or build lesson brain-teaser)
        var riddle: WorksheetRiddle? = null
        if (stages != null) {
            for (i in 0 until stages.length()) {
                val st = stages.optJSONObject(i) ?: continue
                if (st.optString("type") == "word") {
                    val ans = st.optString("answer").trim()
                    val clue = st.optString("clue").trim()
                    if (ans.length >= 2 && clue.isNotEmpty()) {
                        val letters = ans.filter { it != ' ' && it != '\u200c' }
                            .toList()
                            .reversed()
                            .joinToString("  •  ")
                        riddle = WorksheetRiddle(
                            titleFa = "معمای کشف کلمه یوزی",
                            clueFa = clue,
                            scrambledLetters = letters,
                            answerHintFa = "راهنما: این کلمه با حرف «${ans.first()}» شروع می‌شود."
                        )
                        break
                    }
                }
            }
        }
        if (riddle == null) {
            val tf = chapterQs.firstOrNull { it.isTrueFalse }
            riddle = if (tf != null) {
                WorksheetRiddle(
                    titleFa = "چالش درست یا نادرست یوزی",
                    clueFa = tf.promptFa,
                    scrambledLetters = null,
                    answerHintFa = "دلیل پاسخ خودت را در یک خط بنویس."
                )
            } else {
                WorksheetRiddle(
                    titleFa = "چالش فکری یوزی",
                    clueFa = "یک مسئله یا سؤال کوتاه درباره «${lesson.titleFa}» طرح کن و از دوستت یا والدینت بپرس!",
                    scrambledLetters = null,
                    answerHintFa = "راهنما: ${shortText(lesson.exerciseHintFa, 60)}"
                )
            }
        }

        // 6. Descriptive, Visual & Creative prompts tailored to subject & lesson
        val descriptiveQ = when (lesson.subjectId) {
            SubjectId.MATH -> "با توجه به «${lesson.titleFa}»، روش حل خود را گام‌به‌گام توضیح بده و یک مثال عددی حل کن."
            SubjectId.SCIENCE -> "از کاوش «${lesson.titleFa}» چه نتیجه‌ای گرفتی؟ یک مشاهده علمی در خانه یا مدرسه بنویس."
            SubjectId.PERSIAN -> "پیام اصلی درس «${lesson.titleFa}» چیست؟ دو واژه جدید از این درس را در جمله به کار ببر."
            SubjectId.SOCIAL -> "آنچه درباره «${lesson.titleFa}» یاد گرفتی در زندگی روزمره چه کاربردی دارد؟"
            SubjectId.HEDIEHA -> "زیباترین پیام اخلاقی یا دینی درس «${lesson.titleFa}» را به زبان خودت بنویس."
            SubjectId.ART -> "برای اجرای «${lesson.titleFa}» به چه ابزارهایی نیاز داریم و چه نکاتی مهم است؟"
        }

        val visualPrompt = when {
            lesson.formulaImageRes != null || lesson.exerciseImageRes != null ->
                "به تصویر برش‌خورده کتاب درسی با دقت نگاه کن و پاسخ را در کادر مقابل بنویس."
            lesson.subjectId == SubjectId.MATH ->
                "شکل یا نمودار مربوط به «${lesson.titleFa}» را بررسی کن و یک نکته ریاضی از آن یادداشت کن."
            lesson.subjectId == SubjectId.SCIENCE ->
                "در تصویر چه جزئیات علمی مرتبط با «${lesson.titleFa}» می‌بینی؟ دو مورد را نام ببر."
            lesson.subjectId == SubjectId.ART ->
                "رنگ‌ها و تقارن موجود در تصویر را توصیف کن و نام دو رنگ اصلی یا مکمل را بنویس."
            else ->
                "با توجه به تصویر درس، یک عنوان خلاقانه برای آن انتخاب کن و توضیح کوتاهی بنویس."
        }

        val creative = when (lesson.subjectId) {
            SubjectId.MATH -> "یک مسئله تصویری جذاب درباره «${lesson.titleFa}» طراحی کن و در کادر زیر بکش."
            SubjectId.SCIENCE -> "یک طرح یا آزمایش ساده درباره «${lesson.titleFa}» در کادر زیر نقاشی و برچسب‌گذاری کن."
            SubjectId.PERSIAN -> "صحنه‌ای از داستان یا پیام «${lesson.titleFa}» را در کادر زیر تصویرسازی کن."
            SubjectId.SOCIAL -> "یک نقشه ساده، پوستر یا نماد برای «${lesson.titleFa}» طراحی کن."
            SubjectId.HEDIEHA -> "یک کارت پیام زیبا درباره «${lesson.titleFa}» برای دوست یا خانواده طراحی کن."
            SubjectId.ART -> "یک طرح خلاقانه و متقارن الهام‌گرفته از «${lesson.titleFa}» در کادر زیر بکش و رنگ‌آمیزی کن."
        }

        val safeSub = sanitizeFilePart(subject.titleFa)
        val safeLes = sanitizeFilePart(lesson.titleFa)

        return WorksheetContent(
            lesson = lesson,
            fileNameFa = "کاربرگ_${safeSub}_${safeLes}.pdf",
            pageCount = 2,
            summaryFa = lesson.summaryFa,
            keyPointFa = lesson.keyPointFa,
            mathFormula = lesson.mathFormula,
            coverImageRes = coverSpec.imageRes,
            visualExerciseImageRes = visualRes,
            visualExercisePromptFa = visualPrompt,
            descriptiveQuestionFa = descriptiveQ,
            fillBlankSentenceFa = fillSentence,
            multipleChoiceQuestions = mcqs,
            matchPairs = matchPairs.take(4),
            tableData = tableData,
            riddle = riddle,
            creativeActivityFa = creative,
            reviewChecklistFa = listOf(
                "نکته طلایی درس را کامل یاد گرفتم.",
                "می‌توانم یک مثال واقعی برای این درس بزنم.",
                "آماده‌ام بازی اختصاصی و آزمون این درس را انجام دهم."
            ),
            showcaseAssetPdf = showcaseAssetForSubject(context, lesson.subjectId)
        )
    }

    private fun shortText(raw: String, maxLen: Int): String {
        val clean = raw.replace(Regex("\\s+"), " ").trim()
        return if (clean.length <= maxLen) clean else clean.take(maxLen).substringBeforeLast(' ').ifBlank { clean.take(maxLen) } + "…"
    }
}
