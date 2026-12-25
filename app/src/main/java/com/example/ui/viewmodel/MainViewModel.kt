package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppNotificationEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.repository.PanjomestanRepository
import com.example.data.seed.SeedContent
import com.example.domain.model.AchievementBadge
import com.example.domain.model.LessonModel
import com.example.domain.model.MissionModel
import com.example.domain.model.SubjectId
import com.example.domain.model.UserProfile
import com.example.domain.model.UserRole
import com.example.domain.model.WeeklyChallengeModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CelebrationState(
    val titleFa: String,
    val messageFa: String,
    val starsEarned: Int,
    val xpEarned: Int
)

data class PanjomestanUiState(
    val profile: UserProfile = UserProfile(),
    val completedLessonIds: Set<String> = emptySet(),
    val quizAttempts: List<QuizAttemptEntity> = emptyList(),
    val bookmarkedResourceIds: Set<String> = emptySet(),
    val recentResourceIds: List<String> = emptyList(),
    val notifications: List<AppNotificationEntity> = emptyList(),
    val assignments: List<TeacherAssignmentEntity> = emptyList(),
    val isReady: Boolean = false,
    val celebration: CelebrationState? = null
) {
    val unreadNotificationsCount: Int get() = notifications.count { !it.isRead }
    val earnedBadges: List<AchievementBadge>
        get() = SeedContent.achievements.filter { badge ->
            profile.totalStars >= badge.requiredStars &&
                completedLessonIds.size >= badge.requiredLessons &&
                quizAttempts.size >= badge.requiredQuizzes
        }
    val dailyMission: MissionModel
        get() {
            val doneToday = (completedLessonIds.size + quizAttempts.size).coerceAtMost(3)
            return MissionModel(
                id = "daily_1",
                titleFa = "مأموریت امروز یوزی",
                descriptionFa = "امروز ۳ فعالیت آموزشی (درس یا آزمون) انجام بده و ۲۰ ستاره بگیر!",
                targetCount = 3,
                currentCount = doneToday,
                starReward = 20,
                xpReward = 50,
                isDaily = true
            )
        }
    val weeklyChallenge: WeeklyChallengeModel
        get() = WeeklyChallengeModel(
            titleFa = "چالش هفتگی پنجمستان",
            subtitleFa = "۵ درس و بازی را این هفته کامل کن تا نشان دانایی بگیری",
            progress = (completedLessonIds.size + quizAttempts.size).coerceAtMost(5),
            target = 5,
            rewardStars = 35
        )
}

class MainViewModel(private val repository: PanjomestanRepository) : ViewModel() {

    private val _celebration = MutableStateFlow<CelebrationState?>(null)
    private val _isReady = MutableStateFlow(false)

    val uiState: StateFlow<PanjomestanUiState> = combine(
        combine(
            repository.userProfile,
            repository.completedLessonIds,
            repository.quizAttempts
        ) { profile, lessons, quizzes -> Triple(profile, lessons, quizzes) },
        combine(
            repository.bookmarkedResourceIds,
            repository.recentResourceIds,
            repository.notifications,
            repository.assignments
        ) { bookmarks, recents, notifs, assigns -> listOf(bookmarks, recents, notifs, assigns) },
        _celebration,
        _isReady
    ) { firstTriple, secondList, celebration, ready ->
        @Suppress("UNCHECKED_CAST")
        PanjomestanUiState(
            profile = firstTriple.first,
            completedLessonIds = firstTriple.second,
            quizAttempts = firstTriple.third,
            bookmarkedResourceIds = secondList[0] as Set<String>,
            recentResourceIds = secondList[1] as List<String>,
            notifications = secondList[2] as List<AppNotificationEntity>,
            assignments = secondList[3] as List<TeacherAssignmentEntity>,
            isReady = ready,
            celebration = celebration
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = PanjomestanUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureSeeded()
            _isReady.value = true
        }
    }

    fun finishOnboarding() {
        viewModelScope.launch { repository.setOnboardingCompleted() }
    }

    fun completeAuth(name: String, grade: String, role: UserRole, avatarIndex: Int) {
        viewModelScope.launch { repository.completeAuth(name, grade, role, avatarIndex) }
    }

    fun updateProfile(name: String, grade: String, avatarIndex: Int) {
        viewModelScope.launch { repository.updateProfile(name, grade, avatarIndex) }
    }

    fun switchRole(role: UserRole) {
        viewModelScope.launch { repository.switchRole(role) }
    }

    fun completeLesson(lesson: LessonModel) {
        val alreadyDone = uiState.value.completedLessonIds.contains(lesson.id)
        viewModelScope.launch {
            repository.completeLesson(lesson, alreadyDone)
            _celebration.value = CelebrationState(
                titleFa = if (alreadyDone) "مرور عالی بود!" else "آفرین قهرمان!",
                messageFa = if (alreadyDone) {
                    "یوزی خوشحاله که دوباره «${lesson.titleFa}» را مرور کردی!"
                } else {
                    "درس «${lesson.titleFa}» با موفقیت تمام شد و پاداش به حساب تو اضافه شد."
                },
                starsEarned = if (alreadyDone) 0 else lesson.starReward,
                xpEarned = if (alreadyDone) 0 else lesson.xpReward
            )
        }
    }

    fun recordQuizResult(
        modeTitleFa: String,
        subjectId: SubjectId,
        score: Int,
        total: Int,
        xpEarned: Int,
        starsEarned: Int
    ) {
        viewModelScope.launch {
            repository.recordQuizResult(modeTitleFa, subjectId, score, total, xpEarned, starsEarned)
            _celebration.value = CelebrationState(
                titleFa = "ایول! $modeTitleFa تمام شد",
                messageFa = "یوزی دست می‌زنه! امتیاز تو: $score از $total",
                starsEarned = starsEarned,
                xpEarned = xpEarned
            )
        }
    }

    fun dismissCelebration() {
        _celebration.value = null
    }

    fun toggleBookmark(resourceId: String) {
        val current = uiState.value.bookmarkedResourceIds.contains(resourceId)
        viewModelScope.launch { repository.toggleBookmark(resourceId, current) }
    }

    fun recordResourceView(resourceId: String) {
        viewModelScope.launch { repository.recordResourceView(resourceId) }
    }

    fun markNotificationRead(id: Long) {
        viewModelScope.launch { repository.markNotificationRead(id) }
    }

    fun markAllNotificationsRead() {
        viewModelScope.launch { repository.markAllNotificationsRead() }
    }

    fun addTeacherAssignment(
        titleFa: String,
        subjectFa: String,
        classNameFa: String,
        dueDateFa: String,
        typeFa: String
    ) {
        viewModelScope.launch {
            repository.addTeacherAssignment(titleFa, subjectFa, classNameFa, dueDateFa, typeFa)
        }
    }

    fun deleteAssignment(id: Long) {
        viewModelScope.launch { repository.deleteAssignment(id) }
    }

    fun updateSettings(
        notificationsEnabled: Boolean? = null,
        missionReminderEnabled: Boolean? = null,
        soundEnabled: Boolean? = null,
        largeTextEnabled: Boolean? = null,
        safePrivacyMode: Boolean? = null,
        parentPin: String? = null
    ) {
        viewModelScope.launch {
            repository.updateSettings(
                notificationsEnabled = notificationsEnabled,
                missionReminderEnabled = missionReminderEnabled,
                soundEnabled = soundEnabled,
                largeTextEnabled = largeTextEnabled,
                safePrivacyMode = safePrivacyMode,
                parentPin = parentPin
            )
        }
    }

    fun logout() {
        viewModelScope.launch { repository.logout() }
    }

    class Factory(private val repository: PanjomestanRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository) as T
        }
    }
}
