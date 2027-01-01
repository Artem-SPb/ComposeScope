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
            topics = listOf(
                LabTopic(
                    id = LabIds.LAZY_LISTS,
                    titleRu = "LazyColumn / Row / Grid",
                    titleEn = "LazyColumn / Row / Grid",
                    subtitleRu = "contentPadding vs padding, раскладка сеткой и скролл",
                    subtitleEn = "contentPadding vs padding, grid layouts & scroll",
                    keywords = listOf("lazy", "lazyColumn", "lazyRow", "grid", "contentPadding", "padding", "список", "сетка"),
                    icon = Icons.AutoMirrored.Rounded.ViewList,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.INPUT_CONTROLS,
                    titleRu = "Контролы ввода",
                    titleEn = "Input Controls",
                    subtitleRu = "TextField, Switch, Checkbox, Slider и FilterChip",
                    subtitleEn = "TextField, Switch, Checkbox, Slider & FilterChip",
                    keywords = listOf("textField", "outlinedTextField", "switch", "checkbox", "slider", "chip", "input", "ввод", "форма"),
                    icon = Icons.AutoMirrored.Rounded.Input,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.OVERLAYS,
                    titleRu = "Scaffold, Sheet, Dialog",
                    titleEn = "Scaffold, Sheet, Dialog",
                    subtitleRu = "Слоты Scaffold, ModalBottomSheet, AlertDialog и Snackbar",
                    subtitleEn = "Scaffold slots, ModalBottomSheet, AlertDialog & Snackbar",
                    keywords = listOf("scaffold", "bottomSheet", "dialog", "snackbar", "topAppBar", "fab", "диалог", "шторка"),
                    icon = Icons.Rounded.Widgets,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.THEME_LAB,
                    titleRu = "Material 3 Theme Lab",
                    titleEn = "Material 3 Theme Lab",
                    subtitleRu = "ColorScheme, Shapes и fontScale вживую",
                    subtitleEn = "Live ColorScheme, Shapes & fontScale",
                    keywords = listOf("theme", "colorScheme", "shapes", "fontScale", "material3", "тема", "шрифт"),
                    icon = Icons.Rounded.Palette,
                    isAvailable = true
                )
            )
        ),
        LabModule(
            number = 3,
            titleRu = "State и рекомпозиция",
            titleEn = "State & Recomposition",
            descriptionRu = "remember vs rememberSaveable, визуализатор рекомпозиций и 3 фазы Compose.",
            descriptionEn = "remember vs rememberSaveable, recomposition visualizer, and the 3 phases of Compose.",
            topics = listOf(
                LabTopic(
                    id = LabIds.REMEMBER_LAB,
                    titleRu = "remember vs rememberSaveable",
                    titleEn = "remember vs rememberSaveable",
                    subtitleRu = "Симулятор поворота экрана и сохранение состояния",
                    subtitleEn = "Screen rotation simulator & state preservation",
                    keywords = listOf("state", "remember", "rememberSaveable", "rotation", "поворот", "состояние"),
                    icon = Icons.Rounded.Save,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.RECOMPOSITION_LAB,
                    titleRu = "Recomposition Visualizer",
                    titleEn = "Recomposition Visualizer",
                    subtitleRu = "Мигающие рамки, счётчики, key в LazyColumn и derivedStateOf",
                    subtitleEn = "Flashing bounds, counters, LazyColumn keys & derivedStateOf",
                    keywords = listOf("recomposition", "derivedStateOf", "key", "performance", "рекомпозиция", "производительность"),
                    icon = Icons.Rounded.Refresh,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.PHASES_LAB,
                    titleRu = "3 фазы Compose",
                    titleEn = "3 Phases of Compose",
                    subtitleRu = "offset(dp) vs offset { } и graphicsLayer { }",
                    subtitleEn = "offset(dp) vs offset { } & graphicsLayer { }",
                    keywords = listOf("phases", "offset", "graphicsLayer", "layout", "draw", "composition", "фазы"),
                    icon = Icons.Rounded.Speed,
                    isAvailable = true
                )
            )
        ),
        LabModule(
            number = 4,
            titleRu = "Side-эффекты",
            titleEn = "Side-Effects",
            descriptionRu = "Живая лента событий для LaunchedEffect, DisposableEffect, SideEffect и корутин.",
            descriptionEn = "Live event timeline for LaunchedEffect, DisposableEffect, SideEffect, and coroutines.",
            topics = listOf(
                LabTopic(
                    id = LabIds.SIDE_EFFECTS,
                    titleRu = "Side-Effects Live Timeline",
                    titleEn = "Side-Effects Live Timeline",
                    subtitleRu = "Жизненный цикл эффектов и onDispose в реальном времени",
                    subtitleEn = "Real-time effect lifecycle & onDispose events",
                    keywords = listOf("launchedEffect", "disposableEffect", "onDispose", "sideEffect", "coroutine", "эффекты"),
                    icon = Icons.Rounded.Timeline,
                    isAvailable = true
                )
            )
        ),
        LabModule(
            number = 5,
            titleRu = "Анимации, жесты и Canvas",
            titleEn = "Animations, Gestures & Canvas",
            descriptionRu = "Spring vs Tween, AnimatedVisibility, pointerInput и рисование на Canvas.",
            descriptionEn = "Spring vs Tween, AnimatedVisibility, pointerInput, and custom Canvas drawing.",
            topics = listOf(
                LabTopic(
                    id = LabIds.ANIMATIONS_LAB,
                    titleRu = "Animations Lab",
                    titleEn = "Animations Lab",
                    subtitleRu = "animate*AsState (Spring vs Tween), AnimatedVisibility/Content",
                    subtitleEn = "animate*AsState (Spring vs Tween), AnimatedVisibility/Content",
                    keywords = listOf("animation", "spring", "tween", "animatedVisibility", "animatedContent", "easing", "анимация"),
                    icon = Icons.Rounded.Animation,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.GESTURES_LAB,
                    titleRu = "Gestures Lab",
                    titleEn = "Gestures Lab",
                    subtitleRu = "pointerInput, detectTapGestures, draggable и координаты касаний",
                    subtitleEn = "pointerInput, detectTapGestures, draggable & touch coordinates",
                    keywords = listOf("gestures", "pointerInput", "draggable", "tap", "longPress", "drag", "жесты"),
                    icon = Icons.Rounded.TouchApp,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.CANVAS_LAB,
                    titleRu = "Canvas Lab",
                    titleEn = "Canvas Lab",
                    subtitleRu = "Координаты (0,0), Arc, Path/Bezier, Brush и Stroke",
                    subtitleEn = "Coordinates (0,0), Arc, Path/Bezier, Brush & Stroke",
                    keywords = listOf("canvas", "draw", "path", "brush", "arc", "bezier", "графика"),
                    icon = Icons.Rounded.Draw,
                    isAvailable = true
                )
            )
        ),
        LabModule(
            number = 6,
            titleRu = "Миграция и практика",
            titleEn = "Migration & Practice",
            descriptionRu = "Шпаргалка XML → Compose, AndroidView interop и челленджи «Почини Compose».",
            descriptionEn = "XML → Compose cheatsheet, AndroidView interop, and 'Fix Compose' challenges.",
            topics = listOf(
                LabTopic(
                    id = LabIds.XML_CHEATSHEET,
                    titleRu = "XML → Compose шпаргалка",
                    titleEn = "XML → Compose Cheatsheet",
                    subtitleRu = "Интерактивное сравнение с мгновенным поиском и превью",
                    subtitleEn = "Interactive side-by-side guide with search & live preview",
                    keywords = listOf("xml", "migration", "view", "cheatsheet", "linearLayout", "recyclerView", "шпаргалка", "миграция"),
                    icon = Icons.AutoMirrored.Rounded.CompareArrows,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.ANDROID_VIEW_INTEROP,
                    titleRu = "AndroidView Interop",
                    titleEn = "AndroidView Interop",
                    subtitleRu = "SeekBar, RatingBar и HTML TextView внутри Compose (factory vs update)",
                    subtitleEn = "SeekBar, RatingBar & HTML TextView inside Compose (factory vs update)",
                    keywords = listOf("androidView", "interop", "legacy", "seekBar", "ratingBar", "view"),
                    icon = Icons.Rounded.GridView,
                    isAvailable = true
                ),
                LabTopic(
                    id = LabIds.FIX_CHALLENGES,
                    titleRu = "Челленджи «Почини Compose»",
                    titleEn = "'Fix Compose' Challenges",
                    subtitleRu = "6 реальных багов Jetpack Compose — найди и исправь на практике",
                    subtitleEn = "6 real Jetpack Compose bugs — spot and fix them hands-on",
                    keywords = listOf("challenge", "quiz", "fix", "practice", "bug", "челлендж", "практика"),
                    icon = Icons.Rounded.Build,
                    isAvailable = true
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
