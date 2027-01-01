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
    }
}
