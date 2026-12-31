package com.example.ui.screens

import android.app.Activity
import android.content.pm.ActivityInfo
import android.media.MediaPlayer
import android.net.Uri
import android.widget.VideoView
import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Forward10
import androidx.compose.material.icons.rounded.Fullscreen
import androidx.compose.material.icons.rounded.FullscreenExit
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Replay
import androidx.compose.material.icons.rounded.Replay10
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.SkipPrevious
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.R
import com.example.cinema.CinemaCatalog
import com.example.cinema.CinemaVideoItem
import com.example.cinema.VideoSourceType
import com.example.domain.model.LessonModel
import com.example.ui.components.AsyncAssetImage
import com.example.ui.components.MathExpressionCard
import com.example.ui.components.subjectStyle
import com.example.ui.components.toPersianDigits
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.io.File

@Composable
fun CinemaPlayerScreen(
    item: CinemaVideoItem,
    initialSoundEnabled: Boolean,
    onBack: () -> Unit,
    onOpenLessonGame: (LessonModel) -> Unit = {},
    modifier: Modifier = Modifier
) {
    var isFullscreen by remember { mutableStateOf(false) }
    val context = LocalContext.current
    val view = LocalView.current

    // Toggle immersive landscape fullscreen safely and always restore on exit
    DisposableEffect(isFullscreen) {
        val activity = context as? Activity
        val window = activity?.window
        if (isFullscreen && activity != null && window != null) {
            activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
            val controller = WindowCompat.getInsetsController(window, view)
            controller.systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            controller.hide(WindowInsetsCompat.Type.systemBars())
        }
        onDispose {
            if (isFullscreen && activity != null && window != null) {
                activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
                WindowCompat.getInsetsController(window, view).show(WindowInsetsCompat.Type.systemBars())
            }
        }
    }

    BackHandler {
        if (isFullscreen) isFullscreen = false else onBack()
    }

    if (item.sourceType == VideoSourceType.MP4_LOCAL && item.assetPath != null) {
        Mp4VideoPlayerContent(
            item = item,
            initialSoundEnabled = initialSoundEnabled,
            isFullscreen = isFullscreen,
            onToggleFullscreen = { isFullscreen = !isFullscreen },
            onBack = {
                if (isFullscreen) isFullscreen = false else onBack()
            },
            onOpenLessonGame = onOpenLessonGame,
            modifier = modifier
        )
    } else {
        StoryboardAnimatedPlayerContent(
            item = item,
            isFullscreen = isFullscreen,
            onToggleFullscreen = { isFullscreen = !isFullscreen },
            onBack = {
                if (isFullscreen) isFullscreen = false else onBack()
            },
            onOpenLessonGame = onOpenLessonGame,
            modifier = modifier
        )
    }
}

@Composable
private fun Mp4VideoPlayerContent(
    item: CinemaVideoItem,
    initialSoundEnabled: Boolean,
    isFullscreen: Boolean,
    onToggleFullscreen: () -> Unit,
    onBack: () -> Unit,
    onOpenLessonGame: (LessonModel) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val style = subjectStyle(item.subjectId)

    var playableFile by remember(item.id) { mutableStateOf<File?>(null) }
    var loading by remember(item.id) { mutableStateOf(true) }
    var loadError by remember(item.id) { mutableStateOf(false) }

    var videoViewRef by remember { mutableStateOf<VideoView?>(null) }
    var mediaPlayerRef by remember { mutableStateOf<MediaPlayer?>(null) }
    var isPlaying by remember { mutableStateOf(false) }
    var isMuted by remember { mutableStateOf(!initialSoundEnabled) }
    var isEnded by remember { mutableStateOf(false) }
    var currentMs by remember { mutableIntStateOf(0) }
    var durationMs by remember { mutableIntStateOf((item.durationSec * 1000).coerceAtLeast(1000)) }
    var isSeeking by remember { mutableStateOf(false) }
    var seekSliderVal by remember { mutableFloatStateOf(0f) }

    // Progressive lazy asset extraction on IO thread ONLY when user opens this film
    LaunchedEffect(item.id) {
        loading = true
        loadError = false
        val f = withContext(Dispatchers.IO) {
            CinemaCatalog.resolvePlayableFile(context, item)
        }
        playableFile = f
        loading = false
        if (f == null) loadError = true
    }

    // Smooth playback position polling
    LaunchedEffect(isPlaying, isSeeking) {
        while (isPlaying && !isSeeking) {
            videoViewRef?.let { vv ->
                runCatching {
                    currentMs = vv.currentPosition
                    if (vv.duration > 0) durationMs = vv.duration
                }
            }
            delay(250)
        }
    }

    // Sync mute with MediaPlayer
    LaunchedEffect(isMuted, mediaPlayerRef) {
        runCatching {
            val vol = if (isMuted) 0f else 1f
            mediaPlayerRef?.setVolume(vol, vol)
        }
    }

    // Lifecycle pause & clean release
    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE) {
                runCatching {
                    videoViewRef?.pause()
                    isPlaying = false
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            runCatching {
                videoViewRef?.stopPlayback()
            }
            videoViewRef = null
            mediaPlayerRef = null
        }
    }

    fun seekBy(deltaMs: Int) {
        val vv = videoViewRef ?: return
        val target = (vv.currentPosition + deltaMs).coerceIn(0, durationMs)
        vv.seekTo(target)
        currentMs = target
        isEnded = false
    }

    fun togglePlayPause() {
        val vv = videoViewRef ?: return
        if (isEnded) {
            vv.seekTo(0)
            vv.start()
            isEnded = false
            isPlaying = true
        } else if (vv.isPlaying) {
            vv.pause()
            isPlaying = false
        } else {
            vv.start()
            isPlaying = true
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(if (isFullscreen) Color.Black else WarmCream)
            .navigationBarsPadding()
            .testTag("cinema_mp4_player")
    ) {
        if (!isFullscreen) {
            PlayerTopBar(title = item.titleFa, badge = "MP4 آفلاین", badgeColor = SuccessGreen, onBack = onBack)
        }

        // Video Surface
        Box(
            modifier = if (isFullscreen) {
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(Color.Black)
            } else {
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color.Black)
            },
            contentAlignment = Alignment.Center
        ) {
            when {
                loading -> {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        CircularProgressIndicator(color = GoldenYellow)
                        Text("در حال آماده‌سازی فیلم آفلاین...", color = PureWhite, style = MaterialTheme.typography.bodySmall)
                    }
                }
                loadError || playableFile == null -> {
                    Text(
                        text = "بارگذاری فایل ویدئو ناموفق بود.",
                        color = PureWhite,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
                else -> {
                    val file = playableFile!!
                    AndroidView(
                        factory = { ctx ->
                            VideoView(ctx).apply {
                                setVideoURI(Uri.fromFile(file))
                                setOnPreparedListener { mp ->
                                    mediaPlayerRef = mp
                                    durationMs = mp.duration.coerceAtLeast(1000)
                                    val vol = if (isMuted) 0f else 1f
                                    mp.setVolume(vol, vol)
                                    start()
                                    isPlaying = true
                                }
                                setOnCompletionListener {
                                    isPlaying = false
                                    isEnded = true
                                    currentMs = durationMs
                                }
                                videoViewRef = this
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }

            if (isFullscreen) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "خروج از تمام‌صفحه", tint = PureWhite)
                }
            }
        }

        // Player Controls Bar
        Surface(
            color = if (isFullscreen) Color(0xCC0F2847) else PureWhite,
            shape = if (isFullscreen) RoundedCornerShape(0.dp) else RoundedCornerShape(22.dp),
            border = if (isFullscreen) null else BorderStroke(1.dp, BorderSoft),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = if (isFullscreen) 0.dp else 16.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                val fg = if (isFullscreen) PureWhite else DeepBlue
                val progress = if (durationMs > 0) (currentMs.toFloat() / durationMs.toFloat()).coerceIn(0f, 1f) else 0f
                Slider(
                    value = if (isSeeking) seekSliderVal else progress,
                    onValueChange = {
                        isSeeking = true
                        seekSliderVal = it
                    },
                    onValueChangeFinished = {
                        val target = (seekSliderVal * durationMs).toInt().coerceIn(0, durationMs)
                        videoViewRef?.seekTo(target)
                        currentMs = target
                        isEnded = false
                        isSeeking = false
                    },
                    colors = SliderDefaults.colors(
                        thumbColor = AdventureOrange,
                        activeTrackColor = Turquoise,
                        inactiveTrackColor = if (isFullscreen) PureWhite.copy(alpha = 0.25f) else BorderSoft
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(formatMs(currentMs), style = MaterialTheme.typography.labelSmall, color = fg)
                    Text(formatMs(durationMs), style = MaterialTheme.typography.labelSmall, color = fg.copy(alpha = 0.75f))
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { isMuted = !isMuted }, modifier = Modifier.testTag("cinema_mute_btn")) {
                        Icon(
                            imageVector = if (isMuted) Icons.Rounded.VolumeOff else Icons.Rounded.VolumeUp,
                            contentDescription = if (isMuted) "وصل صدا" else "قطع صدا",
                            tint = fg
                        )
                    }
                    IconButton(onClick = { seekBy(-10_000) }, modifier = Modifier.testTag("cinema_rew_btn")) {
                        Icon(Icons.Rounded.Replay10, contentDescription = "۱۰ ثانیه عقب", tint = fg, modifier = Modifier.size(28.dp))
                    }
                    Surface(
                        shape = CircleShape,
                        color = AdventureOrange,
                        modifier = Modifier.size(56.dp)
                    ) {
                        IconButton(onClick = ::togglePlayPause, modifier = Modifier.testTag("cinema_play_pause_btn")) {
                            Icon(
                                imageVector = when {
                                    isEnded -> Icons.Rounded.Replay
                                    isPlaying -> Icons.Rounded.Pause
                                    else -> Icons.Rounded.PlayArrow
                                },
                                contentDescription = if (isPlaying) "توقف" else "پخش",
                                tint = PureWhite,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                    IconButton(onClick = { seekBy(10_000) }, modifier = Modifier.testTag("cinema_fwd_btn")) {
                        Icon(Icons.Rounded.Forward10, contentDescription = "۱۰ ثانیه جلو", tint = fg, modifier = Modifier.size(28.dp))
                    }
                    IconButton(onClick = onToggleFullscreen, modifier = Modifier.testTag("cinema_fullscreen_btn")) {
                        Icon(
                            imageVector = if (isFullscreen) Icons.Rounded.FullscreenExit else Icons.Rounded.Fullscreen,
                            contentDescription = if (isFullscreen) "خروج از تمام‌صفحه" else "تمام‌صفحه",
                            tint = fg
                        )
                    }
                }
            }
        }

        if (!isFullscreen) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderSoft)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(item.chapterTitleFa, style = MaterialTheme.typography.labelMedium, color = style.color, fontWeight = FontWeight.Bold)
                        Text(item.titleFa, style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                        Text(item.subtitleFa, style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                        val kbText = item.fileSizeKb?.let { "${it.toPersianDigits()} کیلوبایت" } ?: "بهینه‌شده"
                        Text(
                            text = "فرمت: MP4 (H.264 + AAC) • حجم فایل: $kbText • کاملاً آفلاین",
                            style = MaterialTheme.typography.labelSmall,
                            color = SuccessGreen
                        )
                    }
                }
                item.linkedLesson?.let { lesson ->
                    Button(
                        onClick = { onOpenLessonGame(lesson) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Turquoise)
                    ) {
                        Icon(Icons.Rounded.SportsEsports, contentDescription = null, tint = PureWhite)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("بازی اختصاصی این درس", color = PureWhite, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun StoryboardAnimatedPlayerContent(
    item: CinemaVideoItem,
    isFullscreen: Boolean,
    onToggleFullscreen: () -> Unit,
    onBack: () -> Unit,
    onOpenLessonGame: (LessonModel) -> Unit,
    modifier: Modifier = Modifier
) {
    val scenes = item.scenes
    val style = subjectStyle(item.subjectId)
    var sceneIdx by remember(item.id) { mutableIntStateOf(0) }
    var isPlaying by remember(item.id) { mutableStateOf(true) }
    var sceneElapsedMs by remember(item.id, sceneIdx) { mutableIntStateOf(0) }

    val curScene = scenes.getOrNull(sceneIdx) ?: return
    val curDurMs = (curScene.durationSec * 1000).coerceAtLeast(3000)

    LaunchedEffect(isPlaying, sceneIdx) {
        while (isPlaying) {
            delay(100)
            sceneElapsedMs += 100
            if (sceneElapsedMs >= curDurMs) {
                if (sceneIdx < scenes.lastIndex) {
                    sceneIdx++
                    sceneElapsedMs = 0
                } else {
                    isPlaying = false
                    sceneElapsedMs = curDurMs
                }
            }
        }
    }

    val infinite = rememberInfiniteTransition(label = "ken_burns")
    val zoom by infinite.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(7000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "zoom"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(if (isFullscreen) DeepBlue else WarmCream)
            .navigationBarsPadding()
            .testTag("cinema_storyboard_player")
    ) {
        if (!isFullscreen) {
            PlayerTopBar(
                title = item.titleFa,
                badge = "نمایش انیمیشنی آفلاین",
                badgeColor = AdventureOrange,
                onBack = onBack
            )
        }

        // Animated Stage Viewport
        Box(
            modifier = if (isFullscreen) {
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .background(DeepBlue)
            } else {
                Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp)
                    .aspectRatio(16f / 11f)
                    .clip(RoundedCornerShape(22.dp))
                    .background(DeepBlue)
            }
        ) {
            AnimatedContent(
                targetState = curScene,
                transitionSpec = { fadeIn(tween(450)) togetherWith fadeOut(tween(350)) },
                label = "scene_fade"
            ) { scene ->
                Box(modifier = Modifier.fillMaxSize()) {
                    AsyncAssetImage(
                        resId = scene.imageRes,
                        contentDescription = scene.titleFa,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .graphicsLayer {
                                scaleX = if (isPlaying) zoom else 1.02f
                                scaleY = if (isPlaying) zoom else 1.02f
                            }
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    listOf(
                                        Color.Black.copy(alpha = 0.2f),
                                        Color(0xD90F2847)
                                    )
                                )
                            )
                    )
                    Surface(
                        shape = RoundedCornerShape(50),
                        color = style.color,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                    ) {
                        Text(
                            text = scene.badgeFa,
                            style = MaterialTheme.typography.labelSmall,
                            color = PureWhite,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            AsyncAssetImage(
                                resId = R.drawable.img_yoozi_icon,
                                contentDescription = "یوزی",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(CircleShape)
                            )
                            Text(
                                text = scene.titleFa,
                                style = MaterialTheme.typography.titleMedium,
                                color = GoldenYellow,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = scene.bodyFa,
                            style = MaterialTheme.typography.bodyMedium,
                            color = PureWhite,
                            maxLines = if (isFullscreen) 6 else 4
                        )
                        if (!scene.formula.isNullOrBlank()) {
                            MathExpressionCard(
                                expression = scene.formula,
                                backgroundColor = PureWhite.copy(alpha = 0.94f),
                                borderColor = GoldenYellow,
                                fontSize = MaterialTheme.typography.titleMedium.fontSize
                            )
                        }
                    }
                }
            }

            if (isFullscreen) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp)
                        .background(Color.Black.copy(alpha = 0.5f), CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "خروج از تمام‌صفحه", tint = PureWhite)
                }
            }
        }

        // Scene Progress & Controls
        Surface(
            color = if (isFullscreen) Color(0xCC0F2847) else PureWhite,
            shape = if (isFullscreen) RoundedCornerShape(0.dp) else RoundedCornerShape(22.dp),
            border = if (isFullscreen) null else BorderStroke(1.dp, BorderSoft),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = if (isFullscreen) 0.dp else 16.dp)
        ) {
            val fg = if (isFullscreen) PureWhite else DeepBlue
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                LinearProgressIndicator(
                    progress = { (sceneElapsedMs.toFloat() / curDurMs.toFloat()).coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(50)),
                    color = Turquoise,
                    trackColor = if (isFullscreen) PureWhite.copy(alpha = 0.25f) else BorderSoft
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "پرده ${(sceneIdx + 1).toPersianDigits()} از ${scenes.size.toPersianDigits()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = fg
                    )
                    Text(
                        text = "${formatMs(sceneElapsedMs)} / ${formatMs(curDurMs)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = fg.copy(alpha = 0.75f)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = {
                            if (sceneIdx > 0) {
                                sceneIdx--
                                sceneElapsedMs = 0
                            }
                        },
                        enabled = sceneIdx > 0
                    ) {
                        Icon(Icons.Rounded.SkipNext, contentDescription = "پرده قبلی", tint = if (sceneIdx > 0) fg else fg.copy(alpha = 0.35f), modifier = Modifier.size(28.dp))
                    }
                    Surface(
                        shape = CircleShape,
                        color = AdventureOrange,
                        modifier = Modifier.size(56.dp)
                    ) {
                        IconButton(onClick = {
                            if (!isPlaying && sceneIdx == scenes.lastIndex && sceneElapsedMs >= curDurMs) {
                                sceneIdx = 0
                                sceneElapsedMs = 0
                                isPlaying = true
                            } else {
                                isPlaying = !isPlaying
                            }
                        }) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = if (isPlaying) "توقف" else "پخش",
                                tint = PureWhite,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                    IconButton(
                        onClick = {
                            if (sceneIdx < scenes.lastIndex) {
                                sceneIdx++
                                sceneElapsedMs = 0
                            }
                        },
                        enabled = sceneIdx < scenes.lastIndex
                    ) {
                        Icon(Icons.Rounded.SkipPrevious, contentDescription = "پرده بعدی", tint = if (sceneIdx < scenes.lastIndex) fg else fg.copy(alpha = 0.35f), modifier = Modifier.size(28.dp))
                    }
                    IconButton(onClick = onToggleFullscreen) {
                        Icon(
                            imageVector = if (isFullscreen) Icons.Rounded.FullscreenExit else Icons.Rounded.Fullscreen,
                            contentDescription = if (isFullscreen) "خروج از تمام‌صفحه" else "تمام‌صفحه",
                            tint = fg
                        )
                    }
                }
            }
        }

        if (!isFullscreen) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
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
                            text = "فایل MP4 اختصاصی این درس هنوز اضافه نشده است؛ این نمایش انیمیشنی با تصاویر و نکات واقعی کتاب به‌صورت کاملاً آفلاین پخش می‌شود.",
                            style = MaterialTheme.typography.bodySmall,
                            color = DeepBlue
                        )
                    }
                }

                item.linkedLesson?.let { lesson ->
                    Button(
                        onClick = { onOpenLessonGame(lesson) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Turquoise)
                    ) {
                        Icon(Icons.Rounded.SportsEsports, contentDescription = null, tint = PureWhite)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("بازی اختصاصی این درس", color = PureWhite, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun PlayerTopBar(
    title: String,
    badge: String,
    badgeColor: Color,
    onBack: () -> Unit
) {
    Surface(
        color = PureWhite,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(onClick = onBack, modifier = Modifier.testTag("cinema_player_back")) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = "بازگشت", tint = DeepBlue)
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = badge,
                    style = MaterialTheme.typography.labelSmall,
                    color = badgeColor,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = DeepBlue,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }
        }
    }
}

private fun formatMs(ms: Int): String {
    val totalSec = (ms / 1000).coerceAtLeast(0)
    val m = totalSec / 60
    val s = totalSec % 60
    return "${m.toPersianDigits()}:${s.toString().padStart(2, '0').toPersianDigits()}"
}
