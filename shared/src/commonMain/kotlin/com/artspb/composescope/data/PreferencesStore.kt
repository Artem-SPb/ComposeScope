package com.artspb.composescope.data

import com.artspb.composescope.domain.model.AppLanguage
import com.artspb.composescope.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class UserPreferences(
    val language: AppLanguage = AppLanguage.RU,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val completedLabIds: Set<String> = emptySet()
)

/**
 * Кроссплатформенное хранилище настроек и прогресса:
 * на Android — DataStore Preferences, в браузере (Wasm) — window.localStorage.
 */
interface PreferencesStore {
    val userPreferences: Flow<UserPreferences>
    suspend fun setLanguage(language: AppLanguage)
    suspend fun setThemeMode(mode: ThemeMode)
    suspend fun toggleLabCompleted(labId: String)
}

class InMemoryPreferencesStore : PreferencesStore {
    private val state = MutableStateFlow(UserPreferences())
    override val userPreferences: Flow<UserPreferences> = state.asStateFlow()

    override suspend fun setLanguage(language: AppLanguage) {
        state.update { it.copy(language = language) }
    }

    override suspend fun setThemeMode(mode: ThemeMode) {
        state.update { it.copy(themeMode = mode) }
    }

    override suspend fun toggleLabCompleted(labId: String) {
        state.update { current ->
            val updated = if (labId in current.completedLabIds) {
                current.completedLabIds - labId
            } else {
                current.completedLabIds + labId
            }
            current.copy(completedLabIds = updated)
        }
    }
}
