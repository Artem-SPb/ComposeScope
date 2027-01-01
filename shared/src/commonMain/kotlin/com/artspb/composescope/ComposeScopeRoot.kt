package com.artspb.composescope

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.i18n.StringsEn
import com.artspb.composescope.core.i18n.StringsRu
import com.artspb.composescope.core.platform.LocalPlatformServices
import com.artspb.composescope.core.platform.PlatformServices
import com.artspb.composescope.core.ui.theme.ComposeScopeTheme
import com.artspb.composescope.data.PreferencesStore
import com.artspb.composescope.domain.model.AppLanguage
import com.artspb.composescope.domain.model.LabIds
import com.artspb.composescope.feature.home.AppStateHolder
import com.artspb.composescope.feature.home.HomeScreen
import com.artspb.composescope.feature.module1.buttons.ButtonGalleryScreen
import com.artspb.composescope.feature.module1.imageicon.ImageIconLabScreen
import com.artspb.composescope.feature.module1.layouts.LayoutPlaygroundScreen
import com.artspb.composescope.feature.module1.modifierorder.ModifierOrderScreen
import com.artspb.composescope.feature.module1.text.TextLabScreen
import com.artspb.composescope.feature.module2.inputs.InputControlsScreen
import com.artspb.composescope.feature.module2.lazylists.LazyListsScreen
import com.artspb.composescope.feature.module2.overlays.OverlaysScreen
import com.artspb.composescope.feature.module2.theme.ThemeLabScreen
import com.artspb.composescope.feature.module3.phases.PhasesLabScreen
import com.artspb.composescope.feature.module3.recomposition.RecompositionLabScreen
import com.artspb.composescope.feature.module3.state.RememberLabScreen
import com.artspb.composescope.feature.module4.sideeffects.SideEffectsScreen
import com.artspb.composescope.feature.module5.animations.AnimationsScreen
import com.artspb.composescope.feature.module5.canvas.CanvasLabScreen
import com.artspb.composescope.feature.module5.gestures.GesturesScreen
import com.artspb.composescope.feature.module6.challenges.FixComposeScreen
import com.artspb.composescope.feature.module6.cheatsheet.XmlCheatsheetScreen
import com.artspb.composescope.feature.module6.interop.AndroidViewScreen

/**
 * Единая кроссплатформенная точка входа ComposeScope (Android + Web/Wasm).
 * На широких экранах браузера аккуратно ограничиваю ширину контента (max 740.dp).
 */
@Composable
fun ComposeScopeRoot(
    preferencesStore: PreferencesStore,
    platformServices: PlatformServices
) {
    val scope = rememberCoroutineScope()
    val stateHolder = remember(preferencesStore) { AppStateHolder(preferencesStore, scope) }
    val uiState by stateHolder.uiState.collectAsState()
    val strings = if (uiState.language == AppLanguage.RU) StringsRu else StringsEn

    var currentLabId by rememberSaveable { mutableStateOf<String?>(null) }

    platformServices.BackHandlerEffect(enabled = currentLabId != null) {
        currentLabId = null
    }

    CompositionLocalProvider(
        LocalStrings provides strings,
        LocalPlatformServices provides platformServices
    ) {
        ComposeScopeTheme(themeMode = uiState.themeMode) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(MaterialTheme.colorScheme.background),
                contentAlignment = Alignment.TopCenter
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .then(if (platformServices.isWeb) Modifier.widthIn(max = 740.dp) else Modifier)
                ) {
                    AnimatedContent(
                        targetState = currentLabId,
                        transitionSpec = {
                            if (targetState != null) {
                                (slideInHorizontally { it / 4 } + fadeIn()) togetherWith fadeOut()
                            } else {
                                fadeIn() togetherWith (slideOutHorizontally { it / 4 } + fadeOut())
                            }
                        },
                        label = "rootNav"
                    ) { activeLabId ->
                        if (activeLabId == null) {
                            HomeScreen(
                                uiState = uiState,
                                onSearchQueryChange = stateHolder::onSearchQueryChange,
                                onToggleLanguage = stateHolder::onToggleLanguage,
                                onCycleThemeMode = stateHolder::onCycleThemeMode,
                                onOpenLab = { labId -> currentLabId = labId }
                            )
                        } else {
                            val isDone = activeLabId in uiState.completedLabIds
                            val onBack = { currentLabId = null }
                            val onToggleDone = { stateHolder.onToggleLabCompleted(activeLabId) }

                            when (activeLabId) {
                                // Модуль 1
                                LabIds.MODIFIER_ORDER -> ModifierOrderScreen(isDone, onBack, onToggleDone)
                                LabIds.LAYOUT_PLAYGROUND -> LayoutPlaygroundScreen(isDone, onBack, onToggleDone)
                                LabIds.TEXT_LAB -> TextLabScreen(isDone, onBack, onToggleDone)
                                LabIds.IMAGE_ICON_LAB -> ImageIconLabScreen(isDone, onBack, onToggleDone)
                                LabIds.BUTTON_GALLERY -> ButtonGalleryScreen(isDone, onBack, onToggleDone)
                                // Модуль 2
                                LabIds.LAZY_LISTS -> LazyListsScreen(isDone, onBack, onToggleDone)
                                LabIds.INPUT_CONTROLS -> InputControlsScreen(isDone, onBack, onToggleDone)
                                LabIds.OVERLAYS -> OverlaysScreen(isDone, onBack, onToggleDone)
                                LabIds.THEME_LAB -> ThemeLabScreen(isDone, onBack, onToggleDone)
                                // Модуль 3
                                LabIds.REMEMBER_LAB -> RememberLabScreen(isDone, onBack, onToggleDone)
                                LabIds.RECOMPOSITION_LAB -> RecompositionLabScreen(isDone, onBack, onToggleDone)
                                LabIds.PHASES_LAB -> PhasesLabScreen(isDone, onBack, onToggleDone)
                                // Модуль 4
                                LabIds.SIDE_EFFECTS -> SideEffectsScreen(isDone, onBack, onToggleDone)
                                // Модуль 5
                                LabIds.ANIMATIONS_LAB -> AnimationsScreen(isDone, onBack, onToggleDone)
                                LabIds.GESTURES_LAB -> GesturesScreen(isDone, onBack, onToggleDone)
                                LabIds.CANVAS_LAB -> CanvasLabScreen(isDone, onBack, onToggleDone)
                                // Модуль 6
                                LabIds.XML_CHEATSHEET -> XmlCheatsheetScreen(isDone, onBack, onToggleDone)
                                LabIds.ANDROID_VIEW_INTEROP -> AndroidViewScreen(isDone, onBack, onToggleDone)
                                LabIds.FIX_CHALLENGES -> FixComposeScreen(isDone, onBack, onToggleDone)
                                else -> currentLabId = null
                            }
                        }
                    }
                }
            }
        }
    }
}
