package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.audio.LocalYooziVoice
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.ErrorCoral
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Turquoise
import kotlin.math.PI
import kotlin.math.sin

/**
 * Floating animated banner shown whenever Yoozi is preparing or speaking Persian audio,
 * displaying live captions, animated sound-wave bars, genuine error state, and a stop button.
 */
@Composable
fun YooziVoiceOverlayBar(
    modifier: Modifier = Modifier
) {
    val voice = LocalYooziVoice.current ?: return
    val isSpeaking by voice.isSpeaking.collectAsState()
    val isGenerating by voice.isGenerating.collectAsState()
    val subtitle by voice.currentSubtitle.collectAsState()
    val voiceError by voice.voiceError.collectAsState()

    val infinite = rememberInfiniteTransition(label = "yoozi_wave")
    val wavePhase by infinite.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave_phase"
    )

    AnimatedVisibility(
        visible = (isSpeaking || isGenerating || !voiceError.isNullOrBlank()) && !subtitle.isNullOrBlank(),
        enter = fadeIn(tween(180)) + slideInVertically { -it / 2 },
        exit = fadeOut(tween(180)) + slideOutVertically { -it / 2 },
        modifier = modifier
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 6.dp)
                .testTag("yoozi_voice_banner"),
            shape = RoundedCornerShape(18.dp),
            color = DeepBlue.copy(alpha = 0.96f),
            border = BorderStroke(
                1.5.dp,
                if (!voiceError.isNullOrBlank()) ErrorCoral else GoldenYellow.copy(alpha = 0.85f)
            ),
            shadowElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp, end = 4.dp, top = 8.dp, bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(GoldenYellow.copy(alpha = 0.25f)),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncAssetImage(
                        resId = R.drawable.img_yoozi_icon,
                        contentDescription = "یوزی در حال صحبت",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = when {
                                !voiceError.isNullOrBlank() -> "خطا در صدای یوزی"
                                isGenerating -> "یوزی داره نفس می‌گیره تا حرف بزنه..."
                                else -> "یوزی داره صحبت می‌کنه"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = if (!voiceError.isNullOrBlank()) ErrorCoral else GoldenYellow,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                        when {
                            isGenerating && voiceError.isNullOrBlank() -> {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(14.dp),
                                    strokeWidth = 2.dp,
                                    color = GoldenYellow
                                )
                            }
                            voiceError.isNullOrBlank() -> {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(2.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    repeat(4) { idx ->
                                        val h = (6f + 10f * ((sin(wavePhase + idx * 1.1f) + 1f) * 0.5f)).dp
                                        Box(
                                            modifier = Modifier
                                                .width(3.dp)
                                                .height(h)
                                                .clip(RoundedCornerShape(2.dp))
                                                .background(if (idx % 2 == 0) GoldenYellow else Turquoise)
                                        )
                                    }
                                }
                            }
                        }
                    }
                    val hasError = !voiceError.isNullOrBlank()
                    if (hasError) {
                        androidx.compose.foundation.text.selection.SelectionContainer {
                            Text(
                                text = voiceError.orEmpty(),
                                style = MaterialTheme.typography.bodySmall,
                                color = PureWhite,
                                modifier = Modifier
                                    .heightIn(max = 160.dp)
                                    .verticalScroll(rememberScrollState())
                            )
                        }
                    } else {
                        Text(
                            text = subtitle.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = PureWhite,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(
                    onClick = { voice.stop() },
                    modifier = Modifier.testTag("yoozi_voice_stop_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "توقف صدای یوزی",
                        tint = PureWhite
                    )
                }
            }
        }
    }
}

/**
 * Compact >=48.dp touch-target pill button to trigger or replay Yoozi's voice.
 */
@Composable
fun YooziSpeakPill(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    isAccent: Boolean = false,
    compact: Boolean = false,
    testTag: String = "yoozi_speak_pill"
) {
    val visualHeight = if (compact) 30.dp else 48.dp
    val horizontalPadding = if (compact) 8.dp else 12.dp
    val iconSize = if (compact) 14.dp else 18.dp
    val spacing = if (compact) 3.dp else 5.dp
    val textStyle = if (compact) MaterialTheme.typography.labelSmall else MaterialTheme.typography.labelMedium

    Box(
        modifier = modifier
            .minimumInteractiveComponentSize()
            .clickable(role = Role.Button, onClick = onClick)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier.height(visualHeight),
            shape = RoundedCornerShape(50),
            color = if (isAccent) AdventureOrange else GoldenYellow,
            border = BorderStroke(1.dp, PureWhite.copy(alpha = 0.7f)),
            shadowElevation = if (compact) 1.dp else 2.dp
        ) {
            Row(
                modifier = Modifier.padding(horizontal = horizontalPadding),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(spacing)
            ) {
                Icon(
                    imageVector = if (isAccent) Icons.Rounded.RecordVoiceOver else Icons.Rounded.VolumeUp,
                    contentDescription = label,
                    tint = if (isAccent) PureWhite else DeepBlue,
                    modifier = Modifier.size(iconSize)
                )
                Text(
                    text = label,
                    style = textStyle,
                    color = if (isAccent) PureWhite else DeepBlue,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}
