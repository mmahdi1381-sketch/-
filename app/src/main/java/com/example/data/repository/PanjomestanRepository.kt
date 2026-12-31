package com.example.data.repository

import com.example.data.local.AppNotificationEntity
import com.example.data.local.BookmarkEntity
import com.example.data.local.LessonProgressEntity
import com.example.data.local.PanjomestanDao
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.ProgressAwardResult
import com.example.data.local.RecentResourceEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.local.UserPreferences
import com.example.data.seed.SeedContent
import com.example.domain.model.LessonModel
import com.example.domain.model.SavedAccount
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
    val savedAccounts: Flow<List<SavedAccount>> = prefs.savedAccountsFlow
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
        prefs.awaitInitialLoad()
        prefs.syncDailyStreakState()
        if (dao.countNotifications() == 0) {
            SeedContent.initialNotifications.forEach { dao.insertNotification(it) }
        }
        if (dao.countAssignments() == 0) {
            SeedContent.initialAssignments.forEach { dao.insertAssignment(it) }
        }
    }

    suspend fun syncDailyStreakState() {
        prefs.syncDailyStreakState()
    }

    suspend fun setOnboardingCompleted() = prefs.setOnboardingCompleted(true)

    private suspend fun currentLessonIdsSnapshot(): Set<String> =
        dao.getCompletedLessonsSnapshot().map { it.lessonId }.toSet()

    private suspend fun restoreCompletedLessons(lessonIds: Set<String>) {
        dao.clearCompletedLessons()
        if (lessonIds.isNotEmpty()) {
            val entities = lessonIds.map { id ->
                val subjectKey = SeedContent.allLessons
                    .firstOrNull { it.id == id }?.subjectId?.key ?: "math"
                LessonProgressEntity(lessonId = id, subjectKey = subjectKey)
            }
            dao.insertCompletedLessons(entities)
        }
    }

    suspend fun completeAuth(
        username: String,
        password: String,
        name: String,
        grade: String,
        role: UserRole,
        avatarIndex: Int,
        isNewRegistration: Boolean
    ): SavedAccount {
        val prevLessons = currentLessonIdsSnapshot()
        val account = prefs.registerOrSwitchAccount(
            username = username,
            password = password,
            name = name,
            grade = grade,
            role = role,
            avatarIndex = avatarIndex,
            isNewRegistration = isNewRegistration,
            previousCompletedLessons = prevLessons
        )
        restoreCompletedLessons(account.completedLessonIds)
        return account
    }

    suspend fun quickLoginSavedAccount(accountId: String): SavedAccount? {
        val prevLessons = currentLessonIdsSnapshot()
        val restored = prefs.quickLoginSavedAccount(accountId, prevLessons)
        if (restored != null) {
            restoreCompletedLessons(restored.completedLessonIds)
        }
        return restored
    }

    suspend fun verifyCredentials(username: String, password: String): Result<SavedAccount?> {
        val existing = prefs.findAccountByUsername(username) ?: return Result.success(null)
        if (existing.hasPassword && password.isNotBlank()) {
            val enteredHash = UserPreferences.hashPassword(password.trim())
            if (enteredHash != existing.passwordHash) {
                return Result.failure(IllegalArgumentException("رمز عبور اشتباه است!"))
            }
        }
        return Result.success(existing)
    }

    suspend fun deleteSavedAccount(accountId: String) {
        prefs.deleteSavedAccount(accountId)
    }

    suspend fun updateProfile(name: String, grade: String, avatarIndex: Int) {
        prefs.updateProfile(name, grade, avatarIndex)
        prefs.saveActiveSnapshot(currentLessonIdsSnapshot())
    }

    suspend fun switchRole(role: UserRole) {
        prefs.switchRole(role)
        prefs.saveActiveSnapshot(currentLessonIdsSnapshot())
    }

    suspend fun completeLesson(
        lesson: LessonModel,
        alreadyCompleted: Boolean,
        bonusXp: Int = 0,
        bonusStars: Int = 0
    ): ProgressAwardResult? {
        dao.markLessonCompleted(
            LessonProgressEntity(
                lessonId = lesson.id,
                subjectKey = lesson.subjectId.key
            )
        )
        var awardResult: ProgressAwardResult? = null
        if (!alreadyCompleted) {
            val totalXp = lesson.xpReward + bonusXp
            val totalStars = lesson.starReward + bonusStars
            awardResult = prefs.awardProgress(
                xp = totalXp,
                stars = totalStars,
                addedMinutes = lesson.estimatedMinutes
            )
            dao.insertNotification(
                AppNotificationEntity(
                    titleFa = if (bonusStars > 0) "آفرین! درس و تمرین عالی تمام شد" else "آفرین! درس تمام شد",
                    messageFa = "یوزی به تو افتخار می‌کند! «${lesson.titleFa}» را کامل کردی و $totalStars ستاره گرفتی.",
                    type = "lesson"
                )
            )
            if (awardResult.streakIncreased) {
                dao.insertNotification(
                    AppNotificationEntity(
                        titleFa = "شعله روزشمار روشن شد!",
                        messageFa = "امروز به ${awardResult.dailyGoalXp} امتیاز رسیدی و روزشمار متوالی تو به ${awardResult.newStreakDays} روز رسید!",
                        type = "streak"
                    )
                )
            }
        }
        prefs.saveActiveSnapshot(currentLessonIdsSnapshot())
        return awardResult
    }

    suspend fun recordQuizResult(
        modeTitleFa: String,
        subjectId: SubjectId,
        score: Int,
        total: Int,
        xpEarned: Int,
        starsEarned: Int
    ): ProgressAwardResult {
        dao.insertQuizAttempt(
            QuizAttemptEntity(
                modeTitleFa = modeTitleFa,
                subjectKey = subjectId.key,
                score = score,
                total = total,
                starsEarned = starsEarned
            )
        )
        val awardResult = prefs.awardProgress(xp = xpEarned, stars = starsEarned, addedMinutes = 5)
        prefs.saveActiveSnapshot(currentLessonIdsSnapshot())
        dao.insertNotification(
            AppNotificationEntity(
                titleFa = "نتیجه عالی در $modeTitleFa!",
                messageFa = "امتیاز $score از $total و پاداش $starsEarned ستاره به کیف افتخاراتت اضافه شد.",
                type = "achievement"
            )
        )
        if (awardResult.streakIncreased) {
            dao.insertNotification(
                AppNotificationEntity(
                    titleFa = "شعله روزشمار روشن شد!",
                    messageFa = "امروز به ${awardResult.dailyGoalXp} امتیاز رسیدی و روزشمار متوالی تو به ${awardResult.newStreakDays} روز رسید!",
                    type = "streak"
                )
            )
        }
        return awardResult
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

    suspend fun logout() {
        prefs.logout(currentLessonIdsSnapshot())
    }
}
