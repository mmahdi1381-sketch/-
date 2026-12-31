package com.example.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.audio.LocalYooziVoice
import com.example.domain.model.LessonModel
import com.example.domain.model.SubjectId
import com.example.ui.components.AnimatedContactFab
import com.example.ui.components.AnimatedMusicFab
import com.example.ui.components.CelebrationDialog
import com.example.ui.components.MainTab
import com.example.ui.components.PanjomestanBottomBar
import com.example.ui.components.YooziVoiceOverlayBar
import com.example.cinema.CinemaVideoItem
import com.example.ui.screens.AdventureMapScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.CinemaPlayerScreen
import com.example.ui.screens.CinemaScreen
import com.example.ui.screens.ContactUsScreen
import com.example.ui.screens.GamesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.LessonGameWebViewScreen
import com.example.ui.screens.LessonGamesBrowserScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.NotificationsScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.ParentDashboardScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SplashScreen
import androidx.compose.ui.platform.LocalContext
import com.example.ui.screens.TeacherDashboardScreen
import com.example.ui.screens.WorksheetPreviewScreen
import com.example.ui.screens.WorksheetsScreen
import com.example.ui.theme.WarmCream
import com.example.ui.viewmodel.MainViewModel
import com.example.ui.viewmodel.PanjomestanUiState
import com.example.worksheets.WorksheetContent
import com.example.worksheets.WorksheetRepository

private enum class RootDestination {
    SPLASH, ONBOARDING, AUTH, MAIN
}

private enum class OverlayScreen {
    NONE, LIBRARY, PARENT, TEACHER, NOTIFICATIONS, SETTINGS, CONTACT, LESSON_GAMES_BROWSER, CINEMA, WORKSHEETS
}

@Composable
fun PanjomestanRoot(
    uiState: PanjomestanUiState,
    viewModel: MainViewModel
) {
    var root by remember { mutableStateOf(RootDestination.SPLASH) }
    var currentTab by remember { mutableStateOf(MainTab.HOME) }
    var overlay by remember { mutableStateOf(OverlayScreen.NONE) }
    val voice = LocalYooziVoice.current

    var pendingSubjectId by remember { mutableStateOf<SubjectId?>(null) }
    var pendingLesson by remember { mutableStateOf<LessonModel?>(null) }
    var pendingQuizSubjectId by remember { mutableStateOf<SubjectId?>(null) }
    var pendingQuizChapterTag by remember { mutableStateOf<String?>(null) }
    var activeGameLesson by remember { mutableStateOf<LessonModel?>(null) }
    var activeCinemaItem by remember { mutableStateOf<CinemaVideoItem?>(null) }
    var activePreviewWorksheet by remember { mutableStateOf<WorksheetContent?>(null) }
    val appContext = LocalContext.current

    // Back from non-home tabs returns to Home when no overlay is open
    BackHandler(enabled = root == RootDestination.MAIN && activeGameLesson == null && activeCinemaItem == null && activePreviewWorksheet == null && overlay == OverlayScreen.NONE && currentTab != MainTab.HOME) {
        currentTab = MainTab.HOME
    }

    Crossfade(targetState = root, label = "root_crossfade") { destination ->
        when (destination) {
            RootDestination.SPLASH -> {
                SplashScreen(
                    isReady = uiState.isReady,
                    onFinished = {
                        root = when {
                            uiState.profile.onboardingCompleted && uiState.profile.isLoggedIn -> RootDestination.MAIN
                            uiState.profile.onboardingCompleted -> RootDestination.AUTH
                            else -> RootDestination.ONBOARDING
                        }
                    }
                )
            }

            RootDestination.ONBOARDING -> {
                OnboardingScreen(
                    onFinish = {
                        viewModel.finishOnboarding()
                        root = RootDestination.AUTH
                    }
                )
            }

            RootDestination.AUTH -> {
                AuthScreen(
                    savedAccounts = uiState.savedAccounts,
                    onQuickLogin = { account ->
                        viewModel.quickLoginAccount(account) {
                            currentTab = MainTab.HOME
                            overlay = OverlayScreen.NONE
                            root = RootDestination.MAIN
                        }
                    },
                    onDeleteAccount = viewModel::deleteSavedAccount,
                    onAuthenticated = { username, password, name, grade, role, avatarIndex, isNewRegistration, onError ->
                        viewModel.loginOrRegister(
                            username = username,
                            password = password,
                            name = name,
                            grade = grade,
                            role = role,
                            avatarIndex = avatarIndex,
                            isNewRegistration = isNewRegistration,
                            onError = onError,
                            onSuccess = {
                                currentTab = MainTab.HOME
                                overlay = OverlayScreen.NONE
                                root = RootDestination.MAIN
                            }
                        )
                    }
                )
            }

            RootDestination.MAIN -> {
                Scaffold(
                    containerColor = WarmCream,
                    contentWindowInsets = WindowInsets.statusBars,
                    floatingActionButton = {
                        if (overlay == OverlayScreen.NONE && activeGameLesson == null && activeCinemaItem == null && activePreviewWorksheet == null) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                AnimatedMusicFab(
                                    isPlaying = uiState.profile.soundEnabled,
                                    onToggle = {
                                        viewModel.updateSettings(
                                            soundEnabled = !uiState.profile.soundEnabled
                                        )
                                    }
                                )
                                if (currentTab != MainTab.MAP) {
                                    AnimatedContactFab(
                                        onClick = { overlay = OverlayScreen.CONTACT }
                                    )
                                }
                            }
                        }
                    },
                    bottomBar = {
                        if (overlay == OverlayScreen.NONE && activeGameLesson == null && activeCinemaItem == null && activePreviewWorksheet == null) {
                            PanjomestanBottomBar(
                                currentTab = currentTab,
                                onSelectTab = { tab ->
                                    pendingSubjectId = null
                                    pendingLesson = null
                                    pendingQuizSubjectId = null
                                    pendingQuizChapterTag = null
                                    currentTab = tab
                                }
                            )
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                    ) {
                        when (overlay) {
                            OverlayScreen.LIBRARY -> LibraryScreen(
                                uiState = uiState,
                                onBack = { overlay = OverlayScreen.NONE },
                                onToggleBookmark = viewModel::toggleBookmark,
                                onRecordView = viewModel::recordResourceView,
                                onLoadWordPressPosts = { viewModel.loadWordPressPosts(forceRefresh = false) },
                                onRefreshWordPressPosts = { viewModel.loadWordPressPosts(forceRefresh = true) },
                                onOpenWorksheets = { overlay = OverlayScreen.WORKSHEETS }
                            )

                            OverlayScreen.PARENT -> ParentDashboardScreen(
                                uiState = uiState,
                                onBack = { overlay = OverlayScreen.NONE },
                                onUpdateSettings = { notifs, mission, privacy ->
                                    viewModel.updateSettings(
                                        notificationsEnabled = notifs,
                                        missionReminderEnabled = mission,
                                        safePrivacyMode = privacy
                                    )
                                }
                            )

                            OverlayScreen.TEACHER -> TeacherDashboardScreen(
                                uiState = uiState,
                                onBack = { overlay = OverlayScreen.NONE },
                                onAddAssignment = viewModel::addTeacherAssignment,
                                onDeleteAssignment = viewModel::deleteAssignment
                            )

                            OverlayScreen.NOTIFICATIONS -> NotificationsScreen(
                                uiState = uiState,
                                onBack = { overlay = OverlayScreen.NONE },
                                onMarkRead = viewModel::markNotificationRead,
                                onMarkAllRead = viewModel::markAllNotificationsRead
                            )

                            OverlayScreen.CONTACT -> ContactUsScreen(
                                onBack = { overlay = OverlayScreen.NONE }
                            )

                            OverlayScreen.LESSON_GAMES_BROWSER -> LessonGamesBrowserScreen(
                                onBack = { overlay = OverlayScreen.NONE },
                                onPlayLessonGame = { lesson -> activeGameLesson = lesson }
                            )

                            OverlayScreen.CINEMA -> CinemaScreen(
                                onBack = { overlay = OverlayScreen.NONE },
                                onPlayItem = { item -> activeCinemaItem = item }
                            )

                            OverlayScreen.WORKSHEETS -> WorksheetsScreen(
                                onBack = { overlay = OverlayScreen.NONE },
                                onPreviewWorksheet = { ws -> activePreviewWorksheet = ws }
                            )

                            OverlayScreen.SETTINGS -> SettingsScreen(
                                uiState = uiState,
                                onBack = { overlay = OverlayScreen.NONE },
                                onUpdateProfile = viewModel::updateProfile,
                                onSwitchRole = viewModel::switchRole,
                                onUpdateSettings = { notifs, mission, sound, largeText, privacy ->
                                    viewModel.updateSettings(
                                        notificationsEnabled = notifs,
                                        missionReminderEnabled = mission,
                                        soundEnabled = sound,
                                        largeTextEnabled = largeText,
                                        safePrivacyMode = privacy
                                    )
                                },
                                onOpenContact = { overlay = OverlayScreen.CONTACT },
                                onLogout = {
                                    viewModel.logout()
                                    overlay = OverlayScreen.NONE
                                    currentTab = MainTab.HOME
                                    root = RootDestination.AUTH
                                }
                            )

                            OverlayScreen.NONE -> {
                                when (currentTab) {
                                    MainTab.HOME -> HomeScreen(
                                        uiState = uiState,
                                        onOpenSubject = { subjectId ->
                                            pendingSubjectId = subjectId
                                            pendingLesson = null
                                            currentTab = MainTab.LEARN
                                        },
                                        onOpenLesson = { lesson ->
                                            pendingLesson = lesson
                                            pendingSubjectId = lesson.subjectId
                                            currentTab = MainTab.LEARN
                                        },
                                        onOpenGames = { currentTab = MainTab.GAMES },
                                        onOpenCinema = { overlay = OverlayScreen.CINEMA },
                                        onOpenWorksheets = { overlay = OverlayScreen.WORKSHEETS },
                                        onOpenLibrary = { overlay = OverlayScreen.LIBRARY },
                                        onOpenNotifications = { overlay = OverlayScreen.NOTIFICATIONS },
                                        onOpenMap = { currentTab = MainTab.MAP }
                                    )

                                    MainTab.LEARN -> LearnScreen(
                                        uiState = uiState,
                                        initialSubjectId = pendingSubjectId,
                                        initialLesson = pendingLesson,
                                        onClearInitialSelection = {
                                            pendingSubjectId = null
                                            pendingLesson = null
                                        },
                                        onCompleteLesson = viewModel::completeLesson,
                                        onStartSubjectQuiz = { subjectId ->
                                            pendingQuizSubjectId = subjectId
                                            pendingQuizChapterTag = null
                                            currentTab = MainTab.GAMES
                                        },
                                        onStartChapterQuiz = { subjectId, chapterId ->
                                            pendingQuizSubjectId = subjectId
                                            pendingQuizChapterTag = chapterId
                                            currentTab = MainTab.GAMES
                                        },
                                        onOpenLibrary = { overlay = OverlayScreen.LIBRARY },
                                        onPlayLessonGame = { lesson -> activeGameLesson = lesson },
                                        onOpenCinema = { overlay = OverlayScreen.CINEMA },
                                        onPlayCinemaItem = { item -> activeCinemaItem = item },
                                        onOpenWorksheets = { overlay = OverlayScreen.WORKSHEETS },
                                        onOpenLessonWorksheet = { lesson ->
                                            activePreviewWorksheet = WorksheetRepository.buildForLesson(appContext, lesson)
                                        }
                                    )

                                    MainTab.GAMES -> GamesScreen(
                                        uiState = uiState,
                                        initialQuizSubjectId = pendingQuizSubjectId,
                                        initialQuizChapterTag = pendingQuizChapterTag,
                                        onClearInitialQuiz = {
                                            pendingQuizSubjectId = null
                                            pendingQuizChapterTag = null
                                        },
                                        onQuizCompleted = viewModel::recordQuizResult,
                                        onOpenLessonGamesBrowser = { overlay = OverlayScreen.LESSON_GAMES_BROWSER }
                                    )

                                    MainTab.MAP -> AdventureMapScreen(
                                        uiState = uiState,
                                        onOpenSubject = { subjectId ->
                                            pendingSubjectId = subjectId
                                            pendingLesson = null
                                            currentTab = MainTab.LEARN
                                        },
                                        onOpenGames = { currentTab = MainTab.GAMES }
                                    )

                                    MainTab.PROFILE -> ProfileScreen(
                                        uiState = uiState,
                                        onOpenParentDashboard = { overlay = OverlayScreen.PARENT },
                                        onOpenTeacherDashboard = { overlay = OverlayScreen.TEACHER },
                                        onOpenLibrary = { overlay = OverlayScreen.LIBRARY },
                                        onOpenNotifications = { overlay = OverlayScreen.NOTIFICATIONS },
                                        onOpenContact = { overlay = OverlayScreen.CONTACT },
                                        onOpenSettings = { overlay = OverlayScreen.SETTINGS }
                                    )
                                }
                            }
                        }
                        activeGameLesson?.let { gameLesson ->
                            LessonGameWebViewScreen(
                                lesson = gameLesson,
                                soundEnabled = uiState.profile.soundEnabled,
                                onBack = { activeGameLesson = null },
                                onGameCompleted = { title, subjectId, score, total, xp, stars, bestStreak, bonusXp ->
                                    viewModel.recordQuizResult(
                                        modeTitleFa = title,
                                        subjectId = subjectId,
                                        score = score,
                                        total = total,
                                        xpEarned = xp,
                                        starsEarned = stars,
                                        bestStreak = bestStreak,
                                        bonusXp = bonusXp
                                    )
                                }
                            )
                        }
                        activeCinemaItem?.let { cinemaItem ->
                            CinemaPlayerScreen(
                                item = cinemaItem,
                                initialSoundEnabled = uiState.profile.soundEnabled,
                                onBack = { activeCinemaItem = null },
                                onOpenLessonGame = { lesson ->
                                    activeCinemaItem = null
                                    activeGameLesson = lesson
                                }
                            )
                        }
                        activePreviewWorksheet?.let { ws ->
                            WorksheetPreviewScreen(
                                worksheet = ws,
                                onBack = { activePreviewWorksheet = null }
                            )
                        }
                        if (activeGameLesson == null && activeCinemaItem == null && activePreviewWorksheet == null) {
                            YooziVoiceOverlayBar(
                                modifier = Modifier
                                    .align(Alignment.TopCenter)
                                    .padding(top = 4.dp)
                            )
                        }
                    }
                }
            }
        }
    }

    // Animated Yoozi Celebration Dialog
    uiState.celebration?.let { celebration ->
        LaunchedEffect(celebration.titleFa, celebration.messageFa) {
            voice?.speakCelebration(celebration.titleFa, celebration.messageFa)
        }
        CelebrationDialog(
            state = celebration,
            onDismiss = viewModel::dismissCelebration
        )
    }
}
