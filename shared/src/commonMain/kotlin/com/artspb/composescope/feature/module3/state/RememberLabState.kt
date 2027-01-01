package com.artspb.composescope.feature.module3.state

import androidx.compose.runtime.Immutable

@Immutable
data class RememberLabSummary(
    val rotationsCount: Int = 0,
    val rememberCount: Int = 0,
    val saveableCount: Int = 0
)

object RememberLabCodeGen {

    fun generate(rotationsCount: Int): String = buildString {
        appendLine("@Composable")
        appendLine("fun CounterComparison() {")
        appendLine("    // ❌ Сбрасывается при повороте экрана / пересоздании Activity")
        appendLine("    var tempCount by remember { mutableIntStateOf(0) }")
        appendLine("")
        appendLine("    // ✅ Сохраняется в Bundle и переживает повороты (поворотов: $rotationsCount)")
        appendLine("    var savedCount by rememberSaveable { mutableIntStateOf(0) }")
        appendLine("    var savedNote by rememberSaveable { mutableStateOf(\"\") }")
        appendLine("")
        appendLine("    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {")
        appendLine("        CounterCard(\"remember\", tempCount) { tempCount++ }")
        appendLine("        CounterCard(\"rememberSaveable\", savedCount) { savedCount++ }")
        appendLine("    }")
        append("}")
    }
}
