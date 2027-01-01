package com.artspb.composescope.feature.module2.inputs

import androidx.compose.runtime.Immutable
import java.util.Locale

enum class InputWidgetType(val label: String) {
    TEXT_FIELD("TextField"),
    SWITCH_CHECKBOX("Switch & Checkbox"),
    SLIDER("Slider"),
    CHIPS("FilterChip")
}

enum class TextFieldStyle(val label: String, val composable: String) {
    OUTLINED("Outlined", "OutlinedTextField"),
    FILLED("Filled", "TextField")
}

@Immutable
data class InputControlsState(
    val widget: InputWidgetType = InputWidgetType.TEXT_FIELD,
    val enabled: Boolean = true,
    // TextField
    val textValue: String = "artspb",
    val fieldStyle: TextFieldStyle = TextFieldStyle.OUTLINED,
    val isError: Boolean = false,
    val singleLine: Boolean = true,
    val showIcons: Boolean = true,
    val passwordMode: Boolean = false,
    // Switch & Checkbox
    val switchChecked: Boolean = true,
    val checkboxChecked: Boolean = false,
    // Slider
    val sliderValue: Float = 0.6f,
    val rangeMode: Boolean = false,
    val rangeStart: Float = 0.25f,
    val rangeEnd: Float = 0.75f,
    val sliderSteps: Int = 0,
    // Chips
    val selectedChips: Set<String> = setOf("Compose", "Material 3")
)

object InputControlsCodeGen {

    fun generate(state: InputControlsState): String = when (state.widget) {
        InputWidgetType.TEXT_FIELD -> buildString {
            appendLine("var text by remember { mutableStateOf(\"${state.textValue}\") }")
            appendLine("${state.fieldStyle.composable}(")
            appendLine("    value = text,")
            appendLine("    onValueChange = { text = it },")
            appendLine("    label = { Text(\"Username\") },")
            if (!state.enabled) appendLine("    enabled = false,")
            if (state.isError) {
                appendLine("    isError = true,")
                appendLine("    supportingText = { Text(\"At least 4 characters\") },")
            }
            if (state.singleLine) appendLine("    singleLine = true,")
            if (state.showIcons) {
                appendLine("    leadingIcon = { Icon(Icons.Rounded.Person, null) },")
            }
            if (state.passwordMode) {
                appendLine("    visualTransformation = PasswordVisualTransformation(),")
            }
            append(")")
        }

        InputWidgetType.SWITCH_CHECKBOX -> buildString {
            appendLine("var enabled by remember { mutableStateOf(${state.switchChecked}) }")
            appendLine("var accepted by remember { mutableStateOf(${state.checkboxChecked}) }")
            appendLine("")
            appendLine("Switch(")
            appendLine("    checked = enabled,")
            appendLine("    onCheckedChange = { enabled = it },")
            if (!state.enabled) appendLine("    enabled = false")
            appendLine(")")
            appendLine("Checkbox(")
            appendLine("    checked = accepted,")
            appendLine("    onCheckedChange = { accepted = it },")
            if (!state.enabled) appendLine("    enabled = false")
            append(")")
        }

        InputWidgetType.SLIDER -> if (state.rangeMode) {
            buildString {
                val s = String.format(Locale.US, "%.2f", state.rangeStart)
                val e = String.format(Locale.US, "%.2f", state.rangeEnd)
                appendLine("var range by remember { mutableStateOf(${s}f..${e}f) }")
                appendLine("RangeSlider(")
                appendLine("    value = range,")
                appendLine("    onValueChange = { range = it },")
                if (state.sliderSteps > 0) appendLine("    steps = ${state.sliderSteps},")
                if (!state.enabled) appendLine("    enabled = false,")
                append(")")
            }
        } else {
            buildString {
                val v = String.format(Locale.US, "%.2f", state.sliderValue)
                appendLine("var progress by remember { mutableFloatStateOf(${v}f) }")
                appendLine("Slider(")
                appendLine("    value = progress,")
                appendLine("    onValueChange = { progress = it },")
                if (state.sliderSteps > 0) appendLine("    steps = ${state.sliderSteps},")
                if (!state.enabled) appendLine("    enabled = false,")
                append(")")
            }
        }

        InputWidgetType.CHIPS -> buildString {
            val selectedLiteral = state.selectedChips.joinToString(", ") { "\"$it\"" }
            appendLine("var selected by remember { mutableStateOf(setOf($selectedLiteral)) }")
            appendLine("FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {")
            appendLine("    topics.forEach { topic ->")
            appendLine("        FilterChip(")
            appendLine("            selected = topic in selected,")
            appendLine("            onClick = { selected = if (topic in selected) selected - topic else selected + topic },")
            if (!state.enabled) appendLine("            enabled = false,")
            appendLine("            label = { Text(topic) }")
            appendLine("        )")
            appendLine("    }")
            append("}")
        }
    }
}
