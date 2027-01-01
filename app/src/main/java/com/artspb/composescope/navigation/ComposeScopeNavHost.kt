package com.artspb.composescope.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.artspb.composescope.domain.model.LabIds
import com.artspb.composescope.feature.home.AppUiState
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

@Composable
fun ComposeScopeNavHost(
    uiState: AppUiState,
    onSearchQueryChange: (String) -> Unit,
    onToggleLanguage: () -> Unit,
    onCycleThemeMode: () -> Unit,
    onToggleLabCompleted: (String) -> Unit,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = HomeRoute,
        enterTransition = {
            slideIntoContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.Start,
                animationSpec = tween(260)
            ) + fadeIn(tween(220))
        },
        exitTransition = {
            fadeOut(tween(180))
        },
        popEnterTransition = {
            fadeIn(tween(220))
        },
        popExitTransition = {
            slideOutOfContainer(
                towards = AnimatedContentTransitionScope.SlideDirection.End,
                animationSpec = tween(240)
            ) + fadeOut(tween(180))
        }
    ) {
        composable<HomeRoute> {
            HomeScreen(
                uiState = uiState,
                onSearchQueryChange = onSearchQueryChange,
                onToggleLanguage = onToggleLanguage,
                onCycleThemeMode = onCycleThemeMode,
                onOpenLab = { labId ->
                    val destination: Any? = when (labId) {
                        LabIds.MODIFIER_ORDER -> ModifierOrderRoute
                        LabIds.LAYOUT_PLAYGROUND -> LayoutPlaygroundRoute
                        LabIds.TEXT_LAB -> TextLabRoute
                        LabIds.IMAGE_ICON_LAB -> ImageIconLabRoute
                        LabIds.BUTTON_GALLERY -> ButtonGalleryRoute
                        LabIds.LAZY_LISTS -> LazyListsRoute
                        LabIds.INPUT_CONTROLS -> InputControlsRoute
                        LabIds.OVERLAYS -> OverlaysRoute
                        LabIds.THEME_LAB -> ThemeLabRoute
                        LabIds.REMEMBER_LAB -> RememberLabRoute
                        LabIds.RECOMPOSITION_LAB -> RecompositionLabRoute
                        LabIds.PHASES_LAB -> PhasesLabRoute
                        LabIds.SIDE_EFFECTS -> SideEffectsRoute
                        LabIds.ANIMATIONS_LAB -> AnimationsLabRoute
                        LabIds.GESTURES_LAB -> GesturesLabRoute
                        LabIds.CANVAS_LAB -> CanvasLabRoute
                        LabIds.XML_CHEATSHEET -> XmlCheatsheetRoute
                        LabIds.ANDROID_VIEW_INTEROP -> AndroidViewInteropRoute
                        LabIds.FIX_CHALLENGES -> FixChallengesRoute
                        else -> null
                    }
                    if (destination != null) {
                        navController.navigate(destination) {
                            launchSingleTop = true
                        }
                    }
                }
            )
        }

        // Модуль 1
        composable<ModifierOrderRoute> {
            ModifierOrderScreen(
                isCompleted = LabIds.MODIFIER_ORDER in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.MODIFIER_ORDER) }
            )
        }
        composable<LayoutPlaygroundRoute> {
            LayoutPlaygroundScreen(
                isCompleted = LabIds.LAYOUT_PLAYGROUND in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.LAYOUT_PLAYGROUND) }
            )
        }
        composable<TextLabRoute> {
            TextLabScreen(
                isCompleted = LabIds.TEXT_LAB in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.TEXT_LAB) }
            )
        }
        composable<ImageIconLabRoute> {
            ImageIconLabScreen(
                isCompleted = LabIds.IMAGE_ICON_LAB in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.IMAGE_ICON_LAB) }
            )
        }
        composable<ButtonGalleryRoute> {
            ButtonGalleryScreen(
                isCompleted = LabIds.BUTTON_GALLERY in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.BUTTON_GALLERY) }
            )
        }

        // Модуль 2
        composable<LazyListsRoute> {
            LazyListsScreen(
                isCompleted = LabIds.LAZY_LISTS in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.LAZY_LISTS) }
            )
        }
        composable<InputControlsRoute> {
            InputControlsScreen(
                isCompleted = LabIds.INPUT_CONTROLS in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.INPUT_CONTROLS) }
            )
        }
        composable<OverlaysRoute> {
            OverlaysScreen(
                isCompleted = LabIds.OVERLAYS in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.OVERLAYS) }
            )
        }
        composable<ThemeLabRoute> {
            ThemeLabScreen(
                isCompleted = LabIds.THEME_LAB in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.THEME_LAB) }
            )
        }

        // Модуль 3
        composable<RememberLabRoute> {
            RememberLabScreen(
                isCompleted = LabIds.REMEMBER_LAB in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.REMEMBER_LAB) }
            )
        }
        composable<RecompositionLabRoute> {
            RecompositionLabScreen(
                isCompleted = LabIds.RECOMPOSITION_LAB in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.RECOMPOSITION_LAB) }
            )
        }
        composable<PhasesLabRoute> {
            PhasesLabScreen(
                isCompleted = LabIds.PHASES_LAB in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.PHASES_LAB) }
            )
        }

        // Модуль 4
        composable<SideEffectsRoute> {
            SideEffectsScreen(
                isCompleted = LabIds.SIDE_EFFECTS in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.SIDE_EFFECTS) }
            )
        }

        // Модуль 5
        composable<AnimationsLabRoute> {
            AnimationsScreen(
                isCompleted = LabIds.ANIMATIONS_LAB in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.ANIMATIONS_LAB) }
            )
        }
        composable<GesturesLabRoute> {
            GesturesScreen(
                isCompleted = LabIds.GESTURES_LAB in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.GESTURES_LAB) }
            )
        }
        composable<CanvasLabRoute> {
            CanvasLabScreen(
                isCompleted = LabIds.CANVAS_LAB in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.CANVAS_LAB) }
            )
        }

        // Модуль 6
        composable<XmlCheatsheetRoute> {
            XmlCheatsheetScreen(
                isCompleted = LabIds.XML_CHEATSHEET in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.XML_CHEATSHEET) }
            )
        }
        composable<AndroidViewInteropRoute> {
            AndroidViewScreen(
                isCompleted = LabIds.ANDROID_VIEW_INTEROP in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.ANDROID_VIEW_INTEROP) }
            )
        }
        composable<FixChallengesRoute> {
            FixComposeScreen(
                isCompleted = LabIds.FIX_CHALLENGES in uiState.completedLabIds,
                onBack = { navController.popBackStack() },
                onToggleCompleted = { onToggleLabCompleted(LabIds.FIX_CHALLENGES) }
            )
        }
    }
}
