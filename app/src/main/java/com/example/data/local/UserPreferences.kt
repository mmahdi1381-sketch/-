package com.example.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.domain.model.UserProfile
import com.example.domain.model.UserRole
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.panjomestanDataStore by preferencesDataStore(name = "panjomestan_prefs")

class UserPreferences(private val context: Context) {
    private object Keys {
        val ONBOARDING_COMPLETED = booleanPreferencesKey("onboarding_completed")
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val DISPLAY_NAME = stringPreferencesKey("display_name")
        val GRADE = stringPreferencesKey("grade")
        val ROLE = stringPreferencesKey("role")
        val AVATAR_INDEX = intPreferencesKey("avatar_index")
        val TOTAL_XP = intPreferencesKey("total_xp")
        val TOTAL_STARS = intPreferencesKey("total_stars")
        val STREAK_DAYS = intPreferencesKey("streak_days")
        val LEARNING_MINUTES = intPreferencesKey("learning_minutes_today")
        val PARENT_PIN = stringPreferencesKey("parent_pin")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val MISSION_REMINDER = booleanPreferencesKey("mission_reminder_enabled")
        val SOUND_ENABLED = booleanPreferencesKey("sound_enabled")
        val LARGE_TEXT = booleanPreferencesKey("large_text_enabled")
        val SAFE_PRIVACY = booleanPreferencesKey("safe_privacy_mode")
    }

    val userProfileFlow: Flow<UserProfile> = context.panjomestanDataStore.data.map { prefs ->
        UserProfile(
            displayName = prefs[Keys.DISPLAY_NAME] ?: "آرش",
            grade = prefs[Keys.GRADE] ?: "پایه پنجم",
            role = prefs[Keys.ROLE]?.let { runCatching { UserRole.valueOf(it) }.getOrNull() }
                ?: UserRole.STUDENT,
            avatarIndex = prefs[Keys.AVATAR_INDEX] ?: 0,
            isLoggedIn = prefs[Keys.IS_LOGGED_IN] ?: false,
            onboardingCompleted = prefs[Keys.ONBOARDING_COMPLETED] ?: false,
            totalXp = prefs[Keys.TOTAL_XP] ?: 180,
            totalStars = prefs[Keys.TOTAL_STARS] ?: 48,
            streakDays = prefs[Keys.STREAK_DAYS] ?: 4,
            learningMinutesToday = prefs[Keys.LEARNING_MINUTES] ?: 25,
            parentPin = prefs[Keys.PARENT_PIN] ?: "1234",
            notificationsEnabled = prefs[Keys.NOTIFICATIONS_ENABLED] ?: true,
            missionReminderEnabled = prefs[Keys.MISSION_REMINDER] ?: true,
            soundEnabled = prefs[Keys.SOUND_ENABLED] ?: true,
            largeTextEnabled = prefs[Keys.LARGE_TEXT] ?: false,
            safePrivacyMode = prefs[Keys.SAFE_PRIVACY] ?: true
        )
    }

    suspend fun setOnboardingCompleted(completed: Boolean) {
        context.panjomestanDataStore.edit { it[Keys.ONBOARDING_COMPLETED] = completed }
    }

    suspend fun completeAuth(name: String, grade: String, role: UserRole, avatarIndex: Int) {
        context.panjomestanDataStore.edit {
            it[Keys.IS_LOGGED_IN] = true
            it[Keys.DISPLAY_NAME] = name.ifBlank { "قهرمان پنجمستان" }
            it[Keys.GRADE] = grade.ifBlank { "پایه پنجم" }
            it[Keys.ROLE] = role.name
            it[Keys.AVATAR_INDEX] = avatarIndex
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

    suspend fun awardProgress(xp: Int, stars: Int, addedMinutes: Int = 0) {
        context.panjomestanDataStore.edit {
            it[Keys.TOTAL_XP] = (it[Keys.TOTAL_XP] ?: 180) + xp
            it[Keys.TOTAL_STARS] = (it[Keys.TOTAL_STARS] ?: 48) + stars
            if (addedMinutes > 0) {
                it[Keys.LEARNING_MINUTES] = (it[Keys.LEARNING_MINUTES] ?: 25) + addedMinutes
            }
        }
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

    suspend fun logout() {
        context.panjomestanDataStore.edit {
            it[Keys.IS_LOGGED_IN] = false
        }
    }
}
