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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.History
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.remote.WordPressPost
import com.example.data.remote.WordPressPostsUiState
import com.example.data.seed.SeedContent
import com.example.domain.model.LibraryCategory
import com.example.domain.model.LibraryResource
import com.example.ui.components.EmptyStateView
import com.example.ui.components.MathExpressionCard
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.components.TextbookImageCard
import com.example.ui.components.WordPressArticleReaderScreen
import com.example.ui.components.WordPressPostCard
import com.example.ui.components.WordPressPostsHeader
import com.example.ui.components.WordPressPostsStateCard
import com.example.ui.components.subjectStyle
import com.example.ui.components.toPersianDigits
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreenSoft
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun LibraryScreen(
    uiState: PanjomestanUiState,
    onBack: () -> Unit,
    onToggleBookmark: (String) -> Unit,
    onRecordView: (String) -> Unit,
    onLoadWordPressPosts: () -> Unit = {},
    onRefreshWordPressPosts: () -> Unit = {},
    onOpenWorksheets: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf(LibraryCategory.ALL) }
    var onlyBookmarks by remember { mutableStateOf(false) }
    var selectedResource by remember { mutableStateOf<LibraryResource?>(null) }
    var selectedWordPressPost by remember { mutableStateOf<WordPressPost?>(null) }
    var downloadedIds by remember { mutableStateOf(setOf<String>()) }

    LaunchedEffect(Unit) {
        onLoadWordPressPosts()
    }

    BackHandler {
        when {
            selectedWordPressPost != null -> selectedWordPressPost = null
            selectedResource != null -> selectedResource = null
            else -> onBack()
        }
    }

    val filtered = SeedContent.libraryResources.filter { res ->
        val matchesCategory = selectedCategory == LibraryCategory.ALL || res.category == selectedCategory
        val matchesBookmark = !onlyBookmarks || uiState.bookmarkedResourceIds.contains(res.id)
        val matchesSearch = searchQuery.isBlank() ||
            res.titleFa.contains(searchQuery, ignoreCase = true) ||
            res.descriptionFa.contains(searchQuery, ignoreCase = true)
        matchesCategory && matchesBookmark && matchesSearch
    }

    val recents = uiState.recentResourceIds.mapNotNull { id ->
        SeedContent.libraryResources.find { it.id == id }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        if (selectedWordPressPost != null) {
            WordPressArticleReaderScreen(
                post = selectedWordPressPost!!,
                onBack = { selectedWordPressPost = null }
            )
        } else if (selectedResource != null) {
            val res = selectedResource!!
            val isBookmarked = uiState.bookmarkedResourceIds.contains(res.id)
            val isDownloaded = downloadedIds.contains(res.id)
            val style = subjectStyle(res.subjectId)

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp)
                    .align(Alignment.TopCenter)
            ) {
                PanjomestanTopBar(
                    title = res.category.titleFa,
                    onBackClick = { selectedResource = null },
                    trailing = {
                        IconButton(onClick = { onToggleBookmark(res.id) }) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = "نشان‌گذاری",
                                tint = if (isBookmarked) AdventureOrange else DeepBlue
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
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        colors = CardDefaults.cardColors(containerColor = style.bgColor),
                        border = BorderStroke(1.dp, style.color.copy(alpha = 0.25f))
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = SeedContent.subjectById(res.subjectId).titleFa,
                                style = MaterialTheme.typography.labelLarge,
                                color = style.color,
                                fontWeight = FontWeight.Bold
                            )
                            Text(res.titleFa.toPersianDigits(), style = MaterialTheme.typography.headlineMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                            Text(res.durationOrSizeFa.toPersianDigits(), style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                        }
                    }
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, BorderSoft)
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("معرفی و پیش‌نمایش محتوا", style = MaterialTheme.typography.titleMedium, color = DeepBlue, fontWeight = FontWeight.Bold)
                            Text(res.descriptionFa.toPersianDigits(), style = MaterialTheme.typography.bodyLarge, color = DeepBlue)
                            Text(res.contentPreviewFa.toPersianDigits(), style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                            if (res.highlightsFa.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text("نکات کلیدی و تمرین‌ها:", style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                                res.highlightsFa.forEach { bullet ->
                                    Text("• ${bullet.toPersianDigits()}", style = MaterialTheme.typography.bodyMedium, color = DeepBlue)
                                }
                            }
                            if (!res.sampleFormula.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                MathExpressionCard(
                                    expression = res.sampleFormula,
                                    captionFa = "نمونه عبارت ریاضی استاندارد"
                                )
                            }
                            if (res.formulaImageRes != null) {
                                Spacer(modifier = Modifier.height(4.dp))
                                TextbookImageCard(
                                    resId = res.formulaImageRes,
                                    captionFa = res.formulaImageCaptionFa
                                )
                            }
                            if (res.extraImages.isNotEmpty()) {
                                res.extraImages.forEach { (imgRes, caption) ->
                                    TextbookImageCard(
                                        resId = imgRes,
                                        captionFa = caption
                                    )
                                }
                            }
                            if (!res.answerKeyFa.isNullOrBlank()) {
                                var showAnswer by remember(res.id) { mutableStateOf(false) }
                                Surface(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { showAnswer = !showAnswer },
                                    color = GoldenSoft,
                                    border = BorderStroke(1.dp, GoldenDeep.copy(alpha = 0.35f))
                                ) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            text = if (showAnswer) "بستن پاسخنامه راهنما" else "نمایش پاسخنامه و کلید راهنما",
                                            style = MaterialTheme.typography.labelLarge,
                                            color = DeepBlue,
                                            fontWeight = FontWeight.Bold
                                        )
                                        if (showAnswer) {
                                            Text(res.answerKeyFa.toPersianDigits(), style = MaterialTheme.typography.bodyMedium, color = DeepBlue)
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (res.isDownloadable) {
                        Button(
                            onClick = { downloadedIds = downloadedIds + res.id },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("library_download_button"),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = if (isDownloaded) Turquoise else DeepBlue)
                        ) {
                            Icon(Icons.Rounded.Download, contentDescription = null, tint = PureWhite)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isDownloaded) "در حافظه آزمایشی ذخیره شد!" else "ذخیره نسخه آزمایشی برای مطالعه آفلاین",
                                color = PureWhite,
                                style = MaterialTheme.typography.labelLarge
                            )
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 640.dp)
                    .align(Alignment.TopCenter)
            ) {
                PanjomestanTopBar(
                    title = "کتابخانه آموزشی",
                    onBackClick = onBack,
                    trailing = {
                        IconButton(
                            onClick = { onlyBookmarks = !onlyBookmarks },
                            modifier = Modifier.testTag("library_filter_bookmarks")
                        ) {
                            Icon(
                                imageVector = if (onlyBookmarks) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = "فیلتر نشان‌شده‌ها",
                                tint = if (onlyBookmarks) AdventureOrange else DeepBlue
                            )
                        }
                    }
                )
                LazyColumn(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("جستجو در درسنامه‌ها، کاربرگ‌ها و آزمون‌ها...") },
                            leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = TextSecondary) },
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("library_search_input"),
                            shape = RoundedCornerShape(18.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Turquoise,
                                unfocusedBorderColor = BorderSoft,
                                focusedContainerColor = PureWhite,
                                unfocusedContainerColor = PureWhite
                            )
                        )
                    }

                    item {
                        Card(
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(containerColor = DeepBlue),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(20.dp))
                                .clickable(onClick = onOpenWorksheets)
                                .testTag("library_open_worksheets_card")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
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
                                        imageVector = Icons.Rounded.Description,
                                        contentDescription = "کاربرگ‌های آموزشی پنجمستان",
                                        tint = PureWhite,
                                        modifier = Modifier.size(26.dp)
                                    )
                                }
                                Column(
                                    modifier = Modifier.weight(1f),
                                    verticalArrangement = Arrangement.spacedBy(2.dp)
                                ) {
                                    Text(
                                        text = "کاربرگ‌های آموزشی پنجمستان",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = PureWhite
                                    )
                                    Text(
                                        text = "۹۸ کاربرگ ۲ صفحه‌ای A4 • دانلود PDF و ZIP کتاب‌ها",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = PureWhite.copy(alpha = 0.88f)
                                    )
                                }
                                Surface(
                                    color = GoldenSoft,
                                    shape = RoundedCornerShape(10.dp)
                                ) {
                                    Text(
                                        text = "باز کردن",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = DeepBlue,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                    }

                    item {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(LibraryCategory.entries) { cat ->
                                val selected = cat == selectedCategory
                                Surface(
                                    modifier = Modifier
                                        .height(48.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { selectedCategory = cat },
                                    color = if (selected) DeepBlue else PureWhite,
                                    border = BorderStroke(1.dp, if (selected) DeepBlue else BorderSoft)
                                ) {
                                    Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(horizontal = 14.dp)) {
                                        Text(
                                            text = cat.titleFa,
                                            color = if (selected) PureWhite else DeepBlue,
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (recents.isNotEmpty() && searchQuery.isBlank() && selectedCategory == LibraryCategory.ALL) {
                        item {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(Icons.Rounded.History, contentDescription = null, tint = DeepBlue, modifier = Modifier.size(18.dp))
                                Text("بازدیدهای اخیر", style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                items(recents) { item ->
                                    Surface(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable { selectedResource = item },
                                        color = TurquoiseSoft
                                    ) {
                                        Text(
                                            text = item.titleFa.toPersianDigits(),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = DeepBlue,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }

                    if (searchQuery.isBlank() && selectedCategory == LibraryCategory.ALL && !onlyBookmarks) {
                        val wpState = uiState.wordPressState
                        item {
                            WordPressPostsHeader(
                                isLoading = wpState is WordPressPostsUiState.Loading,
                                onRefresh = onRefreshWordPressPosts,
                                modifier = Modifier
                                    .padding(top = 4.dp)
                                    .testTag("library_wordpress_section")
                            )
                        }
                        when (wpState) {
                            is WordPressPostsUiState.Success -> {
                                items(
                                    items = wpState.posts,
                                    key = { "wp_${it.id}" }
                                ) { post ->
                                    WordPressPostCard(
                                        post = post,
                                        onClick = { selectedWordPressPost = post }
                                    )
                                }
                            }
                            else -> {
                                item {
                                    WordPressPostsStateCard(
                                        state = wpState,
                                        onRetry = onRefreshWordPressPosts
                                    )
                                }
                            }
                        }
                        item {
                            Text(
                                text = "کتابخانه محلی و آفلاین",
                                style = MaterialTheme.typography.titleMedium,
                                color = DeepBlue,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(top = 6.dp)
                            )
                        }
                    }

                    if (filtered.isEmpty()) {
                        item {
                            EmptyStateView(
                                title = "موردی پیدا نشد!",
                                subtitle = "کلمه دیگری را جستجو کن یا فیلتر دسته‌بندی را تغییر بده."
                            )
                        }
                    } else {
                        items(filtered) { res ->
                            val isBookmarked = uiState.bookmarkedResourceIds.contains(res.id)
                            val style = subjectStyle(res.subjectId)
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        onRecordView(res.id)
                                        selectedResource = res
                                    }
                                    .testTag("library_item_${res.id}"),
                                shape = RoundedCornerShape(20.dp),
                                colors = CardDefaults.cardColors(containerColor = PureWhite),
                                border = BorderStroke(1.dp, BorderSoft)
                            ) {
                                Row(
                                    modifier = Modifier.padding(14.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(50.dp)
                                            .clip(RoundedCornerShape(16.dp))
                                            .background(style.bgColor),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(style.icon, contentDescription = null, tint = style.color)
                                    }
                                    Column(modifier = Modifier.weight(1f)) {
                                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Surface(shape = RoundedCornerShape(8.dp), color = GoldenSoft) {
                                                Text(
                                                    res.category.titleFa,
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = GoldenDeep,
                                                    fontWeight = FontWeight.Bold,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                )
                                            }
                                            if (res.isDownloadable) {
                                                Surface(shape = RoundedCornerShape(8.dp), color = SuccessGreenSoft) {
                                                    Text(
                                                        "قابل ذخیره",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = DeepBlue,
                                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                                    )
                                                }
                                            }
                                        }
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(res.titleFa.toPersianDigits(), style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                                        Text(res.durationOrSizeFa.toPersianDigits(), style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                    }
                                    IconButton(onClick = { onToggleBookmark(res.id) }) {
                                        Icon(
                                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                            contentDescription = "نشان‌گذاری",
                                            tint = if (isBookmarked) AdventureOrange else TextSecondary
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
