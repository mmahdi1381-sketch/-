package com.example.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppNotificationEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.local.TeacherAssignmentEntity
import com.example.data.remote.WordPressPostsUiState
import com.example.data.remote.WordPressRepository
import com.example.data.repository.PanjomestanRepository
import com.example.data.seed.SeedContent
import com.example.domain.model.AchievementBadge
import com.example.domain.model.LessonModel
import com.example.domain.model.MissionModel
import com.example.domain.model.SavedAccount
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
    val xpEarned: Int,
    val streakIncreased: Boolean = false,
    val newStreakDays: Int = 0
)

data class PanjomestanUiState(
    val profile: UserProfile = UserProfile(),
    val savedAccounts: List<SavedAccount> = emptyList(),
    val completedLessonIds: Set<String> = emptySet(),
    val quizAttempts: List<QuizAttemptEntity> = emptyList(),
    val bookmarkedResourceIds: Set<String> = emptySet(),
    val recentResourceIds: List<String> = emptyList(),
    val notifications: List<AppNotificationEntity> = emptyList(),
    val assignments: List<TeacherAssignmentEntity> = emptyList(),
    val isReady: Boolean = false,
    val celebration: CelebrationState? = null,
    val wordPressState: WordPressPostsUiState = WordPressPostsUiState.Idle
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

class MainViewModel(
    private val repository: PanjomestanRepository,
    private val wordPressRepository: WordPressRepository = WordPressRepository()
) : ViewModel() {

    private val _celebration = MutableStateFlow<CelebrationState?>(null)
    private val _isReady = MutableStateFlow(false)
    private val _wordPressState = MutableStateFlow<WordPressPostsUiState>(WordPressPostsUiState.Idle)

    val uiState: StateFlow<PanjomestanUiState> = combine(
        combine(
            repository.userProfile,
            repository.savedAccounts,
            repository.completedLessonIds,
            repository.quizAttempts
        ) { profile, accounts, lessons, quizzes ->
            listOf(profile, accounts, lessons, quizzes)
        },
        combine(
            repository.bookmarkedResourceIds,
            repository.recentResourceIds,
            repository.notifications,
            repository.assignments
        ) { bookmarks, recents, notifs, assigns -> listOf(bookmarks, recents, notifs, assigns) },
        _celebration,
        _isReady,
        _wordPressState
    ) { firstList, secondList, celebration, ready, wpState ->
        @Suppress("UNCHECKED_CAST")
        PanjomestanUiState(
            profile = firstList[0] as UserProfile,
            savedAccounts = firstList[1] as List<SavedAccount>,
            completedLessonIds = firstList[2] as Set<String>,
            quizAttempts = firstList[3] as List<QuizAttemptEntity>,
            bookmarkedResourceIds = secondList[0] as Set<String>,
            recentResourceIds = secondList[1] as List<String>,
            notifications = secondList[2] as List<AppNotificationEntity>,
            assignments = secondList[3] as List<TeacherAssignmentEntity>,
            isReady = ready,
            celebration = celebration,
            wordPressState = wpState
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

    fun syncDailyStreak() {
        viewModelScope.launch { repository.syncDailyStreakState() }
    }

    fun finishOnboarding() {
        viewModelScope.launch { repository.setOnboardingCompleted() }
    }

    fun loginOrRegister(
        username: String,
        password: String,
        name: String,
        grade: String,
        role: UserRole,
        avatarIndex: Int,
        isNewRegistration: Boolean,
        onError: (String) -> Unit = {},
        onSuccess: () -> Unit = {}
    ) {
        viewModelScope.launch {
            if (!isNewRegistration && username.isNotBlank()) {
                val verify = repository.verifyCredentials(username, password)
                if (verify.isFailure) {
                    onError(verify.exceptionOrNull()?.message ?: "رمز عبور اشتباه است.")
                    return@launch
                }
            }
            repository.completeAuth(
                username = username,
                password = password,
                name = name,
                grade = grade,
                role = role,
                avatarIndex = avatarIndex,
                isNewRegistration = isNewRegistration
            )
            onSuccess()
        }
    }

    fun quickLoginAccount(account: SavedAccount, onSuccess: () -> Unit = {}) {
        viewModelScope.launch {
            repository.quickLoginSavedAccount(account.id)
            onSuccess()
        }
    }

    fun deleteSavedAccount(accountId: String) {
        viewModelScope.launch { repository.deleteSavedAccount(accountId) }
    }

    fun updateProfile(name: String, grade: String, avatarIndex: Int) {
        viewModelScope.launch { repository.updateProfile(name, grade, avatarIndex) }
    }

    fun switchRole(role: UserRole) {
        viewModelScope.launch { repository.switchRole(role) }
    }

    fun completeLesson(lesson: LessonModel, solvedExercise: Boolean = false) {
        val alreadyDone = uiState.value.completedLessonIds.contains(lesson.id)
        val bonusStars = if (!alreadyDone && solvedExercise) 3 else 0
        val bonusXp = if (!alreadyDone && solvedExercise) 15 else 0
        viewModelScope.launch {
            val awardResult = repository.completeLesson(
                lesson = lesson,
                alreadyCompleted = alreadyDone,
                bonusXp = bonusXp,
                bonusStars = bonusStars
            )
            _celebration.value = CelebrationState(
                titleFa = when {
                    alreadyDone -> "مرور عالی بود!"
                    solvedExercise -> "شاهکار! درس و تمرین کامل شد!"
                    else -> "آفرین قهرمان!"
                },
                messageFa = when {
                    alreadyDone -> "یوزی خوشحاله که دوباره «${lesson.titleFa}» را مرور کردی!"
                    solvedExercise -> "«${lesson.titleFa}» تمام شد و چون تمرین تعاملی را درست زدی، جایزه‌ی ویژه گرفتی!"
                    else -> "درس «${lesson.titleFa}» با موفقیت تمام شد و پاداش به حساب تو اضافه شد."
                },
                starsEarned = if (alreadyDone) 0 else lesson.starReward + bonusStars,
                xpEarned = if (alreadyDone) 0 else lesson.xpReward + bonusXp,
                streakIncreased = awardResult?.streakIncreased == true,
                newStreakDays = awardResult?.newStreakDays ?: 0
            )
        }
    }

    fun recordQuizResult(
        modeTitleFa: String,
        subjectId: SubjectId,
        score: Int,
        total: Int,
        xpEarned: Int,
        starsEarned: Int,
        bestStreak: Int = 0,
        bonusXp: Int = 0
    ) {
        viewModelScope.launch {
            val awardResult = repository.recordQuizResult(modeTitleFa, subjectId, score, total, xpEarned, starsEarned)
            _celebration.value = CelebrationState(
                titleFa = com.example.ui.components.YooziFeedbackBank.quizSummaryTitle(score, total, bestStreak),
                messageFa = com.example.ui.components.YooziFeedbackBank.quizSummaryMessage(score, total, bestStreak, bonusXp),
                starsEarned = starsEarned,
                xpEarned = xpEarned,
                streakIncreased = awardResult.streakIncreased,
                newStreakDays = awardResult.newStreakDays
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

    fun loadWordPressPosts(forceRefresh: Boolean = false) {
        val current = _wordPressState.value
        if (!forceRefresh && (current is WordPressPostsUiState.Loading || current is WordPressPostsUiState.Success)) {
            return
        }
        viewModelScope.launch {
            _wordPressState.value = WordPressPostsUiState.Loading
            _wordPressState.value = wordPressRepository.fetchLatestPosts(limit = 10)
        }
    }

    fun logout() {
        viewModelScope.launch { repository.logout() }
    }

    class Factory(
        private val repository: PanjomestanRepository,
        private val wordPressRepository: WordPressRepository = WordPressRepository()
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            return MainViewModel(repository, wordPressRepository) as T
        }
    }
}
