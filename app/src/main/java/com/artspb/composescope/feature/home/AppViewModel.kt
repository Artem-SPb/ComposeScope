package com.artspb.composescope.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.artspb.composescope.data.CatalogRepository
import com.artspb.composescope.data.PreferencesRepository
import com.artspb.composescope.domain.model.AppLanguage
import com.artspb.composescope.domain.model.LabModule
import com.artspb.composescope.domain.model.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AppUiState(
    val language: AppLanguage = AppLanguage.RU,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val searchQuery: String = "",
    val completedLabIds: Set<String> = emptySet(),
    val filteredModules: List<LabModule> = CatalogRepository.modules,
    val totalAvailableCount: Int = CatalogRepository.availableTopicIds.size
) {
    val completedAvailableCount: Int
        get() = completedLabIds.count { it in CatalogRepository.availableTopicIds }

    val progressFraction: Float
        get() = if (totalAvailableCount == 0) 0f else completedAvailableCount.toFloat() / totalAvailableCount
}

/**
 * Основная ViewModel приложения: управляет настройками (RU/EN, тема),
 * прогрессом по лабораториям и фильтрацией каталога.
 */
class AppViewModel(
    private val preferencesRepository: PreferencesRepository
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")

    val uiState: StateFlow<AppUiState> = combine(
        preferencesRepository.userPreferences,
        searchQuery
    ) { prefs, query ->
        val filtered = if (query.isBlank()) {
            CatalogRepository.modules
        } else {
            CatalogRepository.modules.mapNotNull { module ->
                val matchingTopics = module.topics.filter { it.matchesQuery(query) }
                if (matchingTopics.isEmpty()) null else module.copy(topics = matchingTopics)
            }
        }
        AppUiState(
            language = prefs.language,
            themeMode = prefs.themeMode,
            searchQuery = query,
            completedLabIds = prefs.completedLabIds,
            filteredModules = filtered
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = AppUiState()
    )

    fun onSearchQueryChange(query: String) {
        searchQuery.value = query
    }

    fun onToggleLanguage() {
        viewModelScope.launch {
            preferencesRepository.setLanguage(uiState.value.language.toggle())
        }
    }

    fun onCycleThemeMode() {
        viewModelScope.launch {
            preferencesRepository.setThemeMode(uiState.value.themeMode.next())
        }
    }

    fun onToggleLabCompleted(labId: String) {
        viewModelScope.launch {
            preferencesRepository.toggleLabCompleted(labId)
        }
    }

    companion object {
        fun factory(preferencesRepository: PreferencesRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return AppViewModel(preferencesRepository) as T
                }
            }
    }
}
