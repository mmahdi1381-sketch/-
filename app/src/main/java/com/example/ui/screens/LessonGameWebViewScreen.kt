package com.example.ui.screens

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.webkit.JavascriptInterface
import android.webkit.RenderProcessGoneDetail
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.audio.LocalYooziVoice
import com.example.audio.YooziSfx
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.ui.theme.BorderSoft
import com.example.ui.theme.DeepBlue
import com.example.ui.theme.PureWhite
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.Turquoise
import com.example.ui.theme.WarmCream
import org.json.JSONObject
import java.util.concurrent.atomic.AtomicBoolean

private const val WEBVIEW_TAG = "LessonGameWebView"

data class LessonGameMeta(
    val lessonId: String,
    val subjectId: SubjectId,
    val titleFa: String,
    val gameTitleFa: String,
    val primaryType: String,
    val stageCount: Int,
    val xpReward: Int,
    val starReward: Int
) {
    val typeLabelFa: String
        get() = when (primaryType) {
            "memory" -> "بازی حافظه"
            "match" -> "تطبیق مفاهیم"
            "word" -> "کشف کلمه"
            "order" -> "جورچین ترتیب"
            "sort" -> "دسته‌بندی سریع"
            "blank" -> "جای خالی"
            "speed" -> "چالش سرعت"
            else -> "آزمون تعاملی"
        }

    val typeEmoji: String
        get() = when (primaryType) {
            "memory" -> "🃏"
            "match" -> "🔗"
            "word" -> "🧩"
            "order" -> "📶"
            "sort" -> "🗂️"
            "blank" -> "✍️"
            "speed" -> "⚡"
            else -> "🏆"
        }
}

object LessonGameCatalog {
    @Volatile
    private var cached: Map<String, LessonGameMeta>? = null

    fun loadAll(context: Context): Map<String, LessonGameMeta> {
        cached?.let { return it }
        val result = linkedMapOf<String, LessonGameMeta>()
        runCatching {
            val raw = context.assets.open("lesson_games/games_data.js")
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }
            val start = raw.indexOf('{')
            val end = raw.lastIndexOf('}')
            if (start >= 0 && end > start) {
                val root = JSONObject(raw.substring(start, end + 1))
                val keys = root.keys()
                while (keys.hasNext()) {
                    val key = keys.next()
                    val obj = root.optJSONObject(key) ?: continue
                    val subjectStr = obj.optString("subjectId", "MATH")
                    val subjectId = runCatching { SubjectId.valueOf(subjectStr) }
                        .getOrDefault(SubjectId.MATH)
                    val stagesLen = obj.optJSONArray("stages")?.length() ?: 1
                    result[key] = LessonGameMeta(
                        lessonId = key,
                        subjectId = subjectId,
                        titleFa = obj.optString("title", ""),
                        gameTitleFa = obj.optString("gameTitle", ""),
                        primaryType = obj.optString("primaryType", "quiz"),
                        stageCount = stagesLen,
                        xpReward = obj.optInt("xpReward", 35),
                        starReward = obj.optInt("starReward", 12)
                    )
                }
            }
        }
        if (result.isNotEmpty()) {
            cached = result
        }
        return result
    }

    fun metaFor(context: Context, lessonId: String): LessonGameMeta? {
        return loadAll(context)[lessonId]
    }
}

private class PanjomestanGameBridge(
    private val onComplete: (score: Int, total: Int, stars: Int, xp: Int, bestStreak: Int) -> Unit,
    private val onCloseRequest: () -> Unit,
    private val onSfxRequest: (String) -> Unit
) {
    private val mainHandler = Handler(Looper.getMainLooper())

    @JavascriptInterface
    fun onGameComplete(score: Int, total: Int, stars: Int, xp: Int, bestStreak: Int) {
        val safeTotal = total.coerceAtLeast(1)
        val safeScore = score.coerceIn(0, safeTotal)
        val safeStars = stars.coerceIn(1, 60)
        val safeXp = xp.coerceIn(10, 200)
        val safeStreak = bestStreak.coerceIn(0, safeTotal)
        mainHandler.post {
            onComplete(safeScore, safeTotal, safeStars, safeXp, safeStreak)
        }
    }

    @JavascriptInterface
    fun onClose() {
        mainHandler.post { onCloseRequest() }
    }

    @JavascriptInterface
    fun onPlaySfx(type: String) {
        mainHandler.post { onSfxRequest(type) }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun LessonGameWebViewScreen(
    lesson: LessonModel,
    soundEnabled: Boolean,
    onBack: () -> Unit,
    onGameCompleted: (modeTitle: String, subjectId: SubjectId, score: Int, total: Int, xp: Int, stars: Int, bestStreak: Int, bonusXp: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val voice = LocalYooziVoice.current
    val meta = remember(lesson.id) { LessonGameCatalog.metaFor(context, lesson.id) }
    val gameTitle = meta?.gameTitleFa?.takeIf { it.isNotBlank() } ?: "بازی ${lesson.titleFa}"

    var reloadKey by remember(lesson.id) { mutableIntStateOf(0) }
    var useSoftwareLayer by remember(lesson.id) { mutableStateOf(false) }
    var rendererFailed by remember(lesson.id) { mutableStateOf(false) }

    BackHandler(onBack = onBack)

    val webViewHolder = remember(lesson.id, reloadKey, useSoftwareLayer) {
        val destroyed = AtomicBoolean(false)
        val instance = if (rendererFailed) {
            null
        } else {
            runCatching {
                WebView(context).apply {
                    setBackgroundColor(android.graphics.Color.parseColor("#FFF7E8"))
                    isVerticalScrollBarEnabled = false
                    isHorizontalScrollBarEnabled = false
                    if (useSoftwareLayer) {
                        setLayerType(View.LAYER_TYPE_SOFTWARE, null)
                    }
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        setRendererPriorityPolicy(WebView.RENDERER_PRIORITY_IMPORTANT, false)
                    }
                    settings.apply {
                        javaScriptEnabled = true
                        domStorageEnabled = true
                        allowFileAccess = true
                        allowContentAccess = false
                        @Suppress("DEPRECATION")
                        allowFileAccessFromFileURLs = false
                        @Suppress("DEPRECATION")
                        allowUniversalAccessFromFileURLs = false
                        blockNetworkLoads = true
                        cacheMode = WebSettings.LOAD_NO_CACHE
                        mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW
                        mediaPlaybackRequiresUserGesture = false
                        textZoom = 100
                        useWideViewPort = true
                        loadWithOverviewMode = true
                    }
                    webViewClient = object : WebViewClient() {
                        override fun shouldOverrideUrlLoading(
                            view: WebView?,
                            request: WebResourceRequest?
                        ): Boolean {
                            val uri = request?.url ?: return true
                            // Strictly block any external / non-asset navigation (100% offline).
                            return !(uri.scheme == "file" && uri.path?.startsWith("/android_asset/lesson_games/") == true)
                        }

                        override fun onRenderProcessGone(
                            view: WebView?,
                            detail: RenderProcessGoneDetail?
                        ): Boolean {
                            val didCrash = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                                detail?.didCrash() == true
                            } else {
                                true
                            }
                            Log.w(
                                WEBVIEW_TAG,
                                "WebView renderer gone for lesson=${lesson.id} (didCrash=$didCrash, softwareLayer=$useSoftwareLayer)"
                            )
                            if (view != null) {
                                safeDestroyWebView(view, destroyed)
                            }
                            Handler(Looper.getMainLooper()).post {
                                if (!useSoftwareLayer) {
                                    // Retry once with software compositing to avoid emulator/GPU driver crashes.
                                    useSoftwareLayer = true
                                    reloadKey++
                                } else {
                                    rendererFailed = true
                                }
                            }
                            // Returning true prevents the OS from killing the entire host app process.
                            return true
                        }
                    }
                    addJavascriptInterface(
                        PanjomestanGameBridge(
                            onComplete = { score, total, stars, xp, bestStreak ->
                                val bonusXp = if (bestStreak >= 3) bestStreak * 3 else 0
                                onGameCompleted(
                                    gameTitle,
                                    lesson.subjectId,
                                    score,
                                    total,
                                    xp,
                                    stars,
                                    bestStreak,
                                    bonusXp
                                )
                            },
                            onCloseRequest = onBack,
                            onSfxRequest = { kind ->
                                if (soundEnabled) {
                                    when (kind) {
                                        "correct" -> voice?.playSfx(YooziSfx.CORRECT)
                                        "wrong" -> voice?.playSfx(YooziSfx.WRONG)
                                        "win" -> voice?.playSfx(YooziSfx.WELCOME)
                                        else -> Unit
                                    }
                                }
                            }
                        ),
                        "PanjomestanBridge"
                    )
                    val soundParam = if (soundEnabled) "1" else "0"
                    val assetUrl = "file:///android_asset/lesson_games/index.html?lessonId=${Uri.encode(lesson.id)}&sound=$soundParam"
                    loadUrl(assetUrl)
                }
            }.onFailure { err ->
                Log.e(WEBVIEW_TAG, "Failed to initialize WebView for lesson=${lesson.id}", err)
                rendererFailed = true
            }.getOrNull()
        }
        instance to destroyed
    }

    val webView = webViewHolder.first
    val destroyedFlag = webViewHolder.second

    DisposableEffect(lifecycleOwner, webView) {
        val observer = LifecycleEventObserver { _, event ->
            val wv = webView ?: return@LifecycleEventObserver
            if (destroyedFlag.get()) return@LifecycleEventObserver
            when (event) {
                Lifecycle.Event.ON_PAUSE -> runCatching { wv.onPause() }
                Lifecycle.Event.ON_RESUME -> runCatching { wv.onResume() }
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            if (webView != null) {
                safeDestroyWebView(webView, destroyedFlag)
            }
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(WarmCream)
            .navigationBarsPadding()
            .testTag("lesson_game_webview_root")
    ) {
        if (rendererFailed || webView == null) {
            GameLoadErrorFallback(
                gameTitle = gameTitle,
                onRetry = {
                    rendererFailed = false
                    useSoftwareLayer = true
                    reloadKey++
                },
                onBack = onBack
            )
        } else {
            androidx.compose.runtime.key(lesson.id, reloadKey, useSoftwareLayer) {
                AndroidView(
                    factory = { webView },
                    modifier = Modifier.fillMaxSize()
                )
            }
        }
    }
}

private fun safeDestroyWebView(webView: WebView, destroyedFlag: AtomicBoolean) {
    if (!destroyedFlag.compareAndSet(false, true)) return
    runCatching {
        webView.onPause()
        webView.stopLoading()
        webView.clearHistory()
        webView.removeJavascriptInterface("PanjomestanBridge")
        webView.webChromeClient = null
        webView.webViewClient = WebViewClient()
        (webView.parent as? ViewGroup)?.removeView(webView)
        webView.destroy()
    }.onFailure { err ->
        Log.w(WEBVIEW_TAG, "Non-fatal error while destroying WebView", err)
    }
}

@Composable
private fun GameLoadErrorFallback(
    gameTitle: String,
    onRetry: () -> Unit,
    onBack: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = PureWhite),
            border = BorderStroke(1.dp, BorderSoft),
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "موتور نمایش بازی موقتاً متوقف شد",
                    style = MaterialTheme.typography.titleLarge,
                    color = DeepBlue,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "برای اجرای دوباره «$gameTitle» دکمه تلاش مجدد را بزن یا به صفحه درس برگرد.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(4.dp))
                Button(
                    onClick = onRetry,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("lesson_game_retry_button"),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Turquoise)
                ) {
                    Text(
                        text = "تلاش دوباره",
                        style = MaterialTheme.typography.labelLarge,
                        color = PureWhite,
                        fontWeight = FontWeight.Bold
                    )
                }
                OutlinedButton(
                    onClick = onBack,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("lesson_game_error_back_button"),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, BorderSoft)
                ) {
                    Text(
                        text = "بازگشت به درس",
                        style = MaterialTheme.typography.labelLarge,
                        color = DeepBlue
                    )
                }
            }
        }
    }
}
