package com.artspb.composescope.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.artspb.composescope.domain.model.AppLanguage
import com.artspb.composescope.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "composescope_prefs"
)

data class UserPreferences(
    val language: AppLanguage = AppLanguage.RU,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val completedLabIds: Set<String> = emptySet()
)

/**
 * Храню язык, тему и прогресс изучения лабораторий в DataStore,
 * чтобы состояние сохранялось между запусками приложения.
 */
class PreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("app_language")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val COMPLETED_LABS = stringSetPreferencesKey("completed_labs")
    }

    val userPreferences: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            language = AppLanguage.fromCode(prefs[Keys.LANGUAGE]),
            themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            completedLabIds = prefs[Keys.COMPLETED_LABS] ?: emptySet()
        )
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.key
        }
    }

    suspend fun toggleLabCompleted(labId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.COMPLETED_LABS] ?: emptySet()
            prefs[Keys.COMPLETED_LABS] = if (labId in current) {
                current - labId
            } else {
                current + labId
            }
        }
    }
}
