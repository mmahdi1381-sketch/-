package com.example.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.SportsEsports
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.seed.SeedContent
import com.example.domain.model.MapLocation
import com.example.domain.model.SubjectId
import com.example.ui.components.AsyncAssetImage
import com.example.ui.components.StatBadgePill
import com.example.ui.components.subjectStyle
import com.example.ui.components.toPersianDigits
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.GoldenDeep
import com.example.ui.theme.GoldenSoft
import com.example.ui.theme.GoldenYellow
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.PanjomestanUiState

@Composable
fun AdventureMapScreen(
    uiState: PanjomestanUiState,
    onOpenSubject: (SubjectId) -> Unit,
    onOpenGames: () -> Unit,
    modifier: Modifier = Modifier
) {
    val stars = uiState.profile.totalStars
    var selectedLocation by remember { mutableStateOf(SeedContent.mapLocations.first()) }
    val isSelectedUnlocked = stars >= selectedLocation.requiredStarsToUnlock

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
    ) {
        // Header strip
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = "نقشه ماجراجویی پنجمستان",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepBlue,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "روی هر سرزمین بزن تا یوزی راهش را نشونت بده!",
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
            StatBadgePill(
                icon = Icons.Rounded.Star,
                label = stars.toString(),
                tint = GoldenDeep,
                backgroundColor = GoldenSoft
            )
        }

        // Interactive Illustrated Map
        BoxWithConstraints(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 12.dp)
                .clip(RoundedCornerShape(26.dp))
                .shadow(4.dp, RoundedCornerShape(26.dp))
        ) {
            val mapWidth = maxWidth
            val mapHeight = maxHeight

            AsyncAssetImage(
                resId = R.drawable.img_adventure_map,
                contentDescription = "نقشه دهکده پنجمستان",
                modifier = Modifier.fillMaxSize(),
                contentScale = ContentScale.FillBounds
            )

            // Landmarks
            SeedContent.mapLocations.forEach { loc ->
                val unlocked = stars >= loc.requiredStarsToUnlock
                val selected = selectedLocation.id == loc.id
                val pinColor = when {
                    !unlocked -> DeepBlue.copy(alpha = 0.72f)
                    loc.subjectId != null -> subjectStyle(loc.subjectId).color
                    else -> AdventureOrange
                }
                val icon = when {
                    !unlocked -> Icons.Rounded.Lock
                    loc.subjectId != null -> subjectStyle(loc.subjectId).icon
                    else -> Icons.Rounded.SportsEsports
                }

                Column(
                    modifier = Modifier
                        .offset(
                            x = mapWidth * loc.xFraction - 46.dp,
                            y = mapHeight * loc.yFraction - 26.dp
                        )
                        .clickable { selectedLocation = loc }
                        .testTag("map_node_${loc.id}"),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Surface(
                        modifier = Modifier.size(if (selected) 54.dp else 48.dp),
                        shape = CircleShape,
                        color = pinColor,
                        border = BorderStroke(if (selected) 3.dp else 2.dp, if (selected) GoldenYellow else PureWhite),
                        shadowElevation = if (selected) 8.dp else 3.dp
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(icon, contentDescription = loc.titleFa, tint = PureWhite, modifier = Modifier.size(24.dp))
                        }
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = PureWhite.copy(alpha = 0.94f),
                        shadowElevation = 2.dp
                    ) {
                        Text(
                            text = loc.titleFa,
                            style = MaterialTheme.typography.labelSmall,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                }
            }

            // Moving Yoozi Guide Marker
            val yooziX by animateDpAsState(
                targetValue = mapWidth * selectedLocation.xFraction + 10.dp,
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
                label = "yoozi_x"
            )
            val yooziY by animateDpAsState(
                targetValue = mapHeight * selectedLocation.yFraction - 52.dp,
                animationSpec = spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessLow),
                label = "yoozi_y"
            )
            Surface(
                modifier = Modifier
                    .offset(x = yooziX, y = yooziY)
                    .size(44.dp),
                shape = CircleShape,
                color = GoldenYellow,
                border = BorderStroke(2.dp, PureWhite),
                shadowElevation = 6.dp
            ) {
                AsyncAssetImage(
                    resId = R.drawable.img_yoozi_icon,
                    contentDescription = "یوزی روی نقشه",
                    modifier = Modifier
                        .fillMaxSize()
                        .clip(CircleShape)
                )
            }
        }

        // Selected Location Detail Card
        MapLocationCard(
            location = selectedLocation,
            unlocked = isSelectedUnlocked,
            currentStars = stars,
            onEnter = {
                if (selectedLocation.subjectId != null) {
                    onOpenSubject(selectedLocation.subjectId!!)
                } else {
                    onOpenGames()
                }
            },
            modifier = Modifier.padding(14.dp)
        )
    }
}

@Composable
private fun MapLocationCard(
    location: MapLocation,
    unlocked: Boolean,
    currentStars: Int,
    onEnter: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = PureWhite),
        border = BorderStroke(1.dp, BorderSoft),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            AsyncAssetImage(
                resId = R.drawable.img_yoozi_mascot,
                contentDescription = "یوزی راهنما",
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(WarmCream)
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = location.titleFa,
                    style = MaterialTheme.typography.titleMedium,
                    color = DeepBlue,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (unlocked) {
                        location.subtitleFa
                    } else {
                        "برای باز شدن ${(location.requiredStarsToUnlock - currentStars).coerceAtLeast(1).toPersianDigits()} ستاره دیگر لازم داری!"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = if (unlocked) TextSecondary else AdventureOrange
                )
            }
            if (unlocked) {
                Button(
                    onClick = onEnter,
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("map_enter_zone_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Turquoise)
                ) {
                    Text("ورود", color = PureWhite, style = MaterialTheme.typography.labelLarge)
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, tint = PureWhite, modifier = Modifier.size(18.dp))
                }
            } else {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = GoldenSoft
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(Icons.Rounded.Lock, contentDescription = "قفل است", tint = GoldenDeep, modifier = Modifier.size(18.dp))
                        Text(
                            text = location.requiredStarsToUnlock.toPersianDigits(),
                            style = MaterialTheme.typography.labelMedium,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}
