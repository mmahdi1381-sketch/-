package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.Campaign
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.components.AsyncAssetImage
import com.example.ui.components.PanjomestanTopBar
import com.example.ui.theme.AdventureOrange
import com.example.ui.theme.AdventureOrangeSoft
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

private data class ContactLinkItem(
    val id: String,
    val titleFa: String,
    val subtitleFa: String,
    val url: String,
    val icon: ImageVector,
    val tint: Color,
    val bgColor: Color
)

@Composable
fun ContactUsScreen(
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    val uriHandler = LocalUriHandler.current
    val context = LocalContext.current
    var copiedId by remember { mutableStateOf<String?>(null) }
    var openErrorMessage by remember { mutableStateOf<String?>(null) }

    val links = remember {
        listOf(
            ContactLinkItem(
                id = "website",
                titleFa = "وب‌سایت رسمی پنجمستان",
                subtitleFa = "مطالب، درسنامه‌ها و اخبار دهکده آموزشی",
                url = "http://panjomestan.ir",
                icon = Icons.Rounded.Language,
                tint = DeepBlue,
                bgColor = Color(0xFFE3ECF7)
            ),
            ContactLinkItem(
                id = "shad",
                titleFa = "کانال پنجمستان در شاد",
                subtitleFa = "ویژه آموزگاران، والدین و دانش‌آموزان",
                url = "https://shad.ir/panjomestan/",
                icon = Icons.Rounded.School,
                tint = Turquoise,
                bgColor = TurquoiseSoft
            ),
            ContactLinkItem(
                id = "eitaa",
                titleFa = "کانال پنجمستان در ایتا",
                subtitleFa = "آخرین کاربرگ‌ها، آزمون‌ها و اطلاعیه‌ها",
                url = "https://eitaa.com/panjomestan",
                icon = Icons.Rounded.Campaign,
                tint = AdventureOrange,
                bgColor = AdventureOrangeSoft
            )
        )
    }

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
                title = "ارتباط با ما",
                onBackClick = onBack
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Hero Brand Card
                Card(
                    shape = RoundedCornerShape(26.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Brush.verticalGradient(listOf(DeepBlue, Turquoise)))
                            .padding(20.dp)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Surface(
                                modifier = Modifier.size(92.dp),
                                shape = CircleShape,
                                color = WarmCream,
                                border = BorderStroke(3.dp, GoldenYellow),
                                shadowElevation = 6.dp
                            ) {
                                AsyncAssetImage(
                                    resId = R.drawable.img_yoozi_mascot,
                                    contentDescription = "یوزی، راهنمای پنجمستان",
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                            }
                            Text(
                                text = "👨‍🏫👩‍🏫 پنجمستان؛ دهکده آموزشی کلاس پنجمی‌ها",
                                style = MaterialTheme.typography.titleLarge,
                                color = GoldenYellow,
                                textAlign = TextAlign.Center
                            )
                            Text(
                                text = "📚 خوش اومدی به پنجمستان!\nاینجا یه دهکده‌ی آموزشی شاد و پر از ماجراجویی برای کلاس پنجمی‌هاست 🌱✨",
                                style = MaterialTheme.typography.bodyLarge,
                                color = PureWhite,
                                textAlign = TextAlign.Center
                            )
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = PureWhite.copy(alpha = 0.18f)
                            ) {
                                Text(
                                    text = "💠 ویژه آموزگاران، والدین و دانش‌آموزان کلاس پنجمی",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = PureWhite,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                }

                Text(
                    text = "راه‌های ارتباطی و کانال‌های رسمی",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepBlue,
                    modifier = Modifier.padding(top = 4.dp)
                )

                // Link Cards
                links.forEach { item ->
                    val isCopied = copiedId == item.id
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                openErrorMessage = null
                                runCatching { uriHandler.openUri(item.url) }
                                    .onFailure {
                                        openErrorMessage = "مرورگر یا برنامه مناسب برای باز کردن این لینک پیدا نشد. می‌توانید لینک را کپی کنید."
                                    }
                            }
                            .testTag("contact_link_${item.id}"),
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = PureWhite),
                        border = BorderStroke(1.dp, BorderSoft),
                        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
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
                                    .size(52.dp)
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(item.bgColor),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = item.icon,
                                    contentDescription = item.titleFa,
                                    tint = item.tint,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.titleFa,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = DeepBlue,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = item.subtitleFa,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = TextSecondary
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
                                    Text(
                                        text = item.url,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = item.tint,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                IconButton(
                                    onClick = {
                                        val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                        clipboard.setPrimaryClip(ClipData.newPlainText(item.titleFa, item.url))
                                        copiedId = item.id
                                    },
                                    modifier = Modifier.testTag("contact_copy_${item.id}")
                                ) {
                                    Icon(
                                        imageVector = if (isCopied) Icons.Rounded.CheckCircle else Icons.Rounded.ContentCopy,
                                        contentDescription = "کپی لینک",
                                        tint = if (isCopied) SuccessGreen else TextSecondary
                                    )
                                }
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = "باز کردن لینک",
                                    tint = item.tint,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }

                if (copiedId != null) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = SuccessGreenSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "لینک با موفقیت کپی شد!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = DeepBlue,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(12.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                if (openErrorMessage != null) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = AdventureOrangeSoft,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = openErrorMessage!!,
                            style = MaterialTheme.typography.bodySmall,
                            color = DeepBlue,
                            modifier = Modifier.padding(12.dp),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
