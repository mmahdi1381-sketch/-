package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.VolumeUp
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
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.LocalYooziVoice
import com.example.cinema.CinemaCatalog
import com.example.cinema.CinemaVideoItem
import com.example.data.seed.SeedContent
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.ui.components.AsyncAssetImage
import com.example.ui.components.ConfettiBurstOverlay
import com.example.ui.components.FloatingScoreBurst
import com.example.ui.components.LessonCoverRegistry
import com.example.ui.components.MathExpressionCard
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.components.SmartOptionLabel
import com.example.ui.components.StatBadgePill
import com.example.ui.components.TextbookImageCard
import com.example.ui.components.YooziFeedbackBank
import com.example.ui.components.YooziFeedbackCard
import com.example.ui.components.YooziLessonBanner
import com.example.ui.components.lessonIllustrationRes
import com.example.ui.components.subjectIllustrationRes
import com.example.ui.components.subjectStyle
import com.example.ui.components.toPersianDigits
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.ErrorCoralSoft
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun LearnScreen(
    uiState: PanjomestanUiState,
    initialSubjectId: SubjectId?,
    initialLesson: LessonModel?,
    onClearInitialSelection: () -> Unit,
    onCompleteLesson: (LessonModel, Boolean) -> Unit,
    onStartSubjectQuiz: (SubjectId) -> Unit,
    onStartChapterQuiz: (SubjectId, String) -> Unit = { s, _ -> onStartSubjectQuiz(s) },
    onOpenLibrary: () -> Unit,
    onPlayLessonGame: (LessonModel) -> Unit = {},
    onOpenCinema: () -> Unit = {},
    onPlayCinemaItem: (CinemaVideoItem) -> Unit = {},
    onOpenWorksheets: () -> Unit = {},
    onOpenLessonWorksheet: (LessonModel) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var selectedSubjectId by remember(initialSubjectId) { mutableStateOf(initialSubjectId) }
    var selectedLesson by remember(initialLesson) { mutableStateOf(initialLesson) }

    BackHandler(enabled = selectedLesson != null || selectedSubjectId != null) {
        if (selectedLesson != null) {
            selectedLesson = null
            onClearInitialSelection()
        } else if (selectedSubjectId != null) {
            selectedSubjectId = null
            onClearInitialSelection()
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        when {
            selectedLesson != null -> {
                LessonDetailContent(
                    lesson = selectedLesson!!,
                    isCompleted = uiState.completedLessonIds.contains(selectedLesson!!.id),
                    onBack = {
                        selectedLesson = null
                        onClearInitialSelection()
                    },
                    onComplete = { solvedExercise -> onCompleteLesson(selectedLesson!!, solvedExercise) },
                    onTakeQuiz = { onStartSubjectQuiz(selectedLesson!!.subjectId) },
                    onPlayGame = { onPlayLessonGame(selectedLesson!!) },
                    onPlayVideo = onPlayCinemaItem,
                    onOpenWorksheet = { onOpenLessonWorksheet(selectedLesson!!) }
                )
            }

            selectedSubjectId != null -> {
                val subject = SeedContent.subjectById(selectedSubjectId!!)
                SubjectDetailContent(
                    subject = subject,
                    completedIds = uiState.completedLessonIds,
                    onBack = {
                        selectedSubjectId = null
                        onClearInitialSelection()
                    },
                    onOpenLesson = { selectedLesson = it },
                    onStartQuiz = { onStartSubjectQuiz(subject.id) },
                    onStartChapterQuiz = { chapterId -> onStartChapterQuiz(subject.id, chapterId) }
                )
            }

            else -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .widthIn(max = 640.dp)
                        .align(Alignment.TopCenter),
                    contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 96.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = "یادگیری و درس‌ها",
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = DeepBlue,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "یک درس را انتخاب کن و همراه یوزی پیش برو!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable(onClick = onOpenCinema)
                                        .testTag("learn_open_cinema_button"),
                                    color = DeepBlue
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Movie,
                                            contentDescription = "سینمای آموزشی",
                                            tint = GoldenYellow,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Text(
                                            text = "سینما",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = PureWhite,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable(onClick = onOpenLibrary)
                                        .testTag("learn_open_library_button"),
                                    color = TurquoiseSoft,
                                    border = BorderStroke(1.dp, Turquoise.copy(alpha = 0.4f))
                                ) {
                                    Text(
                                        text = "کتابخانه",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable(onClick = onOpenWorksheets)
                                .testTag("learn_open_worksheets_card"),
                            color = PureWhite,
                            border = BorderStroke(1.2.dp, DeepBlue.copy(alpha = 0.22f))
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(44.dp)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(DeepBlue),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Description,
                                        contentDescription = "کاربرگ‌های آموزشی",
                                        tint = GoldenYellow,
                                        modifier = Modifier.size(22.dp)
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = "کاربرگ‌های آموزشی پنجمستان (۹۸ PDF)",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = DeepBlue
                                    )
                                    Text(
                                        text = "پیش‌نمایش و دانلود چاپی A4 یا ZIP کل هر کتاب",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }

                    items(SeedContent.subjects) { subject ->
                        val style = subjectStyle(subject.id)
                        val doneCount = subject.chapters.flatMap { it.lessons }
                            .count { uiState.completedLessonIds.contains(it.id) }
                        val progress = if (subject.totalLessons > 0) doneCount.toFloat() / subject.totalLessons else 0f
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { selectedSubjectId = subject.id }
                                .testTag("subject_card_${subject.id.key}"),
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
                                        .size(66.dp)
                                        .clip(RoundedCornerShape(18.dp))
                                        .background(style.bgColor),
                                    contentAlignment = Alignment.Center
                                ) {
                                    AsyncAssetImage(
                                        resId = subjectIllustrationRes(subject.id),
                                        contentDescription = "تصویر انیمیشنی ${subject.titleFa} با یوزی",
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = subject.titleFa,
                                            style = MaterialTheme.typography.titleMedium,
                                            color = DeepBlue,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Surface(
                                            shape = RoundedCornerShape(50),
                                            color = style.bgColor
                                        ) {
                                            Text(
                                                text = subject.mapZoneNameFa,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = style.color,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = subject.descriptionFa,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary
                                    )
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        LinearProgressIndicator(
                                            progress = { progress },
                                            modifier = Modifier
                                                .weight(1f)
                                                .height(8.dp)
                                                .clip(RoundedCornerShape(50)),
                                            color = style.color,
                                            trackColor = style.bgColor
                                        )
                                        Text(
                                            text = "${doneCount.toPersianDigits()}/${subject.totalLessons.toPersianDigits()}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = DeepBlue,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SubjectDetailContent(
    subject: com.example.domain.model.SubjectModel,
    completedIds: Set<String>,
    onBack: () -> Unit,
    onOpenLesson: (LessonModel) -> Unit,
    onStartQuiz: () -> Unit,
    onStartChapterQuiz: (String) -> Unit
) {
    val style = subjectStyle(subject.id)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .widthIn(max = 640.dp)
    ) {
        PanjomestanTopBar(title = subject.titleFa, onBackClick = onBack)
        LazyColumn(
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = style.bgColor),
                    border = BorderStroke(1.dp, style.color.copy(alpha = 0.25f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        YooziLessonBanner(
                            resId = subjectIllustrationRes(subject.id),
                            contentDescription = "ماجراجویی ${subject.titleFa} با یوزی",
                            badgeText = subject.mapZoneNameFa,
                            accentColor = style.color,
                            testTag = "subject_banner_${subject.id.key}"
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(PureWhite),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(style.icon, contentDescription = null, tint = style.color, modifier = Modifier.size(26.dp))
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(subject.titleFa, style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                                Text(subject.descriptionFa, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                    }
                }
            }

            subject.chapters.forEach { chapter ->
                val chapterQuizCount = SeedContent.questionsForChapter(chapter.id).size
                item {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = chapter.titleFa,
                            style = MaterialTheme.typography.titleMedium,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        if (chapterQuizCount > 0) {
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onStartChapterQuiz(chapter.id) }
                                    .testTag("chapter_quiz_${chapter.id}"),
                                color = AdventureOrange.copy(alpha = 0.14f),
                                border = BorderStroke(1.dp, AdventureOrange.copy(alpha = 0.45f))
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Quiz,
                                        contentDescription = "آزمون فصل",
                                        tint = AdventureOrange,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Text(
                                        text = "آزمون (${chapterQuizCount.toPersianDigits()})",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }
                items(chapter.lessons) { lesson ->
                    val done = completedIds.contains(lesson.id)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(18.dp))
                            .clickable { onOpenLesson(lesson) }
                            .testTag("lesson_item_${lesson.id}"),
                        color = PureWhite,
                        border = BorderStroke(1.dp, if (done) SuccessGreen.copy(alpha = 0.4f) else BorderSoft)
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(if (done) SuccessGreenSoft else style.bgColor),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (done) Icons.Rounded.CheckCircle else Icons.Rounded.PlayCircle,
                                    contentDescription = if (done) "تکمیل شده" else "شروع درس",
                                    tint = if (done) SuccessGreen else style.color
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(lesson.titleFa.toPersianDigits(), style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(Icons.Rounded.Timer, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(14.dp))
                                    Text("${lesson.estimatedMinutes.toPersianDigits()} دقیقه • ویدئو + تمرین", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                }
                            }
                            StatBadgePill(
                                icon = Icons.Rounded.Star,
                                label = "+${lesson.starReward}",
                                tint = GoldenDeep,
                                backgroundColor = GoldenSoft
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
                Button(
                    onClick = onStartQuiz,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("subject_quiz_button"),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = AdventureOrange)
                ) {
                    Icon(Icons.Rounded.Quiz, contentDescription = null, tint = PureWhite)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("آزمون پایانی ${subject.titleFa}", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                }
            }
        }
    }
}

@Composable
private fun LessonDetailContent(
    lesson: LessonModel,
    isCompleted: Boolean,
    onBack: () -> Unit,
    onComplete: (solvedExercise: Boolean) -> Unit,
    onTakeQuiz: () -> Unit,
    onPlayGame: () -> Unit = {},
    onPlayVideo: (CinemaVideoItem) -> Unit = {},
    onOpenWorksheet: () -> Unit = {}
) {
    val style = subjectStyle(lesson.subjectId)
    val context = androidx.compose.ui.platform.LocalContext.current
    val gameMeta = remember(lesson.id) { LessonGameCatalog.metaFor(context, lesson.id) }
    val voice = LocalYooziVoice.current
    LaunchedEffect(lesson.id) {
        voice?.speakLessonIntro(lesson.titleFa, lesson.summaryFa)
    }
    var videoWatched by remember { mutableStateOf(false) }
    var selectedOption by remember(lesson.id) { mutableIntStateOf(-1) }
    var attemptCount by remember(lesson.id) { mutableIntStateOf(0) }
    var solvedOnce by remember(lesson.id) { mutableStateOf(false) }
    var confettiTrigger by remember(lesson.id) { mutableIntStateOf(0) }
    var burstTrigger by remember(lesson.id) { mutableIntStateOf(0) }
    var showHint by remember { mutableStateOf(false) }
    val isAnswerCorrect = selectedOption == lesson.correctOptionIndex
    val feedback = remember(lesson.id, selectedOption, attemptCount) {
        if (selectedOption == -1) null
        else if (isAnswerCorrect) {
            YooziFeedbackBank.positiveFeedback(
                subjectId = lesson.subjectId,
                streak = if (attemptCount == 1) 2 else 1,
                seed = lesson.id.hashCode() + attemptCount
            )
        } else {
            YooziFeedbackBank.correctiveFeedback(
                subjectId = lesson.subjectId,
                seed = lesson.id.hashCode() + attemptCount
            )
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter)
        ) {
            PanjomestanTopBar(title = lesson.titleFa.toPersianDigits(), onBackClick = onBack)
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
            // Video preview card — launches CinemaPlayerScreen offline
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        videoWatched = true
                        onPlayVideo(CinemaCatalog.episodeForLesson(context, lesson))
                    }
                    .testTag("lesson_video_card"),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = DeepBlue)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(if (videoWatched) SuccessGreen else GoldenYellow),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = if (videoWatched) Icons.Rounded.CheckCircle else Icons.Rounded.PlayCircle,
                            contentDescription = "پخش ویدئوی آموزشی",
                            tint = if (videoWatched) PureWhite else DeepBlue,
                            modifier = Modifier.size(32.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(lesson.videoTitleFa.toPersianDigits(), style = MaterialTheme.typography.titleSmall, color = PureWhite, fontWeight = FontWeight.Bold)
                        Text(
                            text = if (videoWatched) "دوباره در سینمای آموزشی ببین" else "پخش در سینمای آموزشی آفلاین • ${lesson.videoDurationFa.toPersianDigits()}",
                            style = MaterialTheme.typography.bodySmall,
                            color = GoldenYellow
                        )
                    }
                }
            }

            // Illustrated explanation card
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                border = BorderStroke(1.dp, BorderSoft)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        AsyncAssetImage(
                            resId = R.drawable.img_yoozi_icon,
                            contentDescription = "توضیح یوزی",
                            modifier = Modifier
                                .size(44.dp)
                                .clip(CircleShape)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text("آموزش مصور با یوزی", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                            Text(lesson.summaryFa.toPersianDigits(), style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                        IconButton(
                            onClick = { voice?.speakLessonIntro(lesson.titleFa, lesson.summaryFa) },
                            modifier = Modifier.testTag("lesson_intro_voice_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.VolumeUp,
                                contentDescription = "پخش توضیح صوتی یوزی",
                                tint = style.color
                            )
                        }
                    }
                    val coverSpec = remember(lesson.id) { LessonCoverRegistry.specFor(lesson) }
                    YooziLessonBanner(
                        resId = coverSpec.imageRes,
                        contentDescription = "تصویر انیمیشنی درسنامه «${lesson.titleFa}» با یوزی",
                        badgeText = coverSpec.badgeFa,
                        accentColor = coverSpec.accentColor,
                        coverSpec = coverSpec,
                        testTag = "lesson_yoozi_banner_${lesson.id}"
                    )
                    lesson.explanationParagraphs.forEach { para ->
                        Text(
                            text = "• ${para.toPersianDigits()}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = DeepBlue
                        )
                    }
                    if (!lesson.mathFormula.isNullOrBlank()) {
                        MathExpressionCard(
                            expression = lesson.mathFormula,
                            captionFa = lesson.mathFormulaCaptionFa?.toPersianDigits()
                        )
                    }
                    if (lesson.formulaImageRes != null) {
                        TextbookImageCard(
                            resId = lesson.formulaImageRes,
                            captionFa = lesson.formulaImageCaptionFa?.toPersianDigits()
                        )
                    }
                    if (lesson.extraImages.isNotEmpty()) {
                        Text(
                            text = "تصاویر برش‌خورده از کتاب درسی (برای بزرگ‌نمایی لمس کن):",
                            style = MaterialTheme.typography.titleSmall,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                        lesson.extraImages.forEach { (imgRes, caption) ->
                            TextbookImageCard(
                                resId = imgRes,
                                captionFa = caption.toPersianDigits()
                            )
                        }
                    }
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = GoldenSoft,
                        border = BorderStroke(1.dp, GoldenYellow)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = GoldenDeep)
                            Text(
                                text = "نکته طلایی: ${lesson.keyPointFa.toPersianDigits()}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = DeepBlue,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }
                }
            }

            // Interactive exercise
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = style.bgColor.copy(alpha = 0.6f)),
                border = BorderStroke(1.dp, style.color.copy(alpha = 0.25f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("تمرین تعاملی", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                        Surface(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(10.dp))
                                .clickable {
                                    val next = !showHint
                                    showHint = next
                                    if (next) {
                                        voice?.speakHint(lesson.exerciseHintFa)
                                    }
                                }
                                .testTag("lesson_hint_button"),
                            color = PureWhite
                        ) {
                            Text(
                                text = if (showHint) "بستن راهنما" else "راهنمای یوزی",
                                style = MaterialTheme.typography.labelMedium,
                                color = Turquoise,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }
                    Text(lesson.exercisePromptFa.toPersianDigits(), style = MaterialTheme.typography.bodyLarge, color = DeepBlue, fontWeight = FontWeight.Medium)
                    if (lesson.exerciseImageRes != null) {
                        TextbookImageCard(
                            resId = lesson.exerciseImageRes,
                            captionFa = "برای بزرگ‌نمایی عبارت کتاب لمس کن"
                        )
                    }
                    if (!lesson.exerciseFormula.isNullOrBlank()) {
                        MathExpressionCard(
                            expression = lesson.exerciseFormula,
                            backgroundColor = PureWhite,
                            borderColor = style.color.copy(alpha = 0.35f)
                        )
                    }
                    if (showHint) {
                        Text("💡 ${lesson.exerciseHintFa.toPersianDigits()}", style = MaterialTheme.typography.bodySmall, color = DeepBlue)
                    }
                    lesson.exerciseOptions.forEachIndexed { idx, opt ->
                        val picked = selectedOption == idx
                        val bg = when {
                            picked && idx == lesson.correctOptionIndex -> SuccessGreenSoft
                            picked && idx != lesson.correctOptionIndex -> ErrorCoralSoft
                            else -> PureWhite
                        }
                        val border = when {
                            picked && idx == lesson.correctOptionIndex -> SuccessGreen
                            picked && idx != lesson.correctOptionIndex -> ErrorCoral
                            else -> BorderSoft
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable {
                                    selectedOption = idx
                                    attemptCount++
                                    val correct = idx == lesson.correctOptionIndex
                                    if (correct) {
                                        solvedOnce = true
                                        confettiTrigger++
                                        burstTrigger++
                                        val fb = YooziFeedbackBank.positiveFeedback(
                                            subjectId = lesson.subjectId,
                                            streak = if (attemptCount == 1) 2 else 1,
                                            seed = lesson.id.hashCode() + attemptCount
                                        )
                                        voice?.speakPositiveFeedback(
                                            headline = fb.headlineFa,
                                            subtitle = fb.subtitleFa,
                                            bonusText = if (attemptCount == 1) "جایزه ویژه تمرین مال تو شد!" else null
                                        )
                                    } else {
                                        val fb = YooziFeedbackBank.correctiveFeedback(
                                            subjectId = lesson.subjectId,
                                            seed = lesson.id.hashCode() + attemptCount
                                        )
                                        voice?.speakCorrectiveFeedback(
                                            headline = fb.headlineFa,
                                            correctAnswer = lesson.exerciseOptions.getOrNull(lesson.correctOptionIndex),
                                            tip = lesson.exerciseHintFa,
                                            subtitle = fb.subtitleFa
                                        )
                                    }
                                }
                                .testTag("lesson_option_$idx"),
                            color = bg,
                            border = BorderStroke(1.5.dp, border)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(modifier = Modifier.weight(1f)) {
                                    SmartOptionLabel(
                                        text = opt,
                                        color = DeepBlue,
                                        isBold = picked
                                    )
                                }
                                if (picked) {
                                    Icon(
                                        imageVector = if (idx == lesson.correctOptionIndex) Icons.Rounded.CheckCircle else Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        tint = if (idx == lesson.correctOptionIndex) SuccessGreen else ErrorCoral
                                    )
                                }
                            }
                        }
                    }
                    if (feedback != null) {
                        YooziFeedbackCard(
                            visible = true,
                            isCorrect = isAnswerCorrect,
                            feedback = feedback,
                            correctAnswerLabel = if (!isAnswerCorrect) lesson.exerciseOptions.getOrNull(lesson.correctOptionIndex) else null,
                            explanationFa = lesson.exerciseHintFa,
                            retryHintFa = if (!isAnswerCorrect) "حالا دوباره گزینه درست رو لمس کن تا کاغذهای رنگی پخش بشن!" else if (!isCompleted) "جایزه ویژه تمرین: +۳ ستاره و +۱۵ تجربه موقع تکمیل درس!" else null,
                            onReplayVoice = {
                                if (isAnswerCorrect) {
                                    voice?.speakPositiveFeedback(
                                        headline = feedback.headlineFa,
                                        subtitle = feedback.subtitleFa
                                    )
                                } else {
                                    voice?.speakCorrectiveFeedback(
                                        headline = feedback.headlineFa,
                                        correctAnswer = lesson.exerciseOptions.getOrNull(lesson.correctOptionIndex),
                                        tip = lesson.exerciseHintFa,
                                        subtitle = feedback.subtitleFa
                                    )
                                }
                            }
                        )
                    }
                }
            }

            Button(
                onClick = { onComplete(solvedOnce) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("lesson_complete_button"),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = if (isCompleted) SuccessGreen else DeepBlue)
            ) {
                Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = PureWhite)
                Spacer(modifier = Modifier.width(8.dp))
                val totalReward = lesson.starReward + if (solvedOnce && !isCompleted) 3 else 0
                Text(
                    text = when {
                        isCompleted -> "مرور دوباره درس"
                        solvedOnce -> "تکمیل درس و دریافت +${totalReward.toPersianDigits()} ستاره (با جایزه تمرین!)"
                        else -> "تکمیل درس و دریافت +${lesson.starReward.toPersianDigits()} ستاره"
                    },
                    color = PureWhite,
                    style = MaterialTheme.typography.labelLarge
                )
            }

            // Dedicated Offline HTML5 Educational Game for this lesson
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(onClick = onPlayGame)
                    .testTag("lesson_play_game_button"),
                color = TurquoiseSoft,
                border = BorderStroke(1.5.dp, Turquoise)
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Turquoise),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.SportsEsports,
                            contentDescription = "بازی اختصاصی این درس",
                            tint = PureWhite,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "بازی اختصاصی این درس • ${gameMeta?.typeLabelFa ?: "چالش تعاملی"}",
                            style = MaterialTheme.typography.titleSmall,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${gameMeta?.gameTitleFa?.takeIf { it.isNotBlank() } ?: lesson.titleFa} (${(gameMeta?.stageCount ?: 3).toPersianDigits()} مرحله آفلاین)",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
            }

            // Dedicated 2-page A4 Printable PDF Worksheet for this lesson
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable(onClick = onOpenWorksheet)
                    .testTag("lesson_open_worksheet_button"),
                color = GoldenSoft,
                border = BorderStroke(1.2.dp, GoldenDeep.copy(alpha = 0.55f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(DeepBlue),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Description,
                            contentDescription = "کاربرگ PDF این درس",
                            tint = GoldenYellow,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "کاربرگ آموزشی چاپی این درس (۲ صفحه A4)",
                            style = MaterialTheme.typography.titleSmall,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "پیش‌نمایش آفلاین PDF با ۸ نوع تمرین و دانلود",
                            style = MaterialTheme.typography.bodySmall,
                            color = TextSecondary
                        )
                    }
                }
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(onClick = onTakeQuiz),
                color = AdventureOrange.copy(alpha = 0.14f),
                border = BorderStroke(1.dp, AdventureOrange.copy(alpha = 0.4f))
            ) {
                Row(
                    modifier = Modifier.padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Icon(Icons.Rounded.Quiz, contentDescription = null, tint = AdventureOrange)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("رفتن به چالش آزمون این درس", color = DeepBlue, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            }
        }
        ConfettiBurstOverlay(triggerKey = confettiTrigger)
        FloatingScoreBurst(
            triggerKey = burstTrigger,
            labelFa = if (attemptCount == 1) "+۱۵ تجربه و +۳ ستاره!" else "آفرین! درست شد!",
            isCombo = attemptCount == 1,
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 110.dp)
        )
    }
}
