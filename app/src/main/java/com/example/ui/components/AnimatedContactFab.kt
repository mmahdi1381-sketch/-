package com.example.ui.components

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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.ContactSupport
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.Turquoise

/**
 * Lightweight animated floating contact icon (pulse halo + gentle bob & tilt)
 * linking directly to the «ارتباط با ما» screen.
 */
@Composable
fun AnimatedContactFab(
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val infinite = rememberInfiniteTransition(label = "contact_fab_anim")

    val pulseScale by infinite.animateFloat(
        initialValue = 1.0f,
        targetValue = 1.32f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_scale"
    )
    val pulseAlpha by infinite.animateFloat(
        initialValue = 0.50f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "pulse_alpha"
    )
    val bobY by infinite.animateFloat(
        initialValue = -3f,
        targetValue = 3f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1400, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bob_y"
    )
    val iconTilt by infinite.animateFloat(
        initialValue = -10f,
        targetValue = 10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1100, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "tilt"
    )

    Box(
        modifier = modifier
            .size(72.dp)
            .offset(y = bobY.dp),
        contentAlignment = Alignment.Center
    ) {
        // Expanding turquoise halo ring
        Box(
            modifier = Modifier
                .size(56.dp)
                .scale(pulseScale)
                .alpha(pulseAlpha)
                .clip(CircleShape)
                .background(Turquoise)
        )

        // Main circular button (58.dp > 48.dp touch target)
        Surface(
            modifier = Modifier
                .size(58.dp)
                .clip(CircleShape)
                .clickable(onClick = onClick)
                .semantics { contentDescription = "ارتباط با ما" }
                .testTag("floating_contact_button"),
            shape = CircleShape,
            shadowElevation = 8.dp,
            border = BorderStroke(2.5.dp, GoldenYellow)
        ) {
            Box(
                modifier = Modifier
                    .background(Brush.linearGradient(listOf(DeepBlue, Turquoise))),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Rounded.ContactSupport,
                    contentDescription = "ارتباط با ما",
                    tint = PureWhite,
                    modifier = Modifier
                        .size(28.dp)
                        .rotate(iconTilt)
                )
            }
        }

        // Small glowing orange accent dot
        Box(
            modifier = Modifier
                .align(Alignment.TopEnd)
                .offset(x = (-6).dp, y = 6.dp)
                .size(14.dp)
                .clip(CircleShape)
                .background(AdventureOrange)
        )
    }
}
