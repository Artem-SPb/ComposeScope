package com.artspb.composescope.feature.module3.phases

import androidx.compose.runtime.Immutable

enum class ComposePhaseMode(val label: String) {
    COMPOSITION("offset(dp)"),
    LAYOUT("offset { IntOffset }"),
    DRAW("graphicsLayer { }")
}

@Immutable
data class PhasesLabState(
    val mode: ComposePhaseMode = ComposePhaseMode.COMPOSITION,
    val autoAnimate: Boolean = true
)

object PhasesLabCodeGen {

    fun generate(mode: ComposePhaseMode): String = when (mode) {
        ComposePhaseMode.COMPOSITION -> """
            // ❌ Чтение offsetX в Composition: на каждый пиксель запускаются Composition + Layout + Draw
            Box(
                modifier = Modifier
                    .offset(x = offsetX.dp)
                    .size(64.dp)
            )
        """.trimIndent()

        ComposePhaseMode.LAYOUT -> """
            // ⚡ Лямбда-версия откладывает чтение до Layout: фаза Composition пропускается!
            Box(
                modifier = Modifier
                    .offset { IntOffset(offsetX.roundToInt(), 0) }
                    .size(64.dp)
            )
        """.trimIndent()

        ComposePhaseMode.DRAW -> """
            // 🚀 graphicsLayer читает State только в Draw (GPU): пропускаются и Composition, и Layout!
            Box(
                modifier = Modifier
                    .graphicsLayer { translationX = offsetX }
                    .size(64.dp)
            )
        """.trimIndent()
    }
}
