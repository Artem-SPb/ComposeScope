package com.artspb.composescope.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.CompareArrows
import androidx.compose.material.icons.automirrored.rounded.Input
import androidx.compose.material.icons.automirrored.rounded.ViewList
import androidx.compose.material.icons.automirrored.rounded.ViewQuilt
import androidx.compose.material.icons.rounded.Animation
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.Layers
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Save
import androidx.compose.material.icons.rounded.SmartButton
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.TextFields
import androidx.compose.material.icons.rounded.Timeline
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.Widgets
import com.artspb.composescope.domain.model.LabIds
import com.artspb.composescope.domain.model.LabModule
import com.artspb.composescope.domain.model.LabTopic

/**
 * Единый каталог всех 6 модулей ComposeScope.
 * В v0.1 MVP полностью открыт Модуль 1, остальные видны как дорожная карта v0.2 и v1.0.
 */
object CatalogRepository {

    val modules: List<LabModule> = listOf(
        LabModule(
            number = 1,
            titleRu = "Основы и вёрстка",
            titleEn = "Basics & Layout",
            descriptionRu = "Порядок Modifier'ов, контейнеры, типографика, изображения и кнопки Material 3.",
            descriptionEn = "Modifier chaining order, layout containers, typography, images, and Material 3 buttons.",
            topics = listOf(
                LabTopic(
                    id = LabIds.MODIFIER_ORDER,
                    titleRu = "Modifier Order Lab",
                    titleEn = "Modifier Order Lab",
                    subtitleRu = "Переставляй padding, background, clip, border, size и clickable",
                    subtitleEn = "Reorder padding, background, clip, border, size & clickable",
                    keywords = listOf("modifier", "padding", "background", "clip", "border", "size", "clickable", "ripple", "порядок"),
                    icon = Icons.Rounded.Layers,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.LAYOUT_PLAYGROUND,
                    titleRu = "Column / Row / Box",
                    titleEn = "Column / Row / Box",
                    subtitleRu = "Arrangement, Alignment, weight, matchParentSize и визуальные оси",
                    subtitleEn = "Arrangement, Alignment, weight, matchParentSize & visual axes",
                    keywords = listOf("column", "row", "box", "arrangement", "alignment", "weight", "axis", "spacedBy", "оси", "вёрстка"),
                    icon = Icons.AutoMirrored.Rounded.ViewQuilt,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.TEXT_LAB,
                    titleRu = "Text Lab",
                    titleEn = "Text Lab",
                    subtitleRu = "Типографика, maxLines, TextOverflow, lineHeight и AnnotatedString",
                    subtitleEn = "Typography, maxLines, TextOverflow, lineHeight & AnnotatedString",
                    keywords = listOf("text", "font", "typography", "ellipsis", "overflow", "maxLines", "annotatedString", "текст", "шрифт"),
                    icon = Icons.Rounded.TextFields,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.IMAGE_ICON_LAB,
                    titleRu = "Image & Icon Lab",
                    titleEn = "Image & Icon Lab",
                    subtitleRu = "Все 7 режимов ContentScale, clip, ColorFilter и Material Icons",
                    subtitleEn = "All 7 ContentScale modes, clip, ColorFilter & Material Icons",
                    keywords = listOf("image", "icon", "contentScale", "crop", "fit", "fillBounds", "tint", "clip", "картинка", "иконка"),
                    icon = Icons.Rounded.Image,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.BUTTON_GALLERY,
                    titleRu = "Button Gallery",
                    titleEn = "Button Gallery",
                    subtitleRu = "Filled, Tonal, Elevated, Outlined, Text, IconButton и FAB",
                    subtitleEn = "Filled, Tonal, Elevated, Outlined, Text, IconButton & FAB",
                    keywords = listOf("button", "fab", "tonal", "outlined", "elevated", "iconButton", "shape", "кнопки", "material3"),
                    icon = Icons.Rounded.SmartButton,
                    isAvailable = true
                )
            )
        ),
        LabModule(
            number = 2,
            titleRu = "Списки и Material 3",
            titleEn = "Lists & Material 3",
            descriptionRu = "Lazy-списки, контролы ввода, Scaffold/BottomSheet/Dialog и Theme Lab.",
            descriptionEn = "Lazy lists, input controls, Scaffold/BottomSheet/Dialog, and Theme Lab.",
            targetVersion = "v0.2",
            topics = listOf(
                LabTopic(
                    id = "m2_lazy_lists",
                    titleRu = "LazyColumn / Row / Grid",
                    titleEn = "LazyColumn / Row / Grid",
                    subtitleRu = "contentPadding vs padding, раскладка сеткой",
                    subtitleEn = "contentPadding vs padding, grid layouts",
                    keywords = listOf("lazy", "list", "grid", "contentPadding"),
                    icon = Icons.AutoMirrored.Rounded.ViewList,
                    isAvailable = false,
                    targetVersion = "v0.2"
                ),
                LabTopic(
                    id = "m2_inputs",
                    titleRu = "Контролы ввода",
                    titleEn = "Input Controls",
                    subtitleRu = "TextField, Switch, Slider, FilterChip",
                    subtitleEn = "TextField, Switch, Slider, FilterChip",
                    keywords = listOf("textField", "switch", "slider", "chip"),
                    icon = Icons.AutoMirrored.Rounded.Input,
                    isAvailable = false,
                    targetVersion = "v0.2"
                ),
                LabTopic(
                    id = "m2_overlays",
                    titleRu = "Scaffold, Sheet, Dialog",
                    titleEn = "Scaffold, Sheet, Dialog",
                    subtitleRu = "ModalBottomSheet, AlertDialog и Snackbar",
                    subtitleEn = "ModalBottomSheet, AlertDialog & Snackbar",
                    keywords = listOf("scaffold", "bottomSheet", "dialog", "snackbar"),
                    icon = Icons.Rounded.Widgets,
                    isAvailable = false,
                    targetVersion = "v0.2"
                ),
                LabTopic(
                    id = "m2_theme",
                    titleRu = "Material 3 Theme Lab",
                    titleEn = "Material 3 Theme Lab",
                    subtitleRu = "ColorScheme, Shapes и fontScale вживую",
                    subtitleEn = "Live ColorScheme, Shapes & fontScale",
                    keywords = listOf("theme", "colorScheme", "shapes", "fontScale"),
                    icon = Icons.Rounded.Palette,
                    isAvailable = false,
                    targetVersion = "v0.2"
                )
            )
        ),
        LabModule(
            number = 3,
            titleRu = "State и рекомпозиция",
            titleEn = "State & Recomposition",
            descriptionRu = "remember vs rememberSaveable, визуализатор рекомпозиций и 3 фазы Compose.",
            descriptionEn = "remember vs rememberSaveable, recomposition visualizer, and the 3 phases of Compose.",
            targetVersion = "v0.2",
            topics = listOf(
                LabTopic(
                    id = "m3_remember",
                    titleRu = "remember vs rememberSaveable",
                    titleEn = "remember vs rememberSaveable",
                    subtitleRu = "Симулятор поворота экрана и сохранение состояния",
                    subtitleEn = "Screen rotation simulator & state preservation",
                    keywords = listOf("state", "remember", "rememberSaveable", "rotation"),
                    icon = Icons.Rounded.Save,
                    isAvailable = false,
                    targetVersion = "v0.2"
                ),
                LabTopic(
                    id = "m3_recomposition",
                    titleRu = "Recomposition Visualizer",
                    titleEn = "Recomposition Visualizer",
                    subtitleRu = "Мигающие рамки, счётчики, key в LazyColumn и derivedStateOf",
                    subtitleEn = "Flashing bounds, counters, LazyColumn keys & derivedStateOf",
                    keywords = listOf("recomposition", "derivedStateOf", "key", "performance"),
                    icon = Icons.Rounded.Refresh,
                    isAvailable = false,
                    targetVersion = "v0.2"
                ),
                LabTopic(
                    id = "m3_phases",
                    titleRu = "3 фазы Compose",
                    titleEn = "3 Phases of Compose",
                    subtitleRu = "offset(dp) vs offset { } и graphicsLayer { }",
                    subtitleEn = "offset(dp) vs offset { } & graphicsLayer { }",
                    keywords = listOf("phases", "offset", "graphicsLayer", "layout", "draw"),
                    icon = Icons.Rounded.Speed,
                    isAvailable = false,
                    targetVersion = "v0.2"
                )
            )
        ),
        LabModule(
            number = 4,
            titleRu = "Side-эффекты",
            titleEn = "Side-Effects",
            descriptionRu = "Живая лента событий для LaunchedEffect, DisposableEffect, SideEffect и корутин.",
            descriptionEn = "Live event timeline for LaunchedEffect, DisposableEffect, SideEffect, and coroutines.",
            targetVersion = "v0.2",
            topics = listOf(
                LabTopic(
                    id = "m4_timeline",
                    titleRu = "Side-Effects Live Timeline",
                    titleEn = "Side-Effects Live Timeline",
                    subtitleRu = "Жизненный цикл эффектов и onDispose в реальном времени",
                    subtitleEn = "Real-time effect lifecycle & onDispose events",
                    keywords = listOf("launchedEffect", "disposableEffect", "sideEffect", "coroutine"),
                    icon = Icons.Rounded.Timeline,
                    isAvailable = false,
                    targetVersion = "v0.2"
                )
            )
        ),
        LabModule(
            number = 5,
            titleRu = "Анимации, жесты и Canvas",
            titleEn = "Animations, Gestures & Canvas",
            descriptionRu = "Spring vs Tween, AnimatedVisibility, pointerInput и рисование на Canvas.",
            descriptionEn = "Spring vs Tween, AnimatedVisibility, pointerInput, and custom Canvas drawing.",
            targetVersion = "v1.0",
            topics = listOf(
                LabTopic(
                    id = "m5_animations",
                    titleRu = "Animations Lab",
                    titleEn = "Animations Lab",
                    subtitleRu = "animate*AsState (Spring vs Tween), AnimatedVisibility/Content",
                    subtitleEn = "animate*AsState (Spring vs Tween), AnimatedVisibility/Content",
                    keywords = listOf("animation", "spring", "tween", "animatedVisibility"),
                    icon = Icons.Rounded.Animation,
                    isAvailable = false,
                    targetVersion = "v1.0"
                ),
                LabTopic(
                    id = "m5_gestures",
                    titleRu = "Gestures Lab",
                    titleEn = "Gestures Lab",
                    subtitleRu = "pointerInput, draggable и визуализация касаний",
                    subtitleEn = "pointerInput, draggable & touch visualization",
                    keywords = listOf("gestures", "pointerInput", "draggable", "touch"),
                    icon = Icons.Rounded.TouchApp,
                    isAvailable = false,
                    targetVersion = "v1.0"
                ),
                LabTopic(
                    id = "m5_canvas",
                    titleRu = "Canvas Lab",
                    titleEn = "Canvas Lab",
                    subtitleRu = "Координаты, Path, Brush и кастомная графика",
                    subtitleEn = "Coordinates, Path, Brush & custom graphics",
                    keywords = listOf("canvas", "draw", "path", "brush"),
                    icon = Icons.Rounded.Draw,
                    isAvailable = false,
                    targetVersion = "v1.0"
                )
            )
        ),
        LabModule(
            number = 6,
            titleRu = "Миграция и практика",
            titleEn = "Migration & Practice",
            descriptionRu = "Шпаргалка XML → Compose, AndroidView interop и челленджи «Почини Compose».",
            descriptionEn = "XML → Compose cheatsheet, AndroidView interop, and 'Fix Compose' challenges.",
            targetVersion = "v1.0",
            topics = listOf(
                LabTopic(
                    id = "m6_cheatsheet",
                    titleRu = "XML → Compose шпаргалка",
                    titleEn = "XML → Compose Cheatsheet",
                    subtitleRu = "Интерактивное сравнение с мгновенным поиском",
                    subtitleEn = "Interactive side-by-side guide with instant search",
                    keywords = listOf("xml", "migration", "view", "cheatsheet"),
                    icon = Icons.AutoMirrored.Rounded.CompareArrows,
                    isAvailable = false,
                    targetVersion = "v1.0"
                ),
                LabTopic(
                    id = "m6_interop",
                    titleRu = "AndroidView Interop",
                    titleEn = "AndroidView Interop",
                    subtitleRu = "Встраивание классических View внутрь Compose",
                    subtitleEn = "Embedding classic Android Views inside Compose",
                    keywords = listOf("androidView", "interop", "legacy"),
                    icon = Icons.Rounded.GridView,
                    isAvailable = false,
                    targetVersion = "v1.0"
                ),
                LabTopic(
                    id = "m6_challenges",
                    titleRu = "Челленджи «Почини Compose»",
                    titleEn = "'Fix Compose' Challenges",
                    subtitleRu = "Найди и исправь типичные баги Compose на практике",
                    subtitleEn = "Spot and fix common Compose pitfalls hands-on",
                    keywords = listOf("challenge", "quiz", "fix", "practice"),
                    icon = Icons.Rounded.Build,
                    isAvailable = false,
                    targetVersion = "v1.0"
                )
            )
        )
    )

    val availableTopicIds: Set<String> = modules
        .flatMap { it.topics }
        .filter { it.isAvailable }
        .map { it.id }
        .toSet()
}
