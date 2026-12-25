package com.example.data.repository

import com.example.data.local.AppNotificationEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.PanjomestanDao
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.RecentResourceEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.local.UserPreferences
import com.example.data.seed.SeedContent
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.domain.model.UserProfile
import com.example.domain.model.UserRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class PanjomestanRepository(
    private val dao: PanjomestanDao,
    private val prefs: UserPreferences
) {
    val userProfile: Flow<UserProfile> = prefs.userProfileFlow
    val completedLessonIds: Flow<Set<String>> = dao.observeCompletedLessons().map { list ->
        list.map { it.lessonId }.toSet()
    }
    val quizAttempts: Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts()
    val bookmarkedResourceIds: Flow<Set<String>> = dao.observeBookmarks().map { list ->
        list.map { it.resourceId }.toSet()
    }
    val recentResourceIds: Flow<List<String>> = dao.observeRecentResources().map { list ->
        list.map { it.resourceId }
    }
    val notifications: Flow<List<AppNotificationEntity>> = dao.observeNotifications()
    val assignments: Flow<List<TeacherAssignmentEntity>> = dao.observeAssignments()

    suspend fun ensureSeeded() {
        if (dao.countNotifications() == 0) {
            SeedContent.initialNotifications.forEach { dao.insertNotification(it) }
        }
        if (dao.countAssignments() == 0) {
            SeedContent.initialAssignments.forEach { dao.insertAssignment(it) }
        }
    }

    suspend fun setOnboardingCompleted() = prefs.setOnboardingCompleted(true)

    suspend fun completeAuth(name: String, grade: String, role: UserRole, avatarIndex: Int) {
        prefs.completeAuth(name, grade, role, avatarIndex)
    }

    suspend fun updateProfile(name: String, grade: String, avatarIndex: Int) {
        prefs.updateProfile(name, grade, avatarIndex)
    }

    suspend fun switchRole(role: UserRole) = prefs.switchRole(role)

    suspend fun completeLesson(lesson: LessonModel, alreadyCompleted: Boolean) {
        dao.markLessonCompleted(
            LessonProgressEntity(
                lessonId = lesson.id,
                subjectKey = lesson.subjectId.key
            )
        )
        if (!alreadyCompleted) {
            prefs.awardProgress(
                xp = lesson.xpReward,
                stars = lesson.starReward,
                addedMinutes = lesson.estimatedMinutes
            )
            dao.insertNotification(
                AppNotificationEntity(
                    titleFa = "آفرین! درس تمام شد",
                    messageFa = "یوزی به تو افتخار می‌کند! «${lesson.titleFa}» را کامل کردی و ${lesson.starReward} ستاره گرفتی.",
                    type = "lesson"
                )
            )
        }
    }

    suspend fun recordQuizResult(
        modeTitleFa: String,
        subjectId: SubjectId,
        score: Int,
        total: Int,
        xpEarned: Int,
        starsEarned: Int
    ) {
        dao.insertQuizAttempt(
            QuizAttemptEntity(
                modeTitleFa = modeTitleFa,
                subjectKey = subjectId.key,
                score = score,
                total = total,
                starsEarned = starsEarned
            )
        )
        prefs.awardProgress(xp = xpEarned, stars = starsEarned, addedMinutes = 5)
        dao.insertNotification(
            AppNotificationEntity(
                titleFa = "نتیجه عالی در $modeTitleFa!",
                messageFa = "امتیاز $score از $total و پاداش $starsEarned ستاره به کیف افتخاراتت اضافه شد.",
                type = "achievement"
            )
        )
    }

    suspend fun toggleBookmark(resourceId: String, currentlyBookmarked: Boolean) {
        if (currentlyBookmarked) {
            dao.removeBookmark(resourceId)
        } else {
            dao.addBookmark(BookmarkEntity(resourceId = resourceId))
        }
    }

    suspend fun recordResourceView(resourceId: String) {
        dao.recordRecentResource(RecentResourceEntity(resourceId = resourceId))
    }

    suspend fun markNotificationRead(id: Long) = dao.markNotificationRead(id)
    suspend fun markAllNotificationsRead() = dao.markAllNotificationsRead()

    suspend fun addTeacherAssignment(
        titleFa: String,
        subjectFa: String,
        classNameFa: String,
        dueDateFa: String,
        typeFa: String
    ) {
        dao.insertAssignment(
            TeacherAssignmentEntity(
                titleFa = titleFa,
                subjectFa = subjectFa,
                classNameFa = classNameFa,
                dueDateFa = dueDateFa,
                typeFa = typeFa
            )
        )
        dao.insertNotification(
            AppNotificationEntity(
                titleFa = "تکلیف جدید معلم",
                messageFa = "تکلیف «$titleFa» برای $classNameFa ثبت شد.",
                type = "assignment"
            )
        )
    }

    suspend fun deleteAssignment(id: Long) = dao.deleteAssignment(id)

    suspend fun updateSettings(
        notificationsEnabled: Boolean? = null,
        missionReminderEnabled: Boolean? = null,
        soundEnabled: Boolean? = null,
        largeTextEnabled: Boolean? = null,
        safePrivacyMode: Boolean? = null,
        parentPin: String? = null
    ) {
        prefs.updateSettings(
            notificationsEnabled = notificationsEnabled,
            missionReminderEnabled = missionReminderEnabled,
            soundEnabled = soundEnabled,
            largeTextEnabled = largeTextEnabled,
            safePrivacyMode = safePrivacyMode,
            parentPin = parentPin
        )
    }

    suspend fun logout() = prefs.logout()
}
