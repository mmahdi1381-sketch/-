package com.example.cinema

import android.content.Context
import androidx.annotation.DrawableRes
import com.example.R
import com.example.data.seed.SeedContent
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.ui.components.LessonCoverRegistry
import com.example.ui.components.subjectIllustrationRes
import java.io.File

enum class VideoSourceType {
    /** Real H.264/AAC MP4 file bundled locally inside assets/cinema/ or filesDir/cinema/. */
    MP4_LOCAL,
    /** Interactive offline animated motion-graphic storyboard built from real lesson content. */
    STORYBOARD_OFFLINE
}

data class CinemaStoryScene(
    val titleFa: String,
    val bodyFa: String,
    val badgeFa: String,
    @DrawableRes val imageRes: Int,
    val formula: String? = null,
    val durationSec: Int = 6
)

data class CinemaVideoItem(
    val id: String,
    val subjectId: SubjectId,
    val chapterTitleFa: String,
    val titleFa: String,
    val subtitleFa: String,
    val durationLabelFa: String,
    val durationSec: Int,
    @DrawableRes val thumbnailRes: Int,
    val assetPath: String?,
    val fileSizeKb: Int?,
    val sourceType: VideoSourceType,
    val isBookIntroFilm: Boolean,
    val linkedLesson: LessonModel? = null,
    val scenes: List<CinemaStoryScene> = emptyList()
)

object CinemaCatalog {

    private const val ASSETS_DIR = "cinema"

    private fun localMp4Exists(context: Context, fileName: String): Pair<String?, Int?> {
        // 1. Check user/downloaded local folder (allows adding future lesson MP4s without code changes)
        val internalFile = File(context.filesDir, "$ASSETS_DIR/$fileName")
        if (internalFile.exists() && internalFile.length() > 1024L) {
            return "file:${internalFile.absolutePath}" to (internalFile.length() / 1024L).toInt()
        }
        // 2. Check bundled APK assets
        val assetPath = "$ASSETS_DIR/$fileName"
        return runCatching {
            val afd = context.assets.openFd(assetPath)
            val kb = (afd.length / 1024L).toInt()
            afd.close()
            assetPath to kb
        }.getOrElse {
            // Fallback for compressed assets
            runCatching {
                context.assets.open(assetPath).use { stream ->
                    var total = 0L
                    val buf = ByteArray(8192)
                    while (true) {
                        val n = stream.read(buf)
                        if (n <= 0) break
                        total += n
                    }
                    assetPath to (total / 1024L).toInt()
                }
            }.getOrDefault(null to null)
        }
    }

    /** Copies an asset MP4 lazily to cacheDir ONLY when the user opens that video. */
    fun resolvePlayableFile(context: Context, item: CinemaVideoItem): File? {
        val rawPath = item.assetPath ?: return null
        if (rawPath.startsWith("file:")) {
            val f = File(rawPath.removePrefix("file:"))
            return f.takeIf { it.exists() && it.length() > 1024L }
        }
        val cacheDir = File(context.cacheDir, ASSETS_DIR).apply { mkdirs() }
        val fileName = rawPath.substringAfterLast('/')
        val outFile = File(cacheDir, fileName)
        if (outFile.exists() && outFile.length() > 1024L) {
            return outFile
        }
        return runCatching {
            context.assets.open(rawPath).use { input ->
                outFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
            outFile.takeIf { it.exists() && it.length() > 1024L }
        }.getOrNull()
    }

    /** 6 real, verified, optimized offline MP4 intro films (one per 5th-grade textbook). */
    fun bookIntroFilms(context: Context): List<CinemaVideoItem> {
        val specs = listOf(
            Triple(SubjectId.MATH, "book_math.mp4", "سفر به ریاضی‌کده با یوزی"),
            Triple(SubjectId.SCIENCE, "book_science.mp4", "ماجراجویی در جنگل علوم"),
            Triple(SubjectId.PERSIAN, "book_persian.mp4", "به کتابخانه فارسی خوش آمدی"),
            Triple(SubjectId.SOCIAL, "book_social.mp4", "سفر به سرزمین مطالعات"),
            Triple(SubjectId.HEDIEHA, "book_hedieha.mp4", "گردش در باغ هدیه‌ها با یوزی"),
            Triple(SubjectId.ART, "book_art.mp4", "به کارگاه خلاق هنر خوش آمدی")
        )
        return specs.map { (subjectId, fileName, filmTitle) ->
            val subject = SeedContent.subjectById(subjectId)
            val lessonCount = subject.chapters.sumOf { it.lessons.size }
            val (path, kb) = localMp4Exists(context, fileName)
            CinemaVideoItem(
                id = "film_${subjectId.key}",
                subjectId = subjectId,
                chapterTitleFa = "فیلم معرفی کتاب ${subject.titleFa}",
                titleFa = filmTitle,
                subtitleFa = "${subject.chapters.size} فصل • $lessonCount درس • انیمیشن موشن‌گرافیک با یوزی",
                durationLabelFa = "۰۰:۱۸",
                durationSec = 18,
                thumbnailRes = subjectIllustrationRes(subjectId),
                assetPath = path,
                fileSizeKb = kb,
                sourceType = if (path != null) VideoSourceType.MP4_LOCAL else VideoSourceType.STORYBOARD_OFFLINE,
                isBookIntroFilm = true
            )
        }
    }

    /** All 98 lesson cinema episodes — automatically upgrades to MP4 if `<lessonId>.mp4` is added. */
    fun lessonEpisodes(context: Context, subjectFilter: SubjectId? = null): List<CinemaVideoItem> {
        val lessons = if (subjectFilter == null) SeedContent.allLessons
        else SeedContent.subjectById(subjectFilter).chapters.flatMap { it.lessons }

        return lessons.map { lesson ->
            val (path, kb) = localMp4Exists(context, "${lesson.id}.mp4")
            val coverSpec = LessonCoverRegistry.specFor(lesson)
            val scenes = buildScenesForLesson(lesson, coverSpec.imageRes)
            val totalSec = scenes.sumOf { it.durationSec }
            CinemaVideoItem(
                id = "ep_${lesson.id}",
                subjectId = lesson.subjectId,
                chapterTitleFa = lesson.chapterTitleFa,
                titleFa = lesson.videoTitleFa.ifBlank { lesson.titleFa },
                subtitleFa = lesson.titleFa,
                durationLabelFa = if (path != null) lesson.videoDurationFa.replace(" دقیقه", "") else formatSecShort(totalSec),
                durationSec = totalSec,
                thumbnailRes = coverSpec.imageRes,
                assetPath = path,
                fileSizeKb = kb,
                sourceType = if (path != null) VideoSourceType.MP4_LOCAL else VideoSourceType.STORYBOARD_OFFLINE,
                isBookIntroFilm = false,
                linkedLesson = lesson,
                scenes = scenes
            )
        }
    }

    fun episodeForLesson(context: Context, lesson: LessonModel): CinemaVideoItem {
        val (path, kb) = localMp4Exists(context, "${lesson.id}.mp4")
        val coverSpec = LessonCoverRegistry.specFor(lesson)
        val scenes = buildScenesForLesson(lesson, coverSpec.imageRes)
        val totalSec = scenes.sumOf { it.durationSec }
        return CinemaVideoItem(
            id = "ep_${lesson.id}",
            subjectId = lesson.subjectId,
            chapterTitleFa = lesson.chapterTitleFa,
            titleFa = lesson.videoTitleFa.ifBlank { lesson.titleFa },
            subtitleFa = lesson.titleFa,
            durationLabelFa = if (path != null) lesson.videoDurationFa.replace(" دقیقه", "") else formatSecShort(totalSec),
            durationSec = totalSec,
            thumbnailRes = coverSpec.imageRes,
            assetPath = path,
            fileSizeKb = kb,
            sourceType = if (path != null) VideoSourceType.MP4_LOCAL else VideoSourceType.STORYBOARD_OFFLINE,
            isBookIntroFilm = false,
            linkedLesson = lesson,
            scenes = scenes
        )
    }

    private fun buildScenesForLesson(
        lesson: LessonModel,
        @DrawableRes coverRes: Int
    ): List<CinemaStoryScene> {
        val list = mutableListOf<CinemaStoryScene>()
        list.add(
            CinemaStoryScene(
                titleFa = lesson.titleFa,
                bodyFa = lesson.summaryFa,
                badgeFa = "پرده ۱ • معرفی درس با یوزی",
                imageRes = coverRes,
                formula = lesson.mathFormula,
                durationSec = 6
            )
        )
        val extraImg = lesson.extraImages.firstOrNull()?.first ?: lesson.formulaImageRes ?: coverRes
        lesson.explanationParagraphs.take(3).forEachIndexed { idx, para ->
            list.add(
                CinemaStoryScene(
                    titleFa = "نکته آموزشی ${idx + 1}",
                    bodyFa = para,
                    badgeFa = "پرده ${idx + 2} • آموزش مصور",
                    imageRes = if (idx == 0 && lesson.formulaImageRes != null) lesson.formulaImageRes else if (idx == 1) extraImg else R.drawable.img_yoozi_home_hero_1798282906220,
                    formula = if (idx == 0) lesson.mathFormula else null,
                    durationSec = 8
                )
            )
        }
        list.add(
            CinemaStoryScene(
                titleFa = "نکته طلایی یوزی",
                bodyFa = lesson.keyPointFa,
                badgeFa = "جمع‌بندی و مرور",
                imageRes = coverRes,
                formula = lesson.exerciseFormula,
                durationSec = 6
            )
        )
        return list
    }

    private fun formatSecShort(sec: Int): String {
        val m = sec / 60
        val s = sec % 60
        return "%02d:%02d".format(m, s)
    }
}
