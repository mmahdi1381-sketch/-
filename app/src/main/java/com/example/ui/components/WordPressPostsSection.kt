package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Article
import androidx.compose.material.icons.rounded.CalendarToday
import androidx.compose.material.icons.rounded.CloudOff
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.remote.WordPressPost
import com.example.data.remote.WordPressPostsUiState
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream

/**
 * Header + state-aware card list for the "مطالب تازه پنجمستان" WordPress section in LibraryScreen.
 * Handles Loading, Empty, Network Error (with retry), and Success states cleanly.
 */
@Composable
fun WordPressPostsHeader(
    isLoading: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.weight(1f)
        ) {
            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(TurquoiseSoft),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.Article,
                    contentDescription = null,
                    tint = Turquoise,
                    modifier = Modifier.size(20.dp)
                )
            }
            Column {
                Text(
                    text = "مطالب تازه پنجمستان",
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepBlue,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "تازه‌ترین مقاله‌های وب‌سایت panjomestan.ir",
                    style = MaterialTheme.typography.labelSmall,
                    color = TextSecondary
                )
            }
        }
        IconButton(
            onClick = onRefresh,
            enabled = !isLoading,
            modifier = Modifier.testTag("wordpress_refresh_button")
        ) {
            Icon(
                imageVector = Icons.Rounded.Refresh,
                contentDescription = "به‌روزرسانی مطالب تازه پنجمستان",
                tint = DeepBlue
            )
        }
    }
}

@Composable
fun WordPressPostsStateCard(
    state: WordPressPostsUiState,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    when (state) {
        WordPressPostsUiState.Idle, WordPressPostsUiState.Loading -> {
            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .testTag("wordpress_loading_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                border = BorderStroke(1.dp, BorderSoft)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp),
                        strokeWidth = 2.5.dp,
                        color = Turquoise
                    )
                    Text(
                        text = "در حال دریافت مطالب تازه از پنجمستان...",
                        style = MaterialTheme.typography.bodyMedium,
                        color = DeepBlue
                    )
                }
            }
        }

        WordPressPostsUiState.Empty -> {
            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .testTag("wordpress_empty_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = PureWhite),
                border = BorderStroke(1.dp, BorderSoft)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Article,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(30.dp)
                    )
                    Text(
                        text = "هنوز مطلب تازه‌ای منتشر نشده است.",
                        style = MaterialTheme.typography.titleSmall,
                        color = DeepBlue,
                        fontWeight = FontWeight.Bold
                    )
                    Button(
                        onClick = onRetry,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("wordpress_empty_retry_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Turquoise)
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, tint = PureWhite)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("بررسی دوباره", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }

        is WordPressPostsUiState.Error -> {
            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .testTag("wordpress_error_card"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = GoldenSoft),
                border = BorderStroke(1.dp, AdventureOrange.copy(alpha = 0.45f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CloudOff,
                            contentDescription = null,
                            tint = AdventureOrange,
                            modifier = Modifier.size(26.dp)
                        )
                        Text(
                            text = state.messageFa,
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepBlue,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    Button(
                        onClick = onRetry,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("wordpress_retry_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = AdventureOrange)
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, tint = PureWhite)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("تلاش دوباره", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                    }
                }
            }
        }

        is WordPressPostsUiState.Success -> Unit
    }
}

@Composable
fun WordPressPostCard(
    post: WordPressPost,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("wordpress_post_${post.id}"),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, Turquoise.copy(alpha = 0.25f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(shape = RoundedCornerShape(8.dp), color = TurquoiseSoft) {
                    Text(
                        text = "مقاله سایت",
                        style = MaterialTheme.typography.labelSmall,
                        color = Turquoise,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CalendarToday,
                        contentDescription = null,
                        tint = GoldenDeep,
                        modifier = Modifier.size(13.dp)
                    )
                    Text(
                        text = post.publishedDateFa,
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary
                    )
                }
            }
            Text(
                text = post.title,
                style = MaterialTheme.typography.titleSmall,
                color = DeepBlue,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            if (post.excerpt.isNotBlank()) {
                Text(
                    text = post.excerpt,
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Text(
                text = "ادامه مطلب و خواندن کامل مقاله ←",
                style = MaterialTheme.typography.labelMedium,
                color = AdventureOrange,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(top = 2.dp)
            )
        }
    }
}

@Composable
fun WordPressArticleReaderScreen(
    post: WordPressPost,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 640.dp)
                .align(Alignment.TopCenter)
        ) {
            PanjomestanTopBar(
                title = "مطالب تازه پنجمستان",
                onBackClick = onBack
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
                    colors = CardDefaults.cardColors(containerColor = TurquoiseSoft),
                    border = BorderStroke(1.dp, Turquoise.copy(alpha = 0.35f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CalendarToday,
                                contentDescription = null,
                                tint = Turquoise,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "تاریخ انتشار: ${post.publishedDateFa}",
                                style = MaterialTheme.typography.labelMedium,
                                color = DeepBlue,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = post.title,
                            style = MaterialTheme.typography.headlineSmall,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = PureWhite),
                    border = BorderStroke(1.dp, BorderSoft)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = post.content.ifBlank { post.excerpt.ifBlank { "محتوای این مقاله در دسترس نیست." } },
                            style = MaterialTheme.typography.bodyLarge,
                            color = DeepBlue
                        )
                    }
                }

                if (post.safeArticleUrl != null) {
                    Button(
                        onClick = {
                            runCatching {
                                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(post.safeArticleUrl))
                                context.startActivity(intent)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("wordpress_open_website_button"),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = DeepBlue)
                    ) {
                        Icon(Icons.AutoMirrored.Rounded.OpenInNew, contentDescription = null, tint = PureWhite)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "مشاهده مقاله در وب‌سایت پنجمستان",
                            color = PureWhite,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
