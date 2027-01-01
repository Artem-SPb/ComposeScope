package com.artspb.composescope

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.i18n.StringsEn
import com.artspb.composescope.core.i18n.StringsRu
import com.artspb.composescope.core.ui.theme.ComposeScopeTheme
import com.artspb.composescope.domain.model.AppLanguage
import com.artspb.composescope.feature.home.AppViewModel
import com.artspb.composescope.navigation.ComposeScopeNavHost

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val container = (application as ComposeScopeApp).container

        setContent {
            val appViewModel: AppViewModel = viewModel(
                factory = AppViewModel.factory(container.preferencesRepository)
            )
            val uiState by appViewModel.uiState.collectAsStateWithLifecycle()
            val strings = if (uiState.language == AppLanguage.RU) StringsRu else StringsEn

            CompositionLocalProvider(LocalStrings provides strings) {
                ComposeScopeTheme(themeMode = uiState.themeMode) {
                    ComposeScopeNavHost(
                        uiState = uiState,
                        onSearchQueryChange = appViewModel::onSearchQueryChange,
                        onToggleLanguage = appViewModel::onToggleLanguage,
                        onCycleThemeMode = appViewModel::onCycleThemeMode,
                        onToggleLabCompleted = appViewModel::onToggleLabCompleted
                    )
                }
            }
        }
    }
}
