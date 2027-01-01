package com.artspb.composescope.core.i18n

import androidx.compose.runtime.Immutable

@Immutable
data class Module5Strings(
    // 5.1 Animations Lab
    val animTitle: String,
    val animTheory: String,
    val animTrySteps: List<String>,
    val animModeTitle: String,
    val animModeRace: String,
    val animModeVisibility: String,
    val animRunToggle: String,
    val animSpringDamping: String,
    val animSpringStiffness: String,
    val animTweenDuration: String,
    val animTweenEasing: String,
    val animToggleCard: String,
    val animUseFade: String,
    val animUseSlide: String,
    val animUseScale: String,
    val animCounterLabel: String,
    val animIncrement: String,
    val animDecrement: String,

    // 5.2 Gestures Lab
    val gestTitle: String,
    val gestTheory: String,
    val gestTrySteps: List<String>,
    val gestModeTitle: String,
    val gestModeTap: String,
    val gestModeDrag: String,
    val gestTapPrompt: String,
    val gestDragPrompt: String,
    val gestSpringReturn: String,
    val gestLockHorizontal: String,
    val gestResetPos: String,
    val gestLastGesture: (String) -> String,
    val gestCounters: (tap: Int, doubleTap: Int, longPress: Int) -> String,

    // 5.3 Canvas Lab
    val canvasTitle: String,
    val canvasTheory: String,
    val canvasTrySteps: List<String>,
    val canvasModeTitle: String,
    val canvasShowAxes: String,
    val canvasStrokeOnly: String,
    val canvasStrokeWidth: String,
    val canvasSweepAngle: String,
    val canvasWaveAmplitude: String,
    val canvasBrushType: String
)

@Immutable
data class Module6Strings(
    // 6.1 XML -> Compose Cheatsheet
    val xmlTitle: String,
    val xmlTheory: String,
    val xmlTrySteps: List<String>,
    val xmlSearchPlaceholder: String,
    val xmlCategoryAll: String,
    val xmlCategoryLayout: String,
    val xmlCategoryWidgets: String,
    val xmlCategoryLists: String,
    val xmlCategoryStyling: String,
    val xmlOldLabel: String,
    val xmlNewLabel: String,
    val xmlNoMatches: String,

    // 6.2 AndroidView Interop
    val interopTitle: String,
    val interopTheory: String,
    val interopTrySteps: List<String>,
    val interopWidgetTitle: String,
    val interopComposeSliderLabel: String,
    val interopFactoryCount: (Int) -> String,
    val interopUpdateCount: (Int) -> String,
    val interopSyncHint: String,
    val interopHtmlBoldToggle: String,

    // 6.3 Fix Compose Challenges
    val chalTitle: String,
    val chalTheory: String,
    val chalTrySteps: List<String>,
    val chalProgressBadge: (solved: Int, total: Int) -> String,
    val chalQuestionOf: (current: Int, total: Int) -> String,
    val chalChooseFix: String,
    val chalCorrectTitle: String,
    val chalWrongTitle: String,
    val chalNextButton: String,
    val chalPrevButton: String,
    val chalAllSolvedBanner: String,
    val chalBrokenCodeLabel: String,
    val chalFixedCodeLabel: String
)

val Module5StringsRu = Module5Strings(
    animTitle = "Animations Lab",
    animTheory = "В Compose анимации декларативны: ты меняешь целевое состояние, а Compose сам интерполирует кадры. spring() использует физику пружины (прерывания ощущаются естественно), а tween() движется строго по заданному времени и кривой Easing.",
    animTrySteps = listOf(
        "В режиме «Spring vs Tween» нажми «Запустить гонку» — сравни плавный отскок Spring и линейность Tween.",
        "Поставь HighBouncy + StiffnessLow и понажимай кнопку быстро несколько раз — посмотри, как пружина мягко перехватывает импульс.",
        "Переключись на «Visibility & Content» и комбинируй fade, slide и scale + пощёлкай счётчик AnimatedContent."
    ),
    animModeTitle = "Режим лаборатории",
    animModeRace = "Spring vs Tween",
    animModeVisibility = "Visibility & Content",
    animRunToggle = "Запустить / Переключить",
    animSpringDamping = "Spring: DampingRatio (отскок)",
    animSpringStiffness = "Spring: Stiffness (жёсткость)",
    animTweenDuration = "Tween: длительность",
    animTweenEasing = "Tween: кривая Easing",
    animToggleCard = "Показать / Скрыть карточку",
    animUseFade = "fadeIn / fadeOut",
    animUseSlide = "slideInVertically",
    animUseScale = "scaleIn / scaleOut",
    animCounterLabel = "AnimatedContent счётчик",
    animIncrement = "+1",
    animDecrement = "-1",

    gestTitle = "Gestures Lab",
    gestTheory = "Modifier.pointerInput даёт полный контроль над касаниями на уровне корутин: detectTapGestures ловит тапы, двойные тапы и долгие нажатия с точными координатами, а detectDragGestures / draggable позволяют таскать элементы по экрану.",
    gestTrySteps = listOf(
        "В режиме «Tap» сделай одиночный тап, двойной тап и долгое нажатие в разных углах сцены — следи за координатами (x, y).",
        "Переключись на «Drag» и потаскай карточку по сцене, затем отпусти её с включённым пружинным возвратом.",
        "Включи «Только ось X (draggable)» и проверь, как движение блокируется по горизонтали."
    ),
    gestModeTitle = "Режим жестов",
    gestModeTap = "Tap / Double / Long",
    gestModeDrag = "Drag / Draggable",
    gestTapPrompt = "Тапни, тапни дважды или удерживай здесь",
    gestDragPrompt = "Тяни меня!",
    gestSpringReturn = "Пружинный возврат в центр",
    gestLockHorizontal = "Только ось X (Horizontal draggable)",
    gestResetPos = "Вернуть в центр",
    gestLastGesture = { g -> "Жест: $g" },
    gestCounters = { t, d, l -> "Tap: $t · Double: $d · Long: $l" },

    canvasTitle = "Canvas Lab",
    canvasTheory = "Compose Canvas рисует напрямую через DrawScope с началом координат (0, 0) в левом верхнем углу: ось X идёт вправо, ось Y — вниз. Углы для drawArc отсчитываются по часовой стрелке от 3 часов (0°).",
    canvasTrySteps = listOf(
        "Оставь включёнными оси координат — сразу видно, где (0,0) и куда растут X и Y.",
        "Выбери режим Arc (дуга) и покрути sweepAngle — так делают кастомные круговые прогресс-бары!",
        "Переключись на Path (волна) и Gradients, попробуй Stroke вместо Fill и толщину линии."
    ),
    canvasModeTitle = "Что рисуем на Canvas",
    canvasShowAxes = "Показать оси координат (0,0 → X, Y)",
    canvasStrokeOnly = "Только контур (Stroke вместо Fill)",
    canvasStrokeWidth = "Толщина линии (strokeWidth)",
    canvasSweepAngle = "Угол дуги (sweepAngle)",
    canvasWaveAmplitude = "Амплитуда волны (Path)",
    canvasBrushType = "Тип градиента (Brush)"
)

val Module5StringsEn = Module5Strings(
    animTitle = "Animations Lab",
    animTheory = "Compose animations are declarative: you update target state and Compose interpolates smoothly. spring() simulates real physics (making mid-flight interruptions feel natural), while tween() runs for a fixed duration along an Easing curve.",
    animTrySteps = listOf(
        "In 'Spring vs Tween', tap 'Trigger / Toggle' to race a physics spring against a duration-based tween.",
        "Set HighBouncy + StiffnessLow and tap rapidly — notice how spring preserves velocity cleanly.",
        "Switch to 'Visibility & Content' to combine fade, slide, and scale, and step through AnimatedContent."
    ),
    animModeTitle = "Lab Mode",
    animModeRace = "Spring vs Tween",
    animModeVisibility = "Visibility & Content",
    animRunToggle = "Trigger / Toggle",
    animSpringDamping = "Spring: DampingRatio (bounce)",
    animSpringStiffness = "Spring: Stiffness",
    animTweenDuration = "Tween: duration",
    animTweenEasing = "Tween: Easing curve",
    animToggleCard = "Show / Hide card",
    animUseFade = "fadeIn / fadeOut",
    animUseSlide = "slideInVertically",
    animUseScale = "scaleIn / scaleOut",
    animCounterLabel = "AnimatedContent counter",
    animIncrement = "+1",
    animDecrement = "-1",

    gestTitle = "Gestures Lab",
    gestTheory = "Modifier.pointerInput provides coroutine-based gesture detection: detectTapGestures captures taps, double taps, and long presses with exact coordinates, while detectDragGestures / draggable enable smooth dragging.",
    gestTrySteps = listOf(
        "In 'Tap' mode, try single tap, double tap, and long press around the stage to see exact (x, y) coordinates.",
        "Switch to 'Drag' mode, drag the card around, and release it with Spring Return enabled.",
        "Enable 'Horizontal only (draggable)' to constrain dragging along the X axis."
    ),
    gestModeTitle = "Gesture Mode",
    gestModeTap = "Tap / Double / Long",
    gestModeDrag = "Drag / Draggable",
    gestTapPrompt = "Tap, double-tap, or long-press anywhere",
    gestDragPrompt = "Drag me!",
    gestSpringReturn = "Spring return to center",
    gestLockHorizontal = "Horizontal only (draggable)",
    gestResetPos = "Reset to center",
    gestLastGesture = { g -> "Gesture: $g" },
    gestCounters = { t, d, l -> "Tap: $t · Double: $d · Long: $l" },

    canvasTitle = "Canvas Lab",
    canvasTheory = "Compose Canvas draws directly inside DrawScope with origin (0, 0) at the top-left: X grows right, Y grows down. Angles in drawArc move clockwise starting from 3 o'clock (0°).",
    canvasTrySteps = listOf(
        "Keep coordinate axes on to anchor where (0,0), X, and Y sit.",
        "Pick Arc mode and sweep the angle — that's how custom circular progress rings are built!",
        "Try Path (Bezier wave) and Brush gradients, and toggle Stroke vs Fill."
    ),
    canvasModeTitle = "Canvas Drawing Mode",
    canvasShowAxes = "Show coordinate axes (0,0 → X, Y)",
    canvasStrokeOnly = "Stroke only (instead of Fill)",
    canvasStrokeWidth = "Stroke width",
    canvasSweepAngle = "Arc sweepAngle",
    canvasWaveAmplitude = "Wave amplitude (Path)",
    canvasBrushType = "Gradient Brush"
)

val Module6StringsRu = Module6Strings(
    xmlTitle = "XML → Compose шпаргалка",
    xmlTheory = "При переходе с классического View/XML на Compose многие привычные вещи называются иначе и строятся через композицию, а не наследование. Выбери любой привычный XML-паттерн, чтобы сразу увидеть живой аналог и код.",
    xmlTrySteps = listOf(
        "Введи в поиск знакомый XML-тег (например: RecyclerView, margin, GONE или ShapeDrawable).",
        "Нажми на карточку — сверху оживёт интерактивный Compose-пример, а внизу сравнение XML и Compose.",
        "Перейди во вкладку «Код», чтобы скопировать чистый Compose-аналог себе в проект."
    ),
    xmlSearchPlaceholder = "Поиск: LinearLayout, margin, GONE, RecyclerView...",
    xmlCategoryAll = "Все",
    xmlCategoryLayout = "Вёрстка",
    xmlCategoryWidgets = "Виджеты",
    xmlCategoryLists = "Списки",
    xmlCategoryStyling = "Стили",
    xmlOldLabel = "Было в XML",
    xmlNewLabel = "Стало в Compose",
    xmlNoMatches = "Ничего не найдено — попробуй другой XML-тег",

    interopTitle = "AndroidView Interop",
    interopTheory = "Для плавной миграции можно встраивать классические Android View внутрь Compose с помощью AndroidView(factory, update). Важно: factory создаёт View всего 1 раз, а update вызывается при каждом изменении Compose-состояния!",
    interopTrySteps = listOf(
        "Подвигай классический SeekBar на сцене и посмотри, как синхронно обновляется Compose-прогресс (и наоборот!).",
        "Обрати внимание на счётчики: factory остаётся = 1, а update растёт на каждое обновление состояния.",
        "Попробуй RatingBar и HTML TextView (HtmlCompat) — классические кейсы реального interop."
    ),
    interopWidgetTitle = "Классический Android View",
    interopComposeSliderLabel = "Управление из Compose State",
    interopFactoryCount = { n -> "factory: $n" },
    interopUpdateCount = { n -> "update: $n" },
    interopSyncHint = "Двусторонняя синхронизация View ↔ Compose State",
    interopHtmlBoldToggle = "Подсветить HTML-теги <b> / <i>",

    chalTitle = "Челленджи «Почини Compose»",
    chalTheory = "Лучший способ закрепить теорию — найти реальный баг в коде! Впереди 6 типичных ошибок из боевых Compose-проектов. Прочитай симптом, изучи сломанный фрагмент и выбери правильное исправление.",
    chalTrySteps = listOf(
        "Перейди во вкладку «Настройки» — сверху виден сломанный код и описание проблемы.",
        "Выбери один из 3 вариантов исправления и сразу получи разбор, почему он правильный (или нет).",
        "Реши все 6 задач, чтобы увидеть 6/6 и забрать чистые фиксы во вкладке «Код»!"
    ),
    chalProgressBadge = { s, t -> "Решено: $s / $t" },
    chalQuestionOf = { c, t -> "Задача $c из $t" },
    chalChooseFix = "Выбери правильное исправление:",
    chalCorrectTitle = "Верно! Баг исправлен 🎉",
    chalWrongTitle = "Не совсем — попробуй другой вариант",
    chalNextButton = "Следующая →",
    chalPrevButton = "← Назад",
    chalAllSolvedBanner = "Все 6 челленджей пройдены! Ты отлично разбираешься в ловушках Compose!",
    chalBrokenCodeLabel = "Сломанный код (найди баг)",
    chalFixedCodeLabel = "Исправленный код"
)

val Module6StringsEn = Module6Strings(
    xmlTitle = "XML → Compose Cheatsheet",
    xmlTheory = "Migrating from classic Android Views/XML to Compose shifts UI from inheritance and XML attributes to composition and modifiers. Pick any familiar XML pattern to see its live Compose counterpart and code.",
    xmlTrySteps = listOf(
        "Search for a familiar XML tag (e.g., RecyclerView, margin, GONE, or ShapeDrawable).",
        "Select a card to preview the live Compose widget on stage and compare XML vs Compose side by side.",
        "Open the Code tab to copy the idiomatic Compose snippet right away."
    ),
    xmlSearchPlaceholder = "Search: LinearLayout, margin, GONE, RecyclerView...",
    xmlCategoryAll = "All",
    xmlCategoryLayout = "Layout",
    xmlCategoryWidgets = "Widgets",
    xmlCategoryLists = "Lists",
    xmlCategoryStyling = "Styling",
    xmlOldLabel = "Classic XML",
    xmlNewLabel = "Jetpack Compose",
    xmlNoMatches = "No matching XML patterns — try another keyword",

    interopTitle = "AndroidView Interop",
    interopTheory = "For gradual migration, embed any classic Android View inside Compose via AndroidView(factory, update). Key rule: factory instantiates the View only once, while update runs whenever Compose state changes!",
    interopTrySteps = listOf(
        "Drag the classic SeekBar on stage and watch Compose state sync back (and drag the Compose slider to update the View!).",
        "Watch the badges: factory stays at 1 while update increments on every state change.",
        "Try RatingBar and HTML TextView (HtmlCompat) — real-world interop examples."
    ),
    interopWidgetTitle = "Classic Android View",
    interopComposeSliderLabel = "Drive from Compose State",
    interopFactoryCount = { n -> "factory: $n" },
    interopUpdateCount = { n -> "update: $n" },
    interopSyncHint = "Two-way sync: View ↔ Compose State",
    interopHtmlBoldToggle = "Highlight HTML <b> / <i> tags",

    chalTitle = "'Fix Compose' Challenges",
    chalTheory = "The fastest way to lock in Compose intuition is debugging real pitfalls! Solve 6 common bugs from production Compose apps: read the symptom, inspect the broken snippet, and pick the right fix.",
    chalTrySteps = listOf(
        "Switch to Settings — the broken snippet is pinned above with the bug symptom.",
        "Pick one of the 3 fixes to get instant feedback and an explanation of why it works.",
        "Solve all 6 challenges and inspect every clean fix in the Code tab!"
    ),
    chalProgressBadge = { s, t -> "Solved: $s / $t" },
    chalQuestionOf = { c, t -> "Challenge $c of $t" },
    chalChooseFix = "Choose the right fix:",
    chalCorrectTitle = "Correct! Bug fixed 🎉",
    chalWrongTitle = "Not quite — try another option",
    chalNextButton = "Next →",
    chalPrevButton = "← Prev",
    chalAllSolvedBanner = "All 6 challenges solved! You have sharp Compose debugging instincts!",
    chalBrokenCodeLabel = "Broken Code (spot the bug)",
    chalFixedCodeLabel = "Fixed Code"
)
