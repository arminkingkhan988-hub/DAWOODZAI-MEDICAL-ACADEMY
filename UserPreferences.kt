package com.example.data.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "dawoodzai_prefs")

enum class AppLanguage(val code: String) { EN("en"), PS("ps") }
enum class ThemeMode(val key: String) { SYSTEM("system"), LIGHT("light"), DARK("dark") }

data class UserPrefs(
    val language: AppLanguage = AppLanguage.EN,
    val themeMode: ThemeMode = ThemeMode.LIGHT,
    val onboardingDone: Boolean = false,
    val studyRemindersEnabled: Boolean = true,
    val studentName: String = ""
)

class UserPreferencesRepository(private val context: Context) {
    private val keyLang = stringPreferencesKey("language")
    private val keyTheme = stringPreferencesKey("theme_mode")
    private val keyOnboarding = booleanPreferencesKey("onboarding_done")
    private val keyReminders = booleanPreferencesKey("study_reminders")
    private val keyName = stringPreferencesKey("student_name")

    val prefs: Flow<UserPrefs> = context.dataStore.data.map { p ->
        val lang = if (p[keyLang] == AppLanguage.PS.code) AppLanguage.PS else AppLanguage.EN
        val theme = when (p[keyTheme]) {
            ThemeMode.DARK.key -> ThemeMode.DARK
            ThemeMode.SYSTEM.key -> ThemeMode.SYSTEM
            else -> ThemeMode.LIGHT
        }
        UserPrefs(
            language = lang,
            themeMode = theme,
            onboardingDone = p[keyOnboarding] ?: false,
            studyRemindersEnabled = p[keyReminders] ?: true,
            studentName = p[keyName] ?: ""
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { it[keyLang] = language.code }
    }

    suspend fun setThemeMode(themeMode: ThemeMode) {
        context.dataStore.edit { it[keyTheme] = themeMode.key }
    }

    suspend fun completeOnboarding() {
        context.dataStore.edit { it[keyOnboarding] = true }
    }

    suspend fun setStudyReminders(enabled: Boolean) {
        context.dataStore.edit { it[keyReminders] = enabled }
    }

    suspend fun setStudentName(name: String) {
        context.dataStore.edit { it[keyName] = name.trim() }
    }

    suspend fun restorePreferences(prefs: UserPrefs) {
        context.dataStore.edit { p ->
            p[keyLang] = prefs.language.code
            p[keyTheme] = prefs.themeMode.key
            p[keyOnboarding] = prefs.onboardingDone
            p[keyReminders] = prefs.studyRemindersEnabled
            p[keyName] = prefs.studentName.trim()
        }
    }
}
