package com.example.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.MusicOff
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise

/**
 * Compact animated music mute/unmute floating icon (48.dp touch target)
 * matching the style of [AnimatedContactFab].
 */
@Composable
fun AnimatedMusicFab(
    isPlaying: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "music_fab_anim")
    val pulseScale by infinite.animateFloat(
        initialValue = 1.0f,
        targetValue = if (isPlaying) 1.24f else 1.0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "music_pulse_scale"
    )
    val pulseAlpha by infinite.animateFloat(
        initialValue = if (isPlaying) 0.42f else 0f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "music_pulse_alpha"
    )
    val noteSwing by infinite.animateFloat(
        initialValue = if (isPlaying) -8f else 0f,
        targetValue = if (isPlaying) 8f else 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "music_note_swing"
    )

    val bgColor by animateColorAsState(
        targetValue = if (isPlaying) Turquoise else PureWhite,
        label = "music_bg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isPlaying) GoldenYellow else BorderSoft,
        label = "music_border"
    )
    val iconTint by animateColorAsState(
        targetValue = if (isPlaying) PureWhite else TextSecondary,
        label = "music_tint"
    )
    val desc = if (isPlaying) "خاموش کردن موسیقی متن" else "پخش موسیقی متن"

    Box(
        modifier = modifier.size(56.dp),
        contentAlignment = Alignment.Center
    ) {
        if (isPlaying) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .scale(pulseScale)
                    .alpha(pulseAlpha)
                    .clip(CircleShape)
                    .background(GoldenYellow)
            )
        }

        Surface(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .clickable(onClick = onToggle)
                .semantics { contentDescription = desc }
                .testTag("floating_music_toggle_button"),
            shape = CircleShape,
            color = bgColor,
            shadowElevation = if (isPlaying) 6.dp else 3.dp,
            border = BorderStroke(2.dp, borderColor)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = if (isPlaying) Icons.Rounded.MusicNote else Icons.Rounded.MusicOff,
                    contentDescription = desc,
                    tint = iconTint,
                    modifier = Modifier
                        .size(24.dp)
                        .rotate(noteSwing)
                )
            }
        }
    }
}
