package com.artspb.composescope.navigation

import kotlinx.serialization.Serializable

/**
 * Типобезопасные маршруты Navigation Compose.
 */
@Serializable
data object HomeRoute

// Модуль 1: Основы и вёрстка
@Serializable
data object ModifierOrderRoute

@Serializable
data object LayoutPlaygroundRoute

@Serializable
data object TextLabRoute

@Serializable
data object ImageIconLabRoute

@Serializable
data object ButtonGalleryRoute

// Модуль 2: Списки и Material 3
@Serializable
data object LazyListsRoute

@Serializable
data object InputControlsRoute

@Serializable
data object OverlaysRoute

@Serializable
data object ThemeLabRoute

// Модуль 3: State и рекомпозиция
@Serializable
data object RememberLabRoute

@Serializable
data object RecompositionLabRoute

@Serializable
data object PhasesLabRoute

// Модуль 4: Side-эффекты
@Serializable
data object SideEffectsRoute

// Модуль 5: Анимации, жесты и Canvas
@Serializable
data object AnimationsLabRoute

@Serializable
data object GesturesLabRoute

@Serializable
data object CanvasLabRoute

// Модуль 6: Миграция и практика
@Serializable
data object XmlCheatsheetRoute

@Serializable
data object AndroidViewInteropRoute

@Serializable
data object FixChallengesRoute
