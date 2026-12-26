package com.example.data.remote

import android.net.Uri
import android.util.Log
import androidx.core.text.HtmlCompat
import com.example.BuildConfig
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import java.util.concurrent.TimeUnit

private const val TAG = "WordPressRepository"
const val PANJOMESTAN_BASE_URL = "https://panjomestan.ir/"

data class WordPressPost(
    val id: Long,
    val title: String,
    val excerpt: String,
    val content: String,
    val publishedDateFa: String,
    val safeArticleUrl: String?
)

sealed interface WordPressPostsUiState {
    data object Idle : WordPressPostsUiState
    data object Loading : WordPressPostsUiState
    data class Success(val posts: List<WordPressPost>) : WordPressPostsUiState
    data object Empty : WordPressPostsUiState
    data class Error(val messageFa: String) : WordPressPostsUiState
}

object WordPressNetworkClient {
    private val moshi: Moshi by lazy {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    private val okHttpClient: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .writeTimeout(15, TimeUnit.SECONDS)
            .apply {
                if (BuildConfig.DEBUG) {
                    addInterceptor(
                        HttpLoggingInterceptor().apply {
                            level = HttpLoggingInterceptor.Level.BASIC
                        }
                    )
                }
            }
            .build()
    }

    val apiService: WordPressApiService by lazy {
        Retrofit.Builder()
            .baseUrl(PANJOMESTAN_BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(WordPressApiService::class.java)
    }
}

class WordPressRepository(
    private val apiService: WordPressApiService = WordPressNetworkClient.apiService
) {
    suspend fun fetchLatestPosts(limit: Int = 10): WordPressPostsUiState = withContext(Dispatchers.IO) {
        try {
            val safeLimit = limit.coerceIn(1, 20)
            val dtos = apiService.fetchEducationalPosts(perPage = safeLimit, page = 1)
            val posts = dtos
                .filter { it.status.isBlank() || it.status.equals("publish", ignoreCase = true) }
                .take(safeLimit)
                .map { dto ->
                    val cleanTitle = cleanWordPressHtml(dto.title.rendered).ifBlank { "مطلب آموزشی" }
                    val cleanExcerpt = cleanWordPressHtml(dto.excerpt.rendered)
                    val cleanContent = cleanWordPressHtml(dto.content.rendered)
                        .ifBlank { cleanExcerpt }
                    WordPressPost(
                        id = dto.id,
                        title = cleanTitle,
                        excerpt = cleanExcerpt.ifBlank {
                            cleanContent.take(160).let { if (cleanContent.length > 160) "$it..." else it }
                        },
                        content = cleanContent,
                        publishedDateFa = formatIsoDateToPersian(dto.date),
                        safeArticleUrl = validatePanjomestanHttpsUrl(dto.link)
                    )
                }

            if (posts.isEmpty()) {
                WordPressPostsUiState.Empty
            } else {
                WordPressPostsUiState.Success(posts)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: UnknownHostException) {
            Log.w(TAG, "Unable to reach panjomestan.ir", e)
            WordPressPostsUiState.Error("اتصال به اینترنت برقرار نیست. مطالب محلی همچنان در دسترس هستند.")
        } catch (e: SocketTimeoutException) {
            Log.w(TAG, "WordPress request timed out", e)
            WordPressPostsUiState.Error("دریافت مطالب طول کشید. لطفاً دوباره تلاش کنید.")
        } catch (e: IOException) {
            Log.w(TAG, "Network error loading WordPress posts", e)
            WordPressPostsUiState.Error("خطا در ارتباط با وب‌سایت پنجمستان. اتصال اینترنت را بررسی کنید.")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to load WordPress posts", e)
            WordPressPostsUiState.Error("در حال حاضر امکان دریافت مطالب تازه وجود ندارد.")
        }
    }

    companion object {
        private val SCRIPT_OR_STYLE_REGEX = Regex(
            pattern = "<(script|style)[^>]*>.*?</\\1>",
            options = setOf(RegexOption.IGNORE_CASE, RegexOption.DOT_MATCHES_ALL)
        )
        private val ALLOWED_HOSTS = setOf("panjomestan.ir", "www.panjomestan.ir")

        /** Converts untrusted WordPress HTML into safe readable plain text for Compose Text. */
        fun cleanWordPressHtml(rawHtml: String): String {
            if (rawHtml.isBlank()) return ""
            val stripped = SCRIPT_OR_STYLE_REGEX.replace(rawHtml, "")
            val parsed = HtmlCompat.fromHtml(stripped, HtmlCompat.FROM_HTML_MODE_COMPACT).toString()
            return parsed
                .replace('\u00A0', ' ')
                .replace(Regex("[ \\t]+"), " ")
                .replace(Regex(" *\\n *"), "\n")
                .replace(Regex("\\n{3,}"), "\n\n")
                .trim()
        }

        /** Allows only HTTPS links targeting the official panjomestan.ir domain. */
        fun validatePanjomestanHttpsUrl(rawUrl: String): String? {
            if (rawUrl.isBlank()) return null
            val uri = runCatching { Uri.parse(rawUrl.trim()) }.getOrNull() ?: return null
            val scheme = uri.scheme?.lowercase() ?: return null
            val host = uri.host?.lowercase() ?: return null
            return if (scheme == "https" && host in ALLOWED_HOSTS) rawUrl.trim() else null
        }

        /** Formats an ISO-8601 WordPress date (e.g., 2026-12-20T09:15:00) into Persian Jalali date digits. */
        fun formatIsoDateToPersian(isoDate: String): String {
            val match = Regex("^(\\d{4})-(\\d{2})-(\\d{2})").find(isoDate.trim())
                ?: return "تاریخ نامشخص"
            val gy = match.groupValues[1].toIntOrNull() ?: return "تاریخ نامشخص"
            val gm = match.groupValues[2].toIntOrNull() ?: return "تاریخ نامشخص"
            val gd = match.groupValues[3].toIntOrNull() ?: return "تاریخ نامشخص"
            val (jy, jm, jd) = gregorianToJalali(gy, gm, gd)
            val jalaliMonths = arrayOf(
                "", "فروردین", "اردیبهشت", "خرداد", "تیر", "مرداد", "شهریور",
                "مهر", "آبان", "آذر", "دی", "بهمن", "اسفند"
            )
            val monthName = jalaliMonths.getOrNull(jm).orEmpty()
            return toFaDigits("$jd $monthName $jy")
        }

        private fun gregorianToJalali(gy: Int, gm: Int, gd: Int): Triple<Int, Int, Int> {
            val gdm = intArrayOf(0, 31, 59, 90, 120, 151, 181, 212, 243, 273, 304, 334)
            val gy2 = if (gm > 2) gy + 1 else gy
            var days = 355666 + (365 * gy) + ((gy2 + 3) / 4) - ((gy2 + 99) / 100) + ((gy2 + 399) / 400) + gd + gdm[gm - 1]
            var jy = -1595 + (33 * (days / 12053))
            days %= 12053
            jy += 4 * (days / 1461)
            days %= 1461
            if (days > 365) {
                jy += (days - 1) / 365
                days = (days - 1) % 365
            }
            val jm: Int
            val jd: Int
            if (days < 186) {
                jm = 1 + (days / 31)
                jd = 1 + (days % 31)
            } else {
                jm = 7 + ((days - 186) / 30)
                jd = 1 + ((days - 186) % 30)
            }
            return Triple(jy, jm, jd)
        }

        private fun toFaDigits(input: String): String {
            val fa = charArrayOf('۰', '۱', '۲', '۳', '۴', '۵', '۶', '۷', '۸', '۹')
            return buildString {
                input.forEach { ch ->
                    append(if (ch in '0'..'9') fa[ch - '0'] else ch)
                }
            }
        }
    }
}
