package com.artspb.composescope.feature.module6.challenges

import androidx.compose.runtime.Immutable

@Immutable
data class ComposeChallenge(
    val id: String,
    val symptomRu: String,
    val symptomEn: String,
    val brokenCode: String,
    val fixedCode: String,
    val optionsRu: List<String>,
    val optionsEn: List<String>,
    val correctIndex: Int,
    val explanationRu: String,
    val explanationEn: String
)

object FixComposeRepository {

    val challenges: List<ComposeChallenge> = listOf(
        ComposeChallenge(
            id = "missing_remember",
            symptomRu = "При каждом нажатии счётчик остаётся равным 0 и не растёт!",
            symptomEn = "Tapping the button never increments the counter — it stays stuck at 0!",
            brokenCode = """
                @Composable
                fun BrokenCounter() {
                    var count by mutableIntStateOf(0)
                    Button(onClick = { count++ }) {
                        Text("Clicks: ${'$'}count")
                    }
                }
            """.trimIndent(),
            fixedCode = """
                @Composable
                fun FixedCounter() {
                    var count by remember { mutableIntStateOf(0) }
                    Button(onClick = { count++ }) {
                        Text("Clicks: ${'$'}count")
                    }
                }
            """.trimIndent(),
            optionsRu = listOf(
                "Обернуть mutableIntStateOf(0) в remember { ... }",
                "Заменить Button на OutlinedButton",
                "Перенести count++ внутрь SideEffect"
            ),
            optionsEn = listOf(
                "Wrap mutableIntStateOf(0) inside remember { ... }",
                "Replace Button with OutlinedButton",
                "Move count++ inside SideEffect"
            ),
            correctIndex = 0,
            explanationRu = "Без remember при каждой рекомпозиции создаётся новый mutableIntStateOf(0), мгновенно сбрасывая значение обратно в 0.",
            explanationEn = "Without remember, every recomposition recreates mutableIntStateOf(0), immediately resetting the value back to 0."
        ),
        ComposeChallenge(
            id = "clickable_before_padding",
            symptomRu = "Нажатие и ripple срабатывают даже на пустом отступе снаружи карточки!",
            symptomEn = "Taps and ripple trigger even on the empty outer margin around the card!",
            brokenCode = """
                Box(
                    modifier = Modifier
                        .clickable { onOpen() }
                        .padding(20.dp)
                        .background(Color.Blue)
                )
            """.trimIndent(),
            fixedCode = """
                Box(
                    modifier = Modifier
                        .padding(20.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.Blue)
                        .clickable { onOpen() }
                )
            """.trimIndent(),
            optionsRu = listOf(
                "Уменьшить padding до 4.dp",
                "Поставить .clickable { } ПОСЛЕ .padding(20.dp) и .clip()",
                "Обернуть Box в Column"
            ),
            optionsEn = listOf(
                "Reduce padding to 4.dp",
                "Place .clickable { } AFTER .padding(20.dp) and .clip()",
                "Wrap the Box in a Column"
            ),
            correctIndex = 1,
            explanationRu = "Модификаторы применяются сверху вниз: clickable перед padding включает весь внешний отступ в область клика.",
            explanationEn = "Modifiers run top-to-bottom: placing clickable before padding includes the outer padding in the touch target."
        ),
        ComposeChallenge(
            id = "lazy_padding_clip",
            symptomRu = "При скролле LazyColumn карточки жёстко обрезаются за 24.dp до края экрана.",
            symptomEn = "While scrolling LazyColumn, items get clipped rigidly 24.dp from the edge.",
            brokenCode = """
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                ) { items(list) { ItemRow(it) } }
            """.trimIndent(),
            fixedCode = """
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(24.dp)
                ) { items(list) { ItemRow(it) } }
            """.trimIndent(),
            optionsRu = listOf(
                "Заменить Modifier.padding(24.dp) на contentPadding = PaddingValues(24.dp)",
                "Убрать fillMaxSize()",
                "Добавить reverseLayout = true"
            ),
            optionsEn = listOf(
                "Replace Modifier.padding(24.dp) with contentPadding = PaddingValues(24.dp)",
                "Remove fillMaxSize()",
                "Add reverseLayout = true"
            ),
            correctIndex = 0,
            explanationRu = "Modifier.padding сжимает сам viewport списка, а contentPadding добавляет отступ контенту без обрезки при скролле.",
            explanationEn = "Modifier.padding shrinks the viewport itself, whereas contentPadding pads inner content without clipping on scroll."
        ),
        ComposeChallenge(
            id = "lazy_missing_key",
            symptomRu = "Добавление 1 нового сообщения в начало LazyColumn перерисовывает ВСЕ строки!",
            symptomEn = "Prepending 1 new message to LazyColumn forces EVERY row to recompose!",
            brokenCode = """
                LazyColumn {
                    items(messages) { msg ->
                        MessageRow(msg)
                    }
                }
            """.trimIndent(),
            fixedCode = """
                LazyColumn {
                    items(messages, key = { it.id }) { msg ->
                        MessageRow(msg)
                    }
                }
            """.trimIndent(),
            optionsRu = listOf(
                "Заменить LazyColumn на Column",
                "Передать стабильный key = { it.id } в items(...)",
                "Добавить Modifier.fillMaxWidth() каждой строке"
            ),
            optionsEn = listOf(
                "Replace LazyColumn with Column",
                "Provide a stable key = { it.id } to items(...)",
                "Add Modifier.fillMaxWidth() to each row"
            ),
            correctIndex = 1,
            explanationRu = "Без key Compose связывает элементы с их позицией в списке. Уникальный id позволяет переиспользовать неизменившиеся строки.",
            explanationEn = "Without key, Compose tracks rows by index. A stable id lets Compose reuse unchanged rows with zero extra recompositions."
        ),
        ComposeChallenge(
            id = "side_effect_in_body",
            symptomRu = "Сетевой запрос analytics.logOpen() вызывается десятки раз при любом клике на экране!",
            symptomEn = "analytics.logOpen() fires dozens of times on every unrelated UI interaction!",
            brokenCode = """
                @Composable
                fun ProfileScreen(userId: String) {
                    analytics.logOpen(userId)
                    ProfileContent(userId)
                }
            """.trimIndent(),
            fixedCode = """
                @Composable
                fun ProfileScreen(userId: String) {
                    LaunchedEffect(userId) {
                        analytics.logOpen(userId)
                    }
                    ProfileContent(userId)
                }
            """.trimIndent(),
            optionsRu = listOf(
                "Вынести вызов в LaunchedEffect(userId) { ... }",
                "Поставить вызов после ProfileContent(userId)",
                "Обернуть в rememberSaveable"
            ),
            optionsEn = listOf(
                "Move the call inside LaunchedEffect(userId) { ... }",
                "Move the call after ProfileContent(userId)",
                "Wrap it in rememberSaveable"
            ),
            correctIndex = 0,
            explanationRu = "Тело Composable может выполняться многократно на рекомпозициях. LaunchedEffect(userId) гарантирует запуск 1 раз на вход и при смене ключа.",
            explanationEn = "A Composable body can re-run arbitrarily often. LaunchedEffect(userId) runs once on enter and only re-runs if userId changes."
        ),
        ComposeChallenge(
            id = "offset_phase_perf",
            symptomRu = "Плавная анимация смещения X вызывает 60 рекомпозиций в секунду!",
            symptomEn = "A smooth horizontal slide animation triggers 60 recompositions per second!",
            brokenCode = """
                val x by infiniteAnim.animateFloat(...)
                Box(modifier = Modifier.offset(x = x.dp))
            """.trimIndent(),
            fixedCode = """
                val xState = infiniteAnim.animateFloat(...)
                Box(
                    modifier = Modifier.graphicsLayer {
                        translationX = xState.value.dp.toPx()
                    }
                )
            """.trimIndent(),
            optionsRu = listOf(
                "Уменьшить длительность анимации",
                "Читать State внутри Modifier.graphicsLayer { translationX = ... } (или offset { })",
                "Использовать rememberUpdatedState"
            ),
            optionsEn = listOf(
                "Shorten the animation duration",
                "Read State inside Modifier.graphicsLayer { translationX = ... } (or offset { })",
                "Use rememberUpdatedState"
            ),
            correctIndex = 1,
            explanationRu = "Чтение State в лямбде graphicsLayer откладывает его до фазы Drawing, полностью пропуская Composition и Layout!",
            explanationEn = "Deferring state reads into graphicsLayer skips both Composition and Layout phases, updating only on the GPU draw pass!"
        )
    )
}
