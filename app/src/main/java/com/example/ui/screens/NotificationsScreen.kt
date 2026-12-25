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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Assignment
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DoneAll
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.LocalLibrary
import androidx.compose.material.icons.rounded.TaskAlt
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.ui.components.EmptyStateView
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.PureWhite
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.TurquoiseSoft
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun NotificationsScreen(
    uiState: PanjomestanUiState,
    onBack: () -> Unit,
    onMarkRead: (Long) -> Unit,
    onMarkAllRead: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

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
                title = "اعلان‌ها و پیام‌های یوزی",
                onBackClick = onBack,
                trailing = {
                    if (uiState.unreadNotificationsCount > 0) {
                        IconButton(
                            onClick = onMarkAllRead,
                            modifier = Modifier.testTag("notifications_mark_all_read")
                        ) {
                            Icon(Icons.Rounded.DoneAll, contentDescription = "خواندن همه", tint = Turquoise)
                        }
                    }
                }
            )
            if (uiState.notifications.isEmpty()) {
                EmptyStateView(
                    title = "پیام تازه‌ای نیست!",
                    subtitle = "هر وقت مأموریت یا دستاورد جدیدی باز شود یوزی اینجا خبرت می‌کند."
                )
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(uiState.notifications, key = { it.id }) { notif ->
                        val icon = when (notif.type) {
                            "mission" -> Icons.Rounded.TaskAlt
                            "achievement" -> Icons.Rounded.EmojiEvents
                            "content" -> Icons.Rounded.LocalLibrary
                            "challenge" -> Icons.Rounded.AutoAwesome
                            "lesson" -> Icons.Rounded.CheckCircle
                            else -> Icons.Rounded.Assignment
                        }
                        val tint = when (notif.type) {
                            "achievement" -> GoldenDeep
                            "lesson" -> SuccessGreen
                            "challenge" -> AdventureOrange
                            else -> DeepBlue
                        }
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { onMarkRead(notif.id) },
                            color = if (notif.isRead) PureWhite else TurquoiseSoft.copy(alpha = 0.6f),
                            border = BorderStroke(1.dp, if (notif.isRead) BorderSoft else Turquoise.copy(alpha = 0.45f))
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
                                        .background(if (notif.isRead) GoldenSoft else PureWhite),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(icon, contentDescription = null, tint = tint)
                                }
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(notif.titleFa, style = MaterialTheme.typography.titleSmall, color = DeepBlue, fontWeight = FontWeight.Bold)
                                    Text(notif.messageFa, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                                }
                                if (!notif.isRead) {
                                    Box(
                                        modifier = Modifier
                                            .size(10.dp)
                                            .clip(CircleShape)
                                            .background(AdventureOrange)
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
