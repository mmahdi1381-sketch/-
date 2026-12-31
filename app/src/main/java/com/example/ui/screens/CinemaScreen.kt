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
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Movie
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Slideshow
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.cinema.CinemaCatalog
import com.example.cinema.CinemaVideoItem
import com.example.cinema.VideoSourceType
import com.example.data.seed.SeedContent
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.ui.components.AsyncAssetImage
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.components.subjectStyle
import com.example.ui.components.toPersianDigits
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream

@Composable
fun CinemaScreen(
    onBack: () -> Unit,
    onPlayItem: (CinemaVideoItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val introFilms = remember(context) { CinemaCatalog.bookIntroFilms(context) }
    var selectedSubject by remember { mutableStateOf<SubjectId?>(null) }

    val episodes = remember(context, selectedSubject) {
        CinemaCatalog.lessonEpisodes(context, selectedSubject)
    }

    val mp4IntroCount = remember(introFilms) {
        introFilms.count { it.sourceType == VideoSourceType.MP4_LOCAL }
    }
    val mp4EpisodeCount = remember(episodes) {
        episodes.count { it.sourceType == VideoSourceType.MP4_LOCAL }
    }

    val filteredIntros = remember(introFilms, selectedSubject) {
        if (selectedSubject == null) introFilms else introFilms.filter { it.subjectId == selectedSubject }
    }

    BackHandler(onBack = onBack)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
            .widthIn(max = 640.dp)
            .testTag("cinema_hub_screen")
    ) {
        PanjomestanTopBar(
            title = "سینمای آموزشی پنجمستان",
            onBackClick = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Banner
            item {
                Card(
                    shape = RoundedCornerShape(24.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(DeepBlue, Color(0xFF1F4E83), Turquoise)
                                )
                            )
                            .padding(18.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(70.dp)
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(PureWhite.copy(alpha = 0.16f)),
                                contentAlignment = Alignment.Center
                            ) {
                                AsyncAssetImage(
                                    resId = R.drawable.img_yoozi_icon,
                                    contentDescription = "یوزی مجری سینمای آموزشی",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(62.dp)
                                        .clip(RoundedCornerShape(17.dp))
                                )
                            }
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Movie,
                                        contentDescription = null,
                                        tint = GoldenYellow,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Text(
                                        text = "تماشاخانه آفلاین با یوزی",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = PureWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "${mp4IntroCount.toPersianDigits()} فیلم MP4 واقعی برای ۶ کتاب + ${SeedContent.allLessons.size.toPersianDigits()} نمایش انیمیشنی درس‌ها، بدون نیاز به اینترنت!",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = PureWhite.copy(alpha = 0.92f)
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = SuccessGreen.copy(alpha = 0.25f)
                                    ) {
                                        Text(
                                            text = "${(mp4IntroCount + mp4EpisodeCount).toPersianDigits()} فیلم MP4 آماده",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = GoldenYellow,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = PureWhite.copy(alpha = 0.16f)
                                    ) {
                                        Text(
                                            text = "بارگذاری تدریجی و کم‌حجم",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Book Filter Chips
            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedSubject == null,
                            onClick = { selectedSubject = null },
                            label = { Text("همه کتاب‌ها") },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = DeepBlue,
                                selectedLabelColor = PureWhite
                            ),
                            modifier = Modifier.testTag("cinema_filter_all")
                        )
                    }
                    items(SeedContent.subjects) { subject ->
                        FilterChip(
                            selected = selectedSubject == subject.id,
                            onClick = { selectedSubject = subject.id },
                            label = { Text(subject.titleFa) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = subjectStyle(subject.id).color,
                                selectedLabelColor = PureWhite
                            ),
                            modifier = Modifier.testTag("cinema_filter_${subject.id.key}")
                        )
                    }
                }
            }

            // Featured Real MP4 Textbook Films
            item {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Verified,
                        contentDescription = null,
                        tint = SuccessGreen,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = "فیلم‌های آماده MP4 (پخش آفلاین از APK)",
                        style = MaterialTheme.typography.titleMedium,
                        color = DeepBlue,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            item {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(vertical = 2.dp)
                ) {
                    items(filteredIntros, key = { it.id }) { film ->
                        val style = subjectStyle(film.subjectId)
                        Card(
                            modifier = Modifier
                                .width(248.dp)
                                .clip(RoundedCornerShape(20.dp))
                                .clickable { onPlayItem(film) }
                                .testTag("cinema_film_${film.subjectId.key}"),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = PureWhite),
                            border = BorderStroke(1.dp, BorderSoft),
                            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                        ) {
                            Column {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(16f / 9f)
                                        .background(DeepBlue)
                                ) {
                                    AsyncAssetImage(
                                        resId = film.thumbnailRes,
                                        contentDescription = film.titleFa,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier.fillMaxSize()
                                    )
                                    Box(
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .background(Color.Black.copy(alpha = 0.28f))
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = if (film.sourceType == VideoSourceType.MP4_LOCAL) SuccessGreen else AdventureOrange,
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(8.dp)
                                    ) {
                                        Text(
                                            text = if (film.sourceType == VideoSourceType.MP4_LOCAL) "MP4 آفلاین" else "نمایش انیمیشنی",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                        )
                                    }
                                    Box(
                                        modifier = Modifier
                                            .size(48.dp)
                                            .align(Alignment.Center)
                                            .clip(CircleShape)
                                            .background(PureWhite.copy(alpha = 0.92f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.PlayArrow,
                                            contentDescription = "پخش فیلم",
                                            tint = DeepBlue,
                                            modifier = Modifier.size(30.dp)
                                        )
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = Color.Black.copy(alpha = 0.65f),
                                        modifier = Modifier
                                            .align(Alignment.BottomStart)
                                            .padding(8.dp)
                                    ) {
                                        val sizeText = film.fileSizeKb?.let { " • ${it.toPersianDigits()} KB" }.orEmpty()
                                        Text(
                                            text = "${film.durationLabelFa.toPersianDigits()}$sizeText",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = PureWhite,
                                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(3.dp)
                                ) {
                                    Text(
                                        text = film.chapterTitleFa,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = style.color,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = film.titleFa,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = film.subtitleFa,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Honest Status Note about Per-Lesson MP4 vs Offline Storyboard
            item {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = TurquoiseSoft,
                    border = BorderStroke(1.dp, Turquoise.copy(alpha = 0.4f))
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = Turquoise,
                            modifier = Modifier.size(22.dp)
                        )
                        Text(
                            text = "برای هر ۶ کتاب فیلم MP4 واقعی داخل APK آماده است. برای جلوگیری از سنگین شدن حجم اپ، ۹۸ درس فعلاً با «نمایش انیمیشنی آفلاین یوزی» پخش می‌شوند و با افزودن فایل MP4 هر درس به‌صورت خودکار جایگزین خواهند شد.",
                            style = MaterialTheme.typography.bodySmall,
                            color = DeepBlue
                        )
                    }
                }
            }

            // All 98 Lessons Cinema Catalog
            item {
                Text(
                    text = "اپیزودهای درس‌ها (${episodes.size.toPersianDigits()} درس)",
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepBlue,
                    fontWeight = FontWeight.Bold
                )
            }

            items(episodes, key = { it.id }) { ep ->
                val style = subjectStyle(ep.subjectId)
                val isMp4 = ep.sourceType == VideoSourceType.MP4_LOCAL
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { onPlayItem(ep) }
                        .testTag("cinema_ep_${ep.id}"),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderSoft),
                    elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .width(92.dp)
                                .aspectRatio(16f / 10f)
                                .clip(RoundedCornerShape(12.dp))
                                .background(style.bgColor),
                            contentAlignment = Alignment.Center
                        ) {
                            AsyncAssetImage(
                                resId = ep.thumbnailRes,
                                contentDescription = ep.titleFa,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(Color.Black.copy(alpha = 0.25f))
                            )
                            Icon(
                                imageVector = Icons.Rounded.PlayCircle,
                                contentDescription = "پخش",
                                tint = PureWhite,
                                modifier = Modifier.size(30.dp)
                            )
                        }

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isMp4) SuccessGreenSoft else style.bgColor
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (isMp4) Icons.Rounded.Movie else Icons.Rounded.Slideshow,
                                            contentDescription = null,
                                            tint = if (isMp4) SuccessGreen else style.color,
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Text(
                                            text = if (isMp4) "MP4 آفلاین" else "نمایش انیمیشنی",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isMp4) SuccessGreen else style.color,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Icon(Icons.Rounded.Timer, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(12.dp))
                                    Text(
                                        text = ep.durationLabelFa.toPersianDigits(),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextSecondary
                                    )
                                }
                            }
                            Text(
                                text = ep.titleFa,
                                style = MaterialTheme.typography.titleSmall,
                                color = DeepBlue,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${ep.chapterTitleFa} • ${ep.subtitleFa}",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}
