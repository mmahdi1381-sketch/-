package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Backspace
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Calculate
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Extension
import androidx.compose.material.icons.rounded.Flaky
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Spellcheck
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.audio.LocalYooziVoice
import com.example.audio.YooziSfx
import com.example.data.seed.SeedContent
import com.example.domain.model.GameMode
import com.example.domain.model.QuizQuestion
import com.example.domain.model.SubjectId
import com.example.ui.components.AsyncAssetImage
import com.example.ui.components.ConfettiBurstOverlay
import com.example.ui.components.FloatingScoreBurst
import com.example.ui.components.MathExpressionCard
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.components.SmartOptionLabel
import com.example.ui.components.StatBadgePill
import com.example.ui.components.TextbookImageCard
import com.example.ui.components.YooziFeedbackBank
import com.example.ui.components.YooziFeedbackCard
import com.example.ui.components.toPersianDigits
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.AdventureOrangeSoft
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ErrorCoralSoft
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SubjectMathBg
import com.example.ui.theme.SubjectPersianBg
import com.example.ui.theme.SubjectPersianColor
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun GamesScreen(
    uiState: PanjomestanUiState,
    initialQuizSubjectId: SubjectId?,
    initialQuizChapterTag: String? = null,
    onClearInitialQuiz: () -> Unit,
    onQuizCompleted: (modeTitle: String, subjectId: SubjectId, score: Int, total: Int, xp: Int, stars: Int, bestStreak: Int, bonusXp: Int) -> Unit,
    onOpenLessonGamesBrowser: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var activeMode by remember(initialQuizSubjectId, initialQuizChapterTag) {
        mutableStateOf(
            if (initialQuizSubjectId != null || initialQuizChapterTag != null) GameMode.QUIZ_CHALLENGE else null
        )
    }

    BackHandler(enabled = activeMode != null) {
        activeMode = null
        onClearInitialQuiz()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        when (val mode = activeMode) {
            GameMode.MATH_EXPRESSIONS -> {
                val questions = remember {
                    SeedContent.fractionImageQuestions.shuffled().take(5) +
                        SeedContent.mathExpressionQuestions.filter { it.formulaImageRes == null }.shuffled().take(5)
                }
                QuizGameView(
                    mode = mode,
                    questions = questions,
                    onBack = { activeMode = null },
                    onFinish = { score, total, bestStreak, bonusXp, bonusStars ->
                        val earnedStars = (mode.starReward * score / total.coerceAtLeast(1)).coerceAtLeast(6) + bonusStars
                        val earnedXp = (mode.xpReward * score / total.coerceAtLeast(1)).coerceAtLeast(20) + bonusXp
                        onQuizCompleted(mode.titleFa, SubjectId.MATH, score, total, earnedXp, earnedStars, bestStreak, bonusXp)
                        activeMode = null
                    }
                )
            }

            GameMode.QUIZ_CHALLENGE, GameMode.DAILY_CHALLENGE, GameMode.ADVENTURE_MISSION -> {
                val questions = remember(mode, initialQuizSubjectId, initialQuizChapterTag) {
                    when {
                        initialQuizChapterTag != null -> {
                            val chapterQs = SeedContent.questionsForChapter(initialQuizChapterTag)
                            if (chapterQs.isNotEmpty()) chapterQs.shuffled().take(12) else SeedContent.quizQuestions.shuffled().take(10)
                        }
                        initialQuizSubjectId != null -> {
                            val filtered = (SeedContent.quizQuestions + SeedContent.mathExpressionQuestions)
                                .distinctBy { it.id }
                                .filter { it.subjectId == initialQuizSubjectId }
                            if (filtered.size >= 4) filtered.shuffled().take(10) else SeedContent.quizQuestions.shuffled().take(10)
                        }
                        mode == GameMode.DAILY_CHALLENGE -> {
                            SeedContent.fractionImageQuestions.shuffled().take(2) +
                                SeedContent.mathExpressionQuestions.filter { it.formulaImageRes == null }.shuffled().take(2) +
                                SeedContent.quizQuestions.shuffled().take(4) +
                                SeedContent.trueFalseQuestions.shuffled().take(2)
                        }
                        mode == GameMode.ADVENTURE_MISSION -> {
                            SeedContent.quizQuestions.shuffled().take(7) +
                                SeedContent.fractionImageQuestions.shuffled().take(3)
                        }
                        else -> SeedContent.quizQuestions.shuffled().take(10)
                    }
                }
                QuizGameView(
                    mode = mode,
                    questions = questions,
                    onBack = {
                        activeMode = null
                        onClearInitialQuiz()
                    },
                    onFinish = { score, total, bestStreak, bonusXp, bonusStars ->
                        val earnedStars = (mode.starReward * score / total.coerceAtLeast(1)).coerceAtLeast(5) + bonusStars
                        val earnedXp = (mode.xpReward * score / total.coerceAtLeast(1)).coerceAtLeast(15) + bonusXp
                        onQuizCompleted(mode.titleFa, initialQuizSubjectId ?: SubjectId.MATH, score, total, earnedXp, earnedStars, bestStreak, bonusXp)
                        activeMode = null
                        onClearInitialQuiz()
                    }
                )
            }

            GameMode.TRUE_FALSE -> {
                val questions = remember { SeedContent.trueFalseQuestions.shuffled().take(10) }
                QuizGameView(
                    mode = mode,
                    questions = questions,
                    onBack = { activeMode = null },
                    onFinish = { score, total, bestStreak, bonusXp, bonusStars ->
                        val earnedStars = (mode.starReward * score / total.coerceAtLeast(1)).coerceAtLeast(5) + bonusStars
                        val earnedXp = (mode.xpReward * score / total.coerceAtLeast(1)).coerceAtLeast(15) + bonusXp
                        onQuizCompleted(mode.titleFa, SubjectId.SCIENCE, score, total, earnedXp, earnedStars, bestStreak, bonusXp)
                        activeMode = null
                    }
                )
            }

            GameMode.MEMORY_GAME -> {
                MemoryGameView(
                    onBack = { activeMode = null },
                    onFinish = { moves, bestStreak ->
                        val stars = (if (moves <= 10) 20 else 12) + if (bestStreak >= 2) 3 else 0
                        val bonusXp = if (bestStreak >= 2) bestStreak * 5 else 0
                        onQuizCompleted("بازی حافظه", SubjectId.ART, 4, 4, 45 + bonusXp, stars, bestStreak, bonusXp)
                        activeMode = null
                    }
                )
            }

            GameMode.WORD_BUILDER -> {
                WordBuilderGameView(
                    onBack = { activeMode = null },
                    onFinish = { solved, total, bestStreak, bonusXp, bonusStars ->
                        val stars = (mode.starReward * solved / total.coerceAtLeast(1)).coerceAtLeast(6) + bonusStars
                        onQuizCompleted(mode.titleFa, SubjectId.PERSIAN, solved, total, 45 + bonusXp, stars, bestStreak, bonusXp)
                        activeMode = null
                    }
                )
            }

            null -> {
                GamesHubContent(
                    uiState = uiState,
                    onSelectMode = { activeMode = it },
                    onOpenLessonGamesBrowser = onOpenLessonGamesBrowser
                )
            }
        }
    }
}

@Composable
private fun GamesHubContent(
    uiState: PanjomestanUiState,
    onSelectMode: (GameMode) -> Unit,
    onOpenLessonGamesBrowser: () -> Unit
) {
    val profile = uiState.profile
    val weekly = uiState.weeklyChallenge

    Box(modifier = Modifier.fillMaxSize()) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Text(
                    text = "میدان بازی و چالش‌ها",
                    style = MaterialTheme.typography.headlineMedium,
                    color = DeepBlue,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "۷ بازی آموزشی جذاب با بانک سؤال کامل پنجم ابتدایی!",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    StatBadgePill(Icons.Rounded.Star, "${profile.totalStars.toPersianDigits()} ستاره", GoldenDeep, GoldenSoft, Modifier.weight(1f))
                    StatBadgePill(Icons.Rounded.Bolt, "${profile.totalXp.toPersianDigits()} XP", Turquoise, TurquoiseSoft, Modifier.weight(1f))
                    StatBadgePill(Icons.Rounded.LocalFireDepartment, "${profile.streakDays.toPersianDigits()} روز", AdventureOrange, AdventureOrangeSoft, Modifier.weight(1f))
                }
            }

            // Weekly Challenge Banner
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.horizontalGradient(listOf(DeepBlue, AdventureOrange)))
                            .padding(18.dp)
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Icon(Icons.Rounded.EmojiEvents, contentDescription = null, tint = GoldenYellow)
                                Text(weekly.titleFa.toPersianDigits(), style = MaterialTheme.typography.titleMedium, color = PureWhite, fontWeight = FontWeight.Bold)
                            }
                            Text(weekly.subtitleFa.toPersianDigits(), style = MaterialTheme.typography.bodySmall, color = PureWhite.copy(alpha = 0.9f))
                            LinearProgressIndicator(
                                progress = { weekly.progress.toFloat() / weekly.target.toFloat() },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(10.dp)
                                    .clip(RoundedCornerShape(50)),
                                color = GoldenYellow,
                                trackColor = PureWhite.copy(alpha = 0.25f)
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${weekly.progress.toPersianDigits()} از ${weekly.target.toPersianDigits()} فعالیت",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = PureWhite
                                )
                                Text(
                                    text = "جایزه: +${weekly.rewardStars.toPersianDigits()} ستاره",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = GoldenYellow,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Dedicated 98 Offline Lesson Games Hub (All 6 Textbooks)
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .clickable(onClick = onOpenLessonGamesBrowser)
                        .testTag("open_all_lesson_games_card"),
                    shape = RoundedCornerShape(22.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.horizontalGradient(listOf(Turquoise, DeepBlue)))
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(54.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(PureWhite.copy(alpha = 0.18f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.SportsEsports,
                                contentDescription = "بازی‌های اختصاصی درس‌ها",
                                tint = GoldenYellow,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "بازی‌های اختصاصی تمام درس‌ها (${SeedContent.allLessons.size.toPersianDigits()} بازی)",
                                style = MaterialTheme.typography.titleMedium,
                                color = PureWhite,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "هر ۶ کتاب درسی • ۸ سبک بازی آفلاین (حافظه، تطبیق، کلمه، جورچین و...)",
                                style = MaterialTheme.typography.bodySmall,
                                color = PureWhite.copy(alpha = 0.9f)
                            )
                        }
                    }
                }
            }

            items(GameMode.entries) { mode ->
                val (icon, bgColor, accent) = gameModeStyle(mode)
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectMode(mode) }
                        .testTag("game_mode_${mode.name.lowercase()}"),
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .background(bgColor),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(icon, contentDescription = mode.titleFa, tint = accent, modifier = Modifier.size(30.dp))
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(mode.titleFa, style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                            Text(mode.subtitleFa, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            Spacer(modifier = Modifier.height(6.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                StatBadgePill(Icons.Rounded.Star, "+${mode.starReward}", GoldenDeep, GoldenSoft)
                                StatBadgePill(Icons.Rounded.Bolt, "+${mode.xpReward}", Turquoise, TurquoiseSoft)
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun gameModeStyle(mode: GameMode): Triple<ImageVector, Color, Color> = when (mode) {
    GameMode.QUIZ_CHALLENGE -> Triple(Icons.Rounded.Quiz, SubjectMathBg, DeepBlue)
    GameMode.MATH_EXPRESSIONS -> Triple(Icons.Rounded.Calculate, SubjectMathBg, Turquoise)
    GameMode.TRUE_FALSE -> Triple(Icons.Rounded.Flaky, TurquoiseSoft, Turquoise)
    GameMode.MEMORY_GAME -> Triple(Icons.Rounded.Extension, AdventureOrangeSoft, AdventureOrange)
    GameMode.WORD_BUILDER -> Triple(Icons.Rounded.Spellcheck, SubjectPersianBg, SubjectPersianColor)
    GameMode.DAILY_CHALLENGE -> Triple(Icons.Rounded.AutoAwesome, GoldenSoft, GoldenDeep)
    GameMode.ADVENTURE_MISSION -> Triple(Icons.Rounded.Explore, SuccessGreenSoft, SuccessGreen)
}

@Composable
private fun QuizGameView(
    mode: GameMode,
    questions: List<QuizQuestion>,
    onBack: () -> Unit,
    onFinish: (score: Int, total: Int, bestStreak: Int, bonusXp: Int, bonusStars: Int) -> Unit
) {
    var currentIndex by remember(questions) { mutableIntStateOf(0) }
    val voice = LocalYooziVoice.current
    var selectedOption by remember(questions) { mutableIntStateOf(-1) }
    var score by remember(questions) { mutableIntStateOf(0) }
    var streak by remember(questions) { mutableIntStateOf(0) }
    var bestStreak by remember(questions) { mutableIntStateOf(0) }
    var totalBonusXp by remember(questions) { mutableIntStateOf(0) }
    var totalBonusStars by remember(questions) { mutableIntStateOf(0) }
    var confettiTrigger by remember(questions) { mutableIntStateOf(0) }
    var burstTrigger by remember(questions) { mutableIntStateOf(0) }
    var lastBurstLabel by remember(questions) { mutableStateOf("") }
    var lastBurstIsCombo by remember(questions) { mutableStateOf(false) }

    val question = questions[currentIndex.coerceIn(0, questions.lastIndex)]
    val answered = selectedOption != -1
    val isCorrect = selectedOption == question.correctIndex
    val feedback = remember(question.id, answered, isCorrect, streak) {
        if (!answered) null
        else if (isCorrect) {
            YooziFeedbackBank.positiveFeedback(
                subjectId = question.subjectId,
                streak = streak,
                seed = question.id.hashCode() + currentIndex
            )
        } else {
            YooziFeedbackBank.correctiveFeedback(
                subjectId = question.subjectId,
                seed = question.id.hashCode() + currentIndex
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            PanjomestanTopBar(
                title = mode.titleFa,
                onBackClick = onBack,
                trailing = {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        if (streak >= 2) {
                            StatBadgePill(
                                icon = Icons.Rounded.LocalFireDepartment,
                                label = "×${streak.toPersianDigits()}",
                                tint = AdventureOrange,
                                backgroundColor = AdventureOrangeSoft
                            )
                        }
                        StatBadgePill(
                            icon = Icons.Rounded.Star,
                            label = "${(currentIndex + 1).toPersianDigits()}/${questions.size.toPersianDigits()}",
                            tint = GoldenDeep,
                            backgroundColor = GoldenSoft
                        )
                    }
                }
            )
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size.toFloat() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(10.dp)
                        .clip(RoundedCornerShape(50)),
                    color = Turquoise,
                    trackColor = TurquoiseSoft
                )

                // Yoozi question card with optional proper LTR math expression
                Card(
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderSoft)
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AsyncAssetImage(
                                resId = R.drawable.img_yoozi_icon,
                                contentDescription = "یوزی",
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                            )
                            Text(
                                text = if (!answered) "یوزی می‌پرسه:" else feedback?.headlineFa.orEmpty(),
                                style = MaterialTheme.typography.titleSmall,
                                color = if (!answered) DeepBlue else if (isCorrect) SuccessGreen else AdventureOrange,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = question.promptFa.toPersianDigits(),
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold
                        )
                        if (question.formulaImageRes != null) {
                            TextbookImageCard(
                                resId = question.formulaImageRes,
                                captionFa = question.formulaImageCaptionFa?.toPersianDigits()
                            )
                        }
                        if (!question.mathFormula.isNullOrBlank()) {
                            MathExpressionCard(
                                expression = question.mathFormula,
                                fontSize = 21.sp
                            )
                        }
                    }
                }

                // Options with smart math fraction rendering
                question.options.forEachIndexed { idx, opt ->
                    val bg by animateColorAsState(
                        when {
                            !answered -> PureWhite
                            idx == question.correctIndex -> SuccessGreenSoft
                            idx == selectedOption -> ErrorCoralSoft
                            else -> PureWhite.copy(alpha = 0.7f)
                        },
                        label = "opt_bg"
                    )
                    val border = when {
                        !answered -> BorderSoft
                        idx == question.correctIndex -> SuccessGreen
                        idx == selectedOption -> ErrorCoral
                        else -> BorderSoft
                    }
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable(enabled = !answered) {
                                selectedOption = idx
                                if (idx == question.correctIndex) {
                                    score++
                                    streak++
                                    if (streak > bestStreak) bestStreak = streak
                                    val bXp = YooziFeedbackBank.streakBonusXp(streak)
                                    val bStars = YooziFeedbackBank.streakBonusStars(streak)
                                    totalBonusXp += bXp
                                    totalBonusStars += bStars
                                    confettiTrigger++
                                    burstTrigger++
                                    lastBurstIsCombo = streak >= 2
                                    lastBurstLabel = when {
                                        streak >= 2 && bStars > 0 -> "کمبو ×${streak.toPersianDigits()} • +${bXp.toPersianDigits()} XP • +${bStars.toPersianDigits()} ستاره"
                                        streak >= 2 -> "کمبو ×${streak.toPersianDigits()} • +${bXp.toPersianDigits()} XP!"
                                        else -> "درست! +۱ امتیاز!"
                                    }
                                    val fb = YooziFeedbackBank.positiveFeedback(
                                        subjectId = question.subjectId,
                                        streak = streak,
                                        seed = question.id.hashCode() + currentIndex
                                    )
                                    voice?.speakPositiveFeedback(
                                        headline = fb.headlineFa,
                                        subtitle = fb.subtitleFa,
                                        bonusText = if (streak >= 2 && bXp > 0) "${bXp.toPersianDigits()} امتیاز جایزه‌ی کمبو گرفتی!" else null
                                    )
                                } else {
                                    streak = 0
                                    val fb = YooziFeedbackBank.correctiveFeedback(
                                        subjectId = question.subjectId,
                                        seed = question.id.hashCode() + currentIndex
                                    )
                                    voice?.speakCorrectiveFeedback(
                                        headline = fb.headlineFa,
                                        correctAnswer = question.options.getOrNull(question.correctIndex),
                                        tip = question.explanationFa,
                                        subtitle = fb.subtitleFa
                                    )
                                }
                            }
                            .testTag("quiz_option_$idx"),
                        color = bg,
                        border = BorderStroke(1.5.dp, border),
                        shadowElevation = 1.dp
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(modifier = Modifier.weight(1f)) {
                                SmartOptionLabel(
                                    text = opt,
                                    color = DeepBlue,
                                    isBold = answered && idx == question.correctIndex
                                )
                            }
                            if (answered && idx == question.correctIndex) {
                                Icon(Icons.Rounded.CheckCircle, contentDescription = "پاسخ صحیح", tint = SuccessGreen)
                            }
                        }
                    }
                }

                if (answered && feedback != null) {
                    YooziFeedbackCard(
                        visible = true,
                        isCorrect = isCorrect,
                        feedback = feedback,
                        correctAnswerLabel = if (!isCorrect) question.options.getOrNull(question.correctIndex) else null,
                        explanationFa = question.explanationFa,
                        explanationFormula = question.explanationFormula,
                        onReplayVoice = {
                            if (isCorrect) {
                                voice?.speakPositiveFeedback(feedback.headlineFa, feedback.subtitleFa)
                            } else {
                                voice?.speakCorrectiveFeedback(
                                    headline = feedback.headlineFa,
                                    correctAnswer = question.options.getOrNull(question.correctIndex),
                                    tip = question.explanationFa,
                                    subtitle = feedback.subtitleFa
                                )
                            }
                        }
                    )

                    Button(
                        onClick = {
                            if (currentIndex < questions.lastIndex) {
                                currentIndex++
                                selectedOption = -1
                            } else {
                                onFinish(score, questions.size, bestStreak, totalBonusXp, totalBonusStars)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("quiz_next_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                    ) {
                        Text(
                            text = if (currentIndex < questions.lastIndex) "سؤال بعدی" else "مشاهده نتیجه و دریافت جایزه",
                            color = PureWhite,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }
        }
        ConfettiBurstOverlay(triggerKey = confettiTrigger)
        FloatingScoreBurst(
            triggerKey = burstTrigger,
            labelFa = lastBurstLabel,
            isCombo = lastBurstIsCombo,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 104.dp)
        )
    }
}

private data class MemoryCardItem(
    val uid: Int,
    val pairId: Int,
    val label: String
)

@Composable
private fun MemoryGameView(
    onBack: () -> Unit,
    onFinish: (moves: Int, bestStreak: Int) -> Unit
) {
    val deckNames = remember { SeedContent.memoryDecks.keys.toList() }
    val voice = LocalYooziVoice.current
    var selectedDeck by remember { mutableStateOf(deckNames.first()) }
    val cards = remember(selectedDeck) {
        val list = mutableListOf<MemoryCardItem>()
        var uid = 0
        SeedContent.memoryDecks[selectedDeck].orEmpty().forEachIndexed { pairIdx, (a, b) ->
            list.add(MemoryCardItem(uid++, pairIdx, a))
            list.add(MemoryCardItem(uid++, pairIdx, b))
        }
        list.shuffled()
    }
    val matchedPairIds = remember(selectedDeck) { mutableStateListOf<Int>() }
    var firstSelected by remember(selectedDeck) { mutableStateOf<MemoryCardItem?>(null) }
    var secondSelected by remember(selectedDeck) { mutableStateOf<MemoryCardItem?>(null) }
    var moves by remember(selectedDeck) { mutableIntStateOf(0) }
    var streak by remember(selectedDeck) { mutableIntStateOf(0) }
    var bestStreak by remember(selectedDeck) { mutableIntStateOf(0) }
    var confettiTrigger by remember(selectedDeck) { mutableIntStateOf(0) }
    var burstTrigger by remember(selectedDeck) { mutableIntStateOf(0) }
    var feedbackMessage by remember(selectedDeck) { mutableStateOf("جفت‌های مرتبط را پیدا کن!") }
    var lastWasMatch by remember(selectedDeck) { mutableStateOf<Boolean?>(null) }

    val allMatched = matchedPairIds.size == (SeedContent.memoryDecks[selectedDeck]?.size ?: 4)

    Box(modifier = Modifier.fillMaxSize()) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 600.dp)
    ) {
        PanjomestanTopBar(
            title = "بازی حافظه",
            onBackClick = onBack,
            trailing = {
                StatBadgePill(Icons.Rounded.Extension, "${moves} حرکت", AdventureOrange, AdventureOrangeSoft)
            }
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Deck Selector
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(deckNames) { name ->
                    val chosen = name == selectedDeck
                    Surface(
                        modifier = Modifier
                            .height(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { selectedDeck = name },
                        color = if (chosen) DeepBlue else PureWhite,
                        border = BorderStroke(1.dp, if (chosen) DeepBlue else BorderSoft)
                    ) {
                        Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp)) {
                            Text(name, color = if (chosen) PureWhite else DeepBlue, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = when (lastWasMatch) {
                    true -> SuccessGreenSoft
                    false -> GoldenSoft
                    null -> PureWhite
                },
                border = BorderStroke(
                    1.dp,
                    when (lastWasMatch) {
                        true -> SuccessGreen
                        false -> AdventureOrange.copy(alpha = 0.6f)
                        null -> BorderSoft
                    }
                )
            ) {
                Text(
                    text = feedbackMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = DeepBlue,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp)
                )
            }

            cards.chunked(2).forEach { rowCards ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    rowCards.forEach { card ->
                        val isMatched = matchedPairIds.contains(card.pairId)
                        val isFlipped = isMatched || firstSelected?.uid == card.uid || secondSelected?.uid == card.uid
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .height(88.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .clickable(enabled = !isMatched) {
                                    if (firstSelected == null) {
                                        firstSelected = card
                                    } else if (secondSelected == null && firstSelected?.uid != card.uid) {
                                        moves++
                                        if (firstSelected!!.pairId == card.pairId) {
                                            matchedPairIds.add(card.pairId)
                                            firstSelected = null
                                            streak++
                                            if (streak > bestStreak) bestStreak = streak
                                            confettiTrigger++
                                            burstTrigger++
                                            lastWasMatch = true
                                            val fb = YooziFeedbackBank.positiveFeedback(SubjectId.ART, streak, moves)
                                            feedbackMessage = fb.headlineFa
                                            voice?.speakPositiveFeedback(fb.headlineFa, fb.subtitleFa)
                                        } else {
                                            secondSelected = card
                                            streak = 0
                                            lastWasMatch = false
                                            feedbackMessage = "جای این دو کارت رو به خاطر بسپار و دوباره تلاش کن!"
                                            voice?.speak("جای این دو کارت رو به خاطر بسپار و دوباره تلاش کن!", sfx = YooziSfx.WRONG)
                                        }
                                    } else {
                                        firstSelected = card
                                        secondSelected = null
                                    }
                                }
                                .testTag("memory_card_${card.uid}"),
                            shape = RoundedCornerShape(20.dp),
                            color = when {
                                isMatched -> SuccessGreenSoft
                                isFlipped -> GoldenSoft
                                else -> DeepBlue
                            },
                            border = BorderStroke(
                                2.dp,
                                when {
                                    isMatched -> SuccessGreen
                                    isFlipped -> GoldenYellow
                                    else -> DeepBlue
                                }
                            )
                        ) {
                            Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                                if (isFlipped) {
                                    SmartOptionLabel(
                                        text = card.label,
                                        color = DeepBlue,
                                        isBold = true
                                    )
                                } else {
                                    Text(
                                        text = "؟",
                                        style = MaterialTheme.typography.headlineLarge,
                                        color = GoldenYellow,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
            }

            if (allMatched) {
                Button(
                    onClick = { onFinish(moves, bestStreak) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("memory_claim_reward_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AdventureOrange)
                ) {
                    Text("آفرین! دریافت ستاره‌های جایزه", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
        }
        ConfettiBurstOverlay(triggerKey = confettiTrigger)
        FloatingScoreBurst(
            triggerKey = burstTrigger,
            labelFa = if (streak >= 2) "کمبو ×${streak.toPersianDigits()}! جفت عالی!" else "جفت درست!",
            isCombo = streak >= 2,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 104.dp)
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun WordBuilderGameView(
    onBack: () -> Unit,
    onFinish: (solved: Int, total: Int, bestStreak: Int, bonusXp: Int, bonusStars: Int) -> Unit
) {
    val puzzles = remember { SeedContent.wordPuzzles.shuffled().take(6) }
    val voice = LocalYooziVoice.current
    var currentIndex by remember { mutableIntStateOf(0) }
    val puzzle = puzzles[currentIndex]
    val shuffledLetters = remember(puzzle.id) { puzzle.letters.shuffled() }
    val selectedIndices = remember(puzzle.id) { mutableStateListOf<Int>() }
    var checkedCorrect by remember(puzzle.id) { mutableStateOf<Boolean?>(null) }
    var solvedCount by remember { mutableIntStateOf(0) }
    var streak by remember { mutableIntStateOf(0) }
    var bestStreak by remember { mutableIntStateOf(0) }
    var totalBonusXp by remember { mutableIntStateOf(0) }
    var totalBonusStars by remember { mutableIntStateOf(0) }
    var confettiTrigger by remember { mutableIntStateOf(0) }
    var burstTrigger by remember { mutableIntStateOf(0) }

    val builtWord = selectedIndices.joinToString("") { shuffledLetters[it] }
    val feedback = remember(puzzle.id, checkedCorrect, streak) {
        when (checkedCorrect) {
            true -> YooziFeedbackBank.positiveFeedback(SubjectId.PERSIAN, streak, currentIndex + 3)
            false -> YooziFeedbackBank.correctiveFeedback(SubjectId.PERSIAN, currentIndex + 3)
            null -> null
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.TopCenter)
        ) {
            PanjomestanTopBar(
                title = "معمای واژه‌ها و علوم",
                onBackClick = onBack,
                trailing = {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        if (streak >= 2) {
                            StatBadgePill(Icons.Rounded.LocalFireDepartment, "×${streak.toPersianDigits()}", AdventureOrange, AdventureOrangeSoft)
                        }
                        StatBadgePill(Icons.Rounded.Star, "${(currentIndex + 1).toPersianDigits()}/${puzzles.size.toPersianDigits()}", GoldenDeep, GoldenSoft)
                    }
                }
            )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LinearProgressIndicator(
                progress = { (currentIndex + 1).toFloat() / puzzles.size.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(10.dp)
                    .clip(RoundedCornerShape(50)),
                color = SubjectPersianColor,
                trackColor = SubjectPersianBg
            )

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                border = BorderStroke(1.dp, BorderSoft)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text("سرنخ یوزی:", style = MaterialTheme.typography.labelLarge, color = SubjectPersianColor, fontWeight = FontWeight.Bold)
                    Text(puzzle.clueFa.toPersianDigits(), style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                    Text(
                        text = "تعداد حرف: ${puzzle.answerFa.length.toPersianDigits()} حرف",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary
                    )
                }
            }

            // Built word display
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = when (checkedCorrect) {
                    true -> SuccessGreenSoft
                    false -> ErrorCoralSoft
                    null -> GoldenSoft
                },
                border = BorderStroke(
                    1.5.dp,
                    when (checkedCorrect) {
                        true -> SuccessGreen
                        false -> ErrorCoral
                        null -> GoldenYellow
                    }
                )
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = builtWord.ifBlank { "حروف را انتخاب کن..." },
                        style = MaterialTheme.typography.headlineSmall,
                        color = DeepBlue,
                        modifier = Modifier.weight(1f),
                        textAlign = TextAlign.Center
                    )
                    IconButton(
                        onClick = {
                            if (selectedIndices.isNotEmpty() && checkedCorrect != true) {
                                selectedIndices.removeAt(selectedIndices.lastIndex)
                                checkedCorrect = null
                            }
                        }
                    ) {
                        Icon(Icons.Rounded.Backspace, contentDescription = "پاک کردن آخرین حرف", tint = DeepBlue)
                    }
                }
            }

            // Letter tiles
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                shuffledLetters.forEachIndexed { idx, letter ->
                    val used = selectedIndices.contains(idx)
                    Surface(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(enabled = !used && checkedCorrect != true) {
                                selectedIndices.add(idx)
                                checkedCorrect = null
                            },
                        color = if (used) BorderSoft.copy(alpha = 0.5f) else DeepBlue,
                        shadowElevation = if (used) 0.dp else 3.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = letter,
                                style = MaterialTheme.typography.headlineSmall,
                                color = if (used) TextSecondary else GoldenYellow
                            )
                        }
                    }
                }
            }

            if (checkedCorrect == null) {
                Button(
                    onClick = {
                        val correct = builtWord == puzzle.answerFa
                        checkedCorrect = correct
                        if (correct) {
                            solvedCount++
                            streak++
                            if (streak > bestStreak) bestStreak = streak
                            val bXp = YooziFeedbackBank.streakBonusXp(streak)
                            totalBonusXp += bXp
                            totalBonusStars += YooziFeedbackBank.streakBonusStars(streak)
                            confettiTrigger++
                            burstTrigger++
                            val fb = YooziFeedbackBank.positiveFeedback(SubjectId.PERSIAN, streak, currentIndex + 3)
                            voice?.speakPositiveFeedback(
                                headline = fb.headlineFa,
                                subtitle = fb.subtitleFa,
                                bonusText = if (streak >= 2 && bXp > 0) "${bXp.toPersianDigits()} امتیاز جایزه‌ی کمبو گرفتی!" else null
                            )
                        } else {
                            streak = 0
                            val fb = YooziFeedbackBank.correctiveFeedback(SubjectId.PERSIAN, currentIndex + 3)
                            voice?.speakCorrectiveFeedback(
                                headline = fb.headlineFa,
                                correctAnswer = puzzle.answerFa,
                                tip = puzzle.explanationFa,
                                subtitle = fb.subtitleFa
                            )
                        }
                    },
                    enabled = builtWord.length >= 2,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("word_check_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AdventureOrange)
                ) {
                    Text("بررسی پاسخ", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                }
            } else if (feedback != null) {
                YooziFeedbackCard(
                    visible = true,
                    isCorrect = checkedCorrect == true,
                    feedback = feedback,
                    correctAnswerLabel = if (checkedCorrect == false) puzzle.answerFa else null,
                    explanationFa = puzzle.explanationFa,
                    onReplayVoice = {
                        if (checkedCorrect == true) {
                            voice?.speakPositiveFeedback(feedback.headlineFa, feedback.subtitleFa)
                        } else {
                            voice?.speakCorrectiveFeedback(
                                headline = feedback.headlineFa,
                                correctAnswer = puzzle.answerFa,
                                tip = puzzle.explanationFa,
                                subtitle = feedback.subtitleFa
                            )
                        }
                    }
                )
                Button(
                    onClick = {
                        if (currentIndex < puzzles.lastIndex) {
                            currentIndex++
                        } else {
                            onFinish(solvedCount, puzzles.size, bestStreak, totalBonusXp, totalBonusStars)
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("word_next_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                ) {
                    Text(
                        text = if (currentIndex < puzzles.lastIndex) "معمای بعدی" else "پایان و دریافت جایزه",
                        color = PureWhite,
                        style = MaterialTheme.typography.labelLarge
                    )
                }
            }
        }
        }
        ConfettiBurstOverlay(triggerKey = confettiTrigger)
        FloatingScoreBurst(
            triggerKey = burstTrigger,
            labelFa = if (streak >= 2) "کمبو ×${streak.toPersianDigits()}! آفرین!" else "واژه درست!",
            isCombo = streak >= 2,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 104.dp)
        )
    }
}
