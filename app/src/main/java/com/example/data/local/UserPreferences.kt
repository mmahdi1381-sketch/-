package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.SavedAccount
import com.example.domain.model.UserProfile
import com.example.domain.model.UserRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.security.MessageDigest
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

private val Context.panjomestanDataStore by preferencesDataStore(name = "panjomestan_prefs")

data class ProgressAwardResult(
    val newStreakDays: Int,
    val streakIncreased: Boolean,
    val dailyXpToday: Int,
    val dailyGoalXp: Int = UserProfile.DAILY_STREAK_XP_GOAL
)

private data class ResolvedStreak(
    val effectiveStreak: Int,
    val dailyXpToday: Int,
    val achievedToday: Boolean
)

class UserPreferences(private val context: Context) {
    private object Keys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val ACTIVE_ACCOUNT_ID = stringPreferencesKey("active_account_id")
        val SAVED_ACCOUNTS_JSON = stringPreferencesKey("saved_accounts_json")
        val DISPLAY_NAME = stringPreferencesKey("display_name")
        val GRADE = stringPreferencesKey("grade")
        val ROLE = stringPreferencesKey("role")
        val AVATAR_INDEX = intPreferencesKey("avatar_index")
        val TOTAL_XP = intPreferencesKey("total_xp")
        val TOTAL_STARS = intPreferencesKey("total_stars")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val DAILY_XP_TODAY = intPreferencesKey("daily_xp_today")
        val DAILY_XP_DATE_KEY = stringPreferencesKey("daily_xp_date_key")
        val LAST_STREAK_DATE_KEY = stringPreferencesKey("last_streak_date_key")
        val LEARNING_MINUTES = intPreferencesKey("learning_minutes_today")
        val PARENT_PIN = stringPreferencesKey("parent_pin")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val MISSION_REMINDER = booleanPreferencesKey("mission_reminder_enabled")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val LARGE_TEXT = booleanPreferencesKey("large_text_enabled")
        val SAFE_PRIVACY = booleanPreferencesKey("safe_privacy_mode")
    }

    val userProfileFlow: Flow<UserProfile> = context.panjomestanDataStore.data.map { prefs ->
        val role = prefs[Keys.ROLE]?.let { runCatching { UserRole.valueOf(it) }.getOrNull() }
            ?: UserRole.STUDENT
        val today = todayDayKey()
        val resolved = resolveEffectiveStreak(
            storedStreak = prefs[Keys.STREAK_DAYS],
            dailyXpStored = prefs[Keys.DAILY_XP_TODAY] ?: 0,
            dailyXpDateKey = prefs[Keys.DAILY_XP_DATE_KEY].orEmpty(),
            lastStreakDateKey = prefs[Keys.LAST_STREAK_DATE_KEY].orEmpty(),
            todayKey = today
        )
        UserProfile(
            id = prefs[Keys.ACTIVE_ACCOUNT_ID] ?: "local_student_1",
            displayName = prefs[Keys.DISPLAY_NAME] ?: "آرش",
            grade = prefs[Keys.GRADE] ?: "پایه پنجم",
            role = role,
            avatarIndex = prefs[Keys.AVATAR_INDEX] ?: 0,
            isLoggedIn = prefs[Keys.IS_LOGGED_IN] ?: false,
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
            totalXp = prefs[Keys.TOTAL_XP] ?: 180,
            totalStars = prefs[Keys.TOTAL_STARS] ?: 48,
            streakDays = resolved.effectiveStreak,
            dailyXpToday = resolved.dailyXpToday,
            dailyStreakGoalXp = UserProfile.DAILY_STREAK_XP_GOAL,
            dailyStreakAchievedToday = resolved.achievedToday,
            learningMinutesToday = prefs[Keys.LEARNING_MINUTES] ?: 25,
            parentPin = prefs[Keys.PARENT_PIN] ?: "1234",
            notificationsEnabled = prefs[Keys.NOTIFICATIONS_ENABLED] ?: true,
            missionReminderEnabled = prefs[Keys.MISSION_REMINDER] ?: true,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            largeTextEnabled = prefs[Keys.LARGE_TEXT] ?: false,
            safePrivacyMode = prefs[Keys.SAFE_PRIVACY] ?: true
        )
    }

    val savedAccountsFlow: Flow<List<SavedAccount>> = context.panjomestanDataStore.data.map { prefs ->
        decodeAccounts(prefs[Keys.SAVED_ACCOUNTS_JSON])
            .sortedByDescending { it.lastActiveMillis }
    }

    suspend fun awaitInitialLoad() {
        context.panjomestanDataStore.data.first()
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.panjomestanDataStore.edit { it[Keys.ONBOARDING_COMPLETED] = completed }
    }

    suspend fun registerOrSwitchAccount(
        username: String,
        password: String,
        name: String,
        grade: String,
        role: UserRole,
        avatarIndex: Int,
        isNewRegistration: Boolean,
        previousCompletedLessons: Set<String>
    ): SavedAccount {
        val cleanName = name.trim().ifBlank {
            when (role) {
                UserRole.STUDENT -> "قهرمان پنجمستان"
                UserRole.PARENT -> "والد گرامی"
                UserRole.TEACHER -> "معلم گرامی"
            }
        }
        val cleanUser = username.trim().ifBlank { cleanName }
        val accountId = normalizeId(cleanUser)
        val hashed = if (password.isNotBlank()) hashPassword(password.trim()) else ""
        lateinit var activeAccount: SavedAccount

        context.panjomestanDataStore.edit { prefs ->
            val accounts = decodeAccounts(prefs[Keys.SAVED_ACCOUNTS_JSON]).toMutableList()

            // First snapshot previously active account so nothing is ever lost
            val prevId = prefs[Keys.ACTIVE_ACCOUNT_ID]
            if (!prevId.isNullOrBlank() && prevId != accountId) {
                val prevIdx = accounts.indexOfFirst { it.id == prevId }
                if (prevIdx >= 0) {
                    accounts[prevIdx] = accounts[prevIdx].copy(
                        displayName = prefs[Keys.DISPLAY_NAME] ?: accounts[prevIdx].displayName,
                        grade = prefs[Keys.GRADE] ?: accounts[prevIdx].grade,
                        role = prefs[Keys.ROLE]?.let { runCatching { UserRole.valueOf(it) }.getOrNull() }
                            ?: accounts[prevIdx].role,
                        avatarIndex = prefs[Keys.AVATAR_INDEX] ?: accounts[prevIdx].avatarIndex,
                        totalXp = prefs[Keys.TOTAL_XP] ?: accounts[prevIdx].totalXp,
                        totalStars = prefs[Keys.TOTAL_STARS] ?: accounts[prevIdx].totalStars,
                        streakDays = prefs[Keys.STREAK_DAYS] ?: accounts[prevIdx].streakDays,
                        dailyXpToday = prefs[Keys.DAILY_XP_TODAY] ?: accounts[prevIdx].dailyXpToday,
                        dailyXpDateKey = prefs[Keys.DAILY_XP_DATE_KEY] ?: accounts[prevIdx].dailyXpDateKey,
                        lastStreakDateKey = prefs[Keys.LAST_STREAK_DATE_KEY] ?: accounts[prevIdx].lastStreakDateKey,
                        learningMinutesToday = prefs[Keys.LEARNING_MINUTES] ?: accounts[prevIdx].learningMinutesToday,
                        completedLessonIds = previousCompletedLessons,
                        lastActiveMillis = System.currentTimeMillis()
                    )
                }
            }

            val existingIdx = accounts.indexOfFirst { it.id == accountId }
            activeAccount = if (existingIdx >= 0 && !isNewRegistration) {
                accounts[existingIdx].copy(
                    lastActiveMillis = System.currentTimeMillis()
                )
            } else if (existingIdx >= 0 && isNewRegistration) {
                accounts[existingIdx].copy(
                    username = cleanUser,
                    displayName = cleanName,
                    grade = grade.ifBlank { "پایه پنجم" },
                    role = role,
                    avatarIndex = avatarIndex,
                    passwordHash = if (hashed.isNotEmpty()) hashed else accounts[existingIdx].passwordHash,
                    lastActiveMillis = System.currentTimeMillis()
                )
            } else {
                SavedAccount(
                    id = accountId,
                    username = cleanUser,
                    displayName = cleanName,
                    grade = grade.ifBlank { "پایه پنجم" },
                    role = role,
                    avatarIndex = avatarIndex,
                    passwordHash = hashed,
                    totalXp = 0,
                    totalStars = 0,
                    streakDays = 0,
                    dailyXpToday = 0,
                    dailyXpDateKey = todayDayKey(),
                    lastStreakDateKey = "",
                    learningMinutesToday = 0,
                    completedLessonIds = emptySet(),
                    lastActiveMillis = System.currentTimeMillis()
                )
            }

            if (existingIdx >= 0) {
                accounts[existingIdx] = activeAccount
            } else {
                accounts.add(activeAccount)
            }

            prefs[Keys.ONBOARDING_COMPLETED] = true
            prefs[Keys.IS_LOGGED_IN] = true
            prefs[Keys.ACTIVE_ACCOUNT_ID] = activeAccount.id
            prefs[Keys.DISPLAY_NAME] = activeAccount.displayName
            prefs[Keys.GRADE] = activeAccount.grade
            prefs[Keys.ROLE] = activeAccount.role.name
            prefs[Keys.AVATAR_INDEX] = activeAccount.avatarIndex
            prefs[Keys.TOTAL_XP] = activeAccount.totalXp
            prefs[Keys.TOTAL_STARS] = activeAccount.totalStars
            prefs[Keys.STREAK_DAYS] = activeAccount.streakDays
            prefs[Keys.DAILY_XP_TODAY] = activeAccount.dailyXpToday
            prefs[Keys.DAILY_XP_DATE_KEY] = activeAccount.dailyXpDateKey
            prefs[Keys.LAST_STREAK_DATE_KEY] = activeAccount.lastStreakDateKey
            prefs[Keys.LEARNING_MINUTES] = activeAccount.learningMinutesToday
            prefs[Keys.SAVED_ACCOUNTS_JSON] = encodeAccounts(accounts)
        }

        return activeAccount
    }

    suspend fun quickLoginSavedAccount(
        accountId: String,
        previousCompletedLessons: Set<String>
    ): SavedAccount? {
        var restored: SavedAccount? = null
        context.panjomestanDataStore.edit { prefs ->
            val accounts = decodeAccounts(prefs[Keys.SAVED_ACCOUNTS_JSON]).toMutableList()
            val prevId = prefs[Keys.ACTIVE_ACCOUNT_ID]
            if (!prevId.isNullOrBlank() && prevId != accountId) {
                val prevIdx = accounts.indexOfFirst { it.id == prevId }
                if (prevIdx >= 0) {
                    accounts[prevIdx] = accounts[prevIdx].copy(
                        displayName = prefs[Keys.DISPLAY_NAME] ?: accounts[prevIdx].displayName,
                        grade = prefs[Keys.GRADE] ?: accounts[prevIdx].grade,
                        role = prefs[Keys.ROLE]?.let { runCatching { UserRole.valueOf(it) }.getOrNull() }
                            ?: accounts[prevIdx].role,
                        avatarIndex = prefs[Keys.AVATAR_INDEX] ?: accounts[prevIdx].avatarIndex,
                        totalXp = prefs[Keys.TOTAL_XP] ?: accounts[prevIdx].totalXp,
                        totalStars = prefs[Keys.TOTAL_STARS] ?: accounts[prevIdx].totalStars,
                        streakDays = prefs[Keys.STREAK_DAYS] ?: accounts[prevIdx].streakDays,
                        dailyXpToday = prefs[Keys.DAILY_XP_TODAY] ?: accounts[prevIdx].dailyXpToday,
                        dailyXpDateKey = prefs[Keys.DAILY_XP_DATE_KEY] ?: accounts[prevIdx].dailyXpDateKey,
                        lastStreakDateKey = prefs[Keys.LAST_STREAK_DATE_KEY] ?: accounts[prevIdx].lastStreakDateKey,
                        learningMinutesToday = prefs[Keys.LEARNING_MINUTES] ?: accounts[prevIdx].learningMinutesToday,
                        completedLessonIds = previousCompletedLessons
                    )
                }
            }
            val targetIdx = accounts.indexOfFirst { it.id == accountId }
            if (targetIdx >= 0) {
                val target = accounts[targetIdx].copy(lastActiveMillis = System.currentTimeMillis())
                accounts[targetIdx] = target
                restored = target
                prefs[Keys.ONBOARDING_COMPLETED] = true
                prefs[Keys.IS_LOGGED_IN] = true
                prefs[Keys.ACTIVE_ACCOUNT_ID] = target.id
                prefs[Keys.DISPLAY_NAME] = target.displayName
                prefs[Keys.GRADE] = target.grade
                prefs[Keys.ROLE] = target.role.name
                prefs[Keys.AVATAR_INDEX] = target.avatarIndex
                prefs[Keys.TOTAL_XP] = target.totalXp
                prefs[Keys.TOTAL_STARS] = target.totalStars
                prefs[Keys.STREAK_DAYS] = target.streakDays
                prefs[Keys.DAILY_XP_TODAY] = target.dailyXpToday
                prefs[Keys.DAILY_XP_DATE_KEY] = target.dailyXpDateKey
                prefs[Keys.LAST_STREAK_DATE_KEY] = target.lastStreakDateKey
                prefs[Keys.LEARNING_MINUTES] = target.learningMinutesToday
                prefs[Keys.SAVED_ACCOUNTS_JSON] = encodeAccounts(accounts)
            }
        }
        return restored
    }

    suspend fun findAccountByUsername(username: String): SavedAccount? {
        val targetId = normalizeId(username)
        val prefs = context.panjomestanDataStore.data.first()
        return decodeAccounts(prefs[Keys.SAVED_ACCOUNTS_JSON]).firstOrNull {
            it.id == targetId || normalizeId(it.displayName) == targetId
        }
    }

    suspend fun deleteSavedAccount(accountId: String) {
        context.panjomestanDataStore.edit { prefs ->
            val accounts = decodeAccounts(prefs[Keys.SAVED_ACCOUNTS_JSON])
                .filterNot { it.id == accountId }
            prefs[Keys.SAVED_ACCOUNTS_JSON] = encodeAccounts(accounts)
            if (prefs[Keys.ACTIVE_ACCOUNT_ID] == accountId) {
                prefs[Keys.IS_LOGGED_IN] = false
                prefs.remove(Keys.ACTIVE_ACCOUNT_ID)
            }
        }
    }

    suspend fun saveActiveSnapshot(completedLessonIds: Set<String>) {
        context.panjomestanDataStore.edit { prefs ->
            val accounts = decodeAccounts(prefs[Keys.SAVED_ACCOUNTS_JSON]).toMutableList()
            val activeId = prefs[Keys.ACTIVE_ACCOUNT_ID] ?: run {
                val fallbackName = prefs[Keys.DISPLAY_NAME] ?: return@edit
                normalizeId(fallbackName)
            }
            val displayName = prefs[Keys.DISPLAY_NAME] ?: "قهرمان پنجمستان"
            val grade = prefs[Keys.GRADE] ?: "پایه پنجم"
            val role = prefs[Keys.ROLE]?.let { runCatching { UserRole.valueOf(it) }.getOrNull() }
                ?: UserRole.STUDENT
            val avatarIndex = prefs[Keys.AVATAR_INDEX] ?: 0
            val totalXp = prefs[Keys.TOTAL_XP] ?: 0
            val totalStars = prefs[Keys.TOTAL_STARS] ?: 0
            val streakDays = prefs[Keys.STREAK_DAYS] ?: 0
            val dailyXpToday = prefs[Keys.DAILY_XP_TODAY] ?: 0
            val dailyXpDateKey = prefs[Keys.DAILY_XP_DATE_KEY].orEmpty()
            val lastStreakDateKey = prefs[Keys.LAST_STREAK_DATE_KEY].orEmpty()
            val learningMinutes = prefs[Keys.LEARNING_MINUTES] ?: 0

            val idx = accounts.indexOfFirst { it.id == activeId }
            if (idx >= 0) {
                accounts[idx] = accounts[idx].copy(
                    displayName = displayName,
                    grade = grade,
                    role = role,
                    avatarIndex = avatarIndex,
                    totalXp = totalXp,
                    totalStars = totalStars,
                    streakDays = streakDays,
                    dailyXpToday = dailyXpToday,
                    dailyXpDateKey = dailyXpDateKey,
                    lastStreakDateKey = lastStreakDateKey,
                    learningMinutesToday = learningMinutes,
                    completedLessonIds = completedLessonIds,
                    lastActiveMillis = System.currentTimeMillis()
                )
            } else {
                accounts.add(
                    SavedAccount(
                        id = activeId,
                        username = displayName,
                        displayName = displayName,
                        grade = grade,
                        role = role,
                        avatarIndex = avatarIndex,
                        totalXp = totalXp,
                        totalStars = totalStars,
                        streakDays = streakDays,
                        dailyXpToday = dailyXpToday,
                        dailyXpDateKey = dailyXpDateKey,
                        lastStreakDateKey = lastStreakDateKey,
                        learningMinutesToday = learningMinutes,
                        completedLessonIds = completedLessonIds,
                        lastActiveMillis = System.currentTimeMillis()
                    )
                )
            }
            prefs[Keys.ACTIVE_ACCOUNT_ID] = activeId
            prefs[Keys.SAVED_ACCOUNTS_JSON] = encodeAccounts(accounts)
        }
    }

    suspend fun updateProfile(name: String, grade: String, avatarIndex: Int) {
        context.panjomestanDataStore.edit {
            it[Keys.DISPLAY_NAME] = name.ifBlank { "قهرمان" }
            it[Keys.GRADE] = grade.ifBlank { "پایه پنجم" }
            it[Keys.AVATAR_INDEX] = avatarIndex
        }
    }

    suspend fun switchRole(role: UserRole) {
        context.panjomestanDataStore.edit { it[Keys.ROLE] = role.name }
    }

    suspend fun syncDailyStreakState() {
        val today = todayDayKey()
        context.panjomestanDataStore.edit { prefs ->
            val storedDate = prefs[Keys.DAILY_XP_DATE_KEY].orEmpty()
            val storedStreak = prefs[Keys.STREAK_DAYS]
            val resolved = resolveEffectiveStreak(
                storedStreak = storedStreak,
                dailyXpStored = prefs[Keys.DAILY_XP_TODAY] ?: 0,
                dailyXpDateKey = storedDate,
                lastStreakDateKey = prefs[Keys.LAST_STREAK_DATE_KEY].orEmpty(),
                todayKey = today
            )
            if (storedDate != today) {
                prefs[Keys.DAILY_XP_DATE_KEY] = today
                prefs[Keys.DAILY_XP_TODAY] = 0
                prefs[Keys.LEARNING_MINUTES] = 0
            }
            if (storedStreak != resolved.effectiveStreak) {
                prefs[Keys.STREAK_DAYS] = resolved.effectiveStreak
            }
        }
    }

    suspend fun awardProgress(xp: Int, stars: Int, addedMinutes: Int = 0): ProgressAwardResult {
        val safeXp = xp.coerceAtLeast(0)
        val safeStars = stars.coerceAtLeast(0)
        val today = todayDayKey()
        var result = ProgressAwardResult(
            newStreakDays = 0,
            streakIncreased = false,
            dailyXpToday = 0
        )
        context.panjomestanDataStore.edit { prefs ->
            val previousDate = prefs[Keys.DAILY_XP_DATE_KEY].orEmpty()
            val resolved = resolveEffectiveStreak(
                storedStreak = prefs[Keys.STREAK_DAYS],
                dailyXpStored = prefs[Keys.DAILY_XP_TODAY] ?: 0,
                dailyXpDateKey = previousDate,
                lastStreakDateKey = prefs[Keys.LAST_STREAK_DATE_KEY].orEmpty(),
                todayKey = today
            )
            val newDailyXp = resolved.dailyXpToday + safeXp
            val shouldIncreaseStreak = !resolved.achievedToday && newDailyXp >= UserProfile.DAILY_STREAK_XP_GOAL
            val newStreakDays = if (shouldIncreaseStreak) resolved.effectiveStreak + 1 else resolved.effectiveStreak

            prefs[Keys.TOTAL_XP] = (prefs[Keys.TOTAL_XP] ?: 0) + safeXp
            prefs[Keys.TOTAL_STARS] = (prefs[Keys.TOTAL_STARS] ?: 0) + safeStars
            prefs[Keys.DAILY_XP_DATE_KEY] = today
            prefs[Keys.DAILY_XP_TODAY] = newDailyXp
            prefs[Keys.STREAK_DAYS] = newStreakDays
            if (shouldIncreaseStreak) {
                prefs[Keys.LAST_STREAK_DATE_KEY] = today
            }
            if (addedMinutes > 0) {
                val baseMinutes = if (previousDate == today) (prefs[Keys.LEARNING_MINUTES] ?: 0) else 0
                prefs[Keys.LEARNING_MINUTES] = baseMinutes + addedMinutes
            }

            result = ProgressAwardResult(
                newStreakDays = newStreakDays,
                streakIncreased = shouldIncreaseStreak,
                dailyXpToday = newDailyXp,
                dailyGoalXp = UserProfile.DAILY_STREAK_XP_GOAL
            )
        }
        return result
    }

    suspend fun updateSettings(
        notificationsEnabled: Boolean? = null,
        missionReminderEnabled: Boolean? = null,
        soundEnabled: Boolean? = null,
        largeTextEnabled: Boolean? = null,
        safePrivacyMode: Boolean? = null,
        parentPin: String? = null
    ) {
        context.panjomestanDataStore.edit { prefs ->
            notificationsEnabled?.let { prefs[Keys.NOTIFICATIONS_ENABLED] = it }
            missionReminderEnabled?.let { prefs[Keys.MISSION_REMINDER] = it }
            soundEnabled?.let { prefs[Keys.SOUND_ENABLED] = it }
            largeTextEnabled?.let { prefs[Keys.LARGE_TEXT] = it }
            safePrivacyMode?.let { prefs[Keys.SAFE_PRIVACY] = it }
            parentPin?.let { if (it.length == 4) prefs[Keys.PARENT_PIN] = it }
        }
    }

    suspend fun logout(completedLessonIds: Set<String>) {
        saveActiveSnapshot(completedLessonIds)
        context.panjomestanDataStore.edit {
            it[Keys.ONBOARDING_COMPLETED] = true
            it[Keys.IS_LOGGED_IN] = false
        }
    }

    companion object {
        fun todayDayKey(nowMillis: Long = System.currentTimeMillis()): String {
            val cal = Calendar.getInstance()
            cal.timeInMillis = nowMillis
            val year = cal.get(Calendar.YEAR)
            val month = cal.get(Calendar.MONTH) + 1
            val day = cal.get(Calendar.DAY_OF_MONTH)
            return String.format(Locale.US, "%04d-%02d-%02d", year, month, day)
        }

        private fun parseDayIndex(dayKey: String): Long? {
            val parts = dayKey.split("-")
            if (parts.size != 3) return null
            val year = parts[0].toIntOrNull() ?: return null
            val month = parts[1].toIntOrNull() ?: return null
            val day = parts[2].toIntOrNull() ?: return null
            if (month !in 1..12 || day !in 1..31) return null
            val utcCal = Calendar.getInstance(TimeZone.getTimeZone("UTC")).apply {
                clear()
                set(year, month - 1, day, 0, 0, 0)
            }
            return utcCal.timeInMillis / 86_400_000L
        }

        internal fun daysBetween(fromKey: String, toKey: String): Int? {
            val fromIdx = parseDayIndex(fromKey) ?: return null
            val toIdx = parseDayIndex(toKey) ?: return null
            return (toIdx - fromIdx).toInt()
        }

        private fun resolveEffectiveStreak(
            storedStreak: Int?,
            dailyXpStored: Int,
            dailyXpDateKey: String,
            lastStreakDateKey: String,
            todayKey: String
        ): ResolvedStreak {
            val dailyXpToday = if (dailyXpDateKey == todayKey) dailyXpStored.coerceAtLeast(0) else 0
            val baseStreak = (storedStreak ?: 0).coerceAtLeast(0)

            if (lastStreakDateKey.isBlank()) {
                return ResolvedStreak(
                    effectiveStreak = baseStreak,
                    dailyXpToday = dailyXpToday,
                    achievedToday = false
                )
            }

            val diff = daysBetween(lastStreakDateKey, todayKey)
            return when {
                diff == null -> ResolvedStreak(
                    effectiveStreak = baseStreak,
                    dailyXpToday = dailyXpToday,
                    achievedToday = false
                )
                diff <= 0 -> ResolvedStreak(
                    effectiveStreak = baseStreak.coerceAtLeast(1),
                    dailyXpToday = dailyXpToday,
                    achievedToday = true
                )
                diff == 1 -> ResolvedStreak(
                    effectiveStreak = baseStreak,
                    dailyXpToday = dailyXpToday,
                    achievedToday = false
                )
                else -> ResolvedStreak(
                    effectiveStreak = 0,
                    dailyXpToday = dailyXpToday,
                    achievedToday = false
                )
            }
        }

        fun normalizeId(raw: String): String =
            raw.trim().lowercase().replace(Regex("\\s+"), "_")

        fun hashPassword(raw: String): String {
            val digest = MessageDigest.getInstance("SHA-256")
            val bytes = digest.digest("panjomestan_v1:$raw".toByteArray(Charsets.UTF_8))
            return bytes.joinToString("") { "%02x".format(it) }
        }

        private fun encodeAccounts(accounts: List<SavedAccount>): String {
            val arr = JSONArray()
            accounts.forEach { acc ->
                val obj = JSONObject().apply {
                    put("id", acc.id)
                    put("username", acc.username)
                    put("displayName", acc.displayName)
                    put("grade", acc.grade)
                    put("role", acc.role.name)
                    put("avatarIndex", acc.avatarIndex)
                    put("passwordHash", acc.passwordHash)
                    put("totalXp", acc.totalXp)
                    put("totalStars", acc.totalStars)
                    put("streakDays", acc.streakDays)
                    put("dailyXpToday", acc.dailyXpToday)
                    put("dailyXpDateKey", acc.dailyXpDateKey)
                    put("lastStreakDateKey", acc.lastStreakDateKey)
                    put("learningMinutesToday", acc.learningMinutesToday)
                    put("lastActiveMillis", acc.lastActiveMillis)
                    put("completedLessonIds", JSONArray(acc.completedLessonIds.toList()))
                }
                arr.put(obj)
            }
            return arr.toString()
        }

        private fun decodeAccounts(json: String?): List<SavedAccount> {
            if (json.isNullOrBlank()) return emptyList()
            return runCatching {
                val arr = JSONArray(json)
                buildList {
                    for (i in 0 until arr.length()) {
                        val obj = arr.getJSONObject(i)
                        val lessonsArr = obj.optJSONArray("completedLessonIds")
                        val lessonsSet = buildSet {
                            if (lessonsArr != null) {
                                for (j in 0 until lessonsArr.length()) {
                                    add(lessonsArr.getString(j))
                                }
                            }
                        }
                        val role = runCatching { UserRole.valueOf(obj.optString("role", UserRole.STUDENT.name)) }
                            .getOrDefault(UserRole.STUDENT)
                        add(
                            SavedAccount(
                                id = obj.getString("id"),
                                username = obj.optString("username", obj.optString("displayName")),
                                displayName = obj.optString("displayName", "قهرمان"),
                                grade = obj.optString("grade", "پایه پنجم"),
                                role = role,
                                avatarIndex = obj.optInt("avatarIndex", 0),
                                passwordHash = obj.optString("passwordHash", ""),
                                totalXp = obj.optInt("totalXp", 0),
                                totalStars = obj.optInt("totalStars", 0),
                                streakDays = obj.optInt("streakDays", 0),
                                dailyXpToday = obj.optInt("dailyXpToday", 0),
                                dailyXpDateKey = obj.optString("dailyXpDateKey", ""),
                                lastStreakDateKey = obj.optString("lastStreakDateKey", ""),
                                learningMinutesToday = obj.optInt("learningMinutesToday", 0),
                                completedLessonIds = lessonsSet,
                                lastActiveMillis = obj.optLong("lastActiveMillis", 0L)
                            )
                        )
                    }
                }
            }.getOrDefault(emptyList())
        }
    }
}
