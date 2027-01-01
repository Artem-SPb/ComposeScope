package com.artspb.composescope.feature.module2.inputs

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Clear
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Checkbox
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RangeSlider
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import java.util.Locale
import kotlin.math.roundToInt

private val DemoChipTopics = listOf("Compose", "Material 3", "State", "Canvas", "Kotlin")

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun InputControlsScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m2 = strings.m2
    var state by remember { mutableStateOf(InputControlsState()) }
    val liveCode = remember(state) { InputControlsCodeGen.generate(state) }

    LabScaffold(
        title = m2.inputTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = InputControlsState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m2.inputTheory,
        trySteps = m2.inputTrySteps,
        previewContent = {
            val badge = when (state.widget) {
                InputWidgetType.TEXT_FIELD -> state.fieldStyle.composable
                InputWidgetType.SWITCH_CHECKBOX -> "Switch=${state.switchChecked} · Check=${state.checkboxChecked}"
                InputWidgetType.SLIDER -> if (state.rangeMode) {
                    "${(state.rangeStart * 100).roundToInt()}%..${(state.rangeEnd * 100).roundToInt()}%"
                } else {
                    "${(state.sliderValue * 100).roundToInt()}%"
                }
                InputWidgetType.CHIPS -> "${state.selectedChips.size}/${DemoChipTopics.size}"
            }

            PreviewStageBox(height = 205.dp, badge = badge) {
                when (state.widget) {
                    InputWidgetType.TEXT_FIELD -> {
                        val visual = if (state.passwordMode) {
                            PasswordVisualTransformation()
                        } else {
                            VisualTransformation.None
                        }
                        val leading: (@Composable () -> Unit)? = if (state.showIcons) {
                            { Icon(Icons.Rounded.Person, contentDescription = null) }
                        } else null
                        val trailing: (@Composable () -> Unit)? = if (state.showIcons && state.textValue.isNotEmpty()) {
                            {
                                IconButton(onClick = { state = state.copy(textValue = "") }) {
                                    Icon(Icons.Rounded.Clear, contentDescription = null)
                                }
                            }
                        } else null
                        val supporting: @Composable () -> Unit = {
                            Text(if (state.isError) m2.inputFieldErrorMsg else m2.inputFieldHelperMsg)
                        }

                        if (state.fieldStyle == TextFieldStyle.OUTLINED) {
                            OutlinedTextField(
                                value = state.textValue,
                                onValueChange = { state = state.copy(textValue = it) },
                                label = { Text(m2.inputFieldLabel) },
                                enabled = state.enabled,
                                isError = state.isError,
                                singleLine = state.singleLine,
                                leadingIcon = leading,
                                trailingIcon = trailing,
                                supportingText = supporting,
                                visualTransformation = visual,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp)
                            )
                        } else {
                            TextField(
                                value = state.textValue,
                                onValueChange = { state = state.copy(textValue = it) },
                                label = { Text(m2.inputFieldLabel) },
                                enabled = state.enabled,
                                isError = state.isError,
                                singleLine = state.singleLine,
                                leadingIcon = leading,
                                trailingIcon = trailing,
                                supportingText = supporting,
                                visualTransformation = visual,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 8.dp)
                            )
                        }
                    }

                    InputWidgetType.SWITCH_CHECKBOX -> {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(m2.inputSwitchLabel, style = MaterialTheme.typography.bodyMedium)
                                Switch(
                                    checked = state.switchChecked,
                                    onCheckedChange = { state = state.copy(switchChecked = it) },
                                    enabled = state.enabled
                                )
                            }
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = state.checkboxChecked,
                                    onCheckedChange = { state = state.copy(checkboxChecked = it) },
                                    enabled = state.enabled
                                )
                                Spacer(Modifier.width(8.dp))
                                Text(m2.inputCheckboxLabel, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                    }

                    InputWidgetType.SLIDER -> {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            if (state.rangeMode) {
                                Text(
                                    text = "${String.format(Locale.US, "%.2f", state.rangeStart)} .. ${String.format(Locale.US, "%.2f", state.rangeEnd)}",
                                    style = MaterialTheme.typography.titleMedium
                                )
                                RangeSlider(
                                    value = state.rangeStart..state.rangeEnd,
                                    onValueChange = { r ->
                                        state = state.copy(rangeStart = r.start, rangeEnd = r.endInclusive)
                                    },
                                    steps = state.sliderSteps,
                                    enabled = state.enabled
                                )
                            } else {
                                Text(
                                    text = String.format(Locale.US, "%.2f", state.sliderValue),
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Slider(
                                    value = state.sliderValue,
                                    onValueChange = { state = state.copy(sliderValue = it) },
                                    steps = state.sliderSteps,
                                    enabled = state.enabled
                                )
                            }
                        }
                    }

                    InputWidgetType.CHIPS -> {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = m2.inputChipsPrompt,
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                DemoChipTopics.forEach { topic ->
                                    val selected = topic in state.selectedChips
                                    FilterChip(
                                        selected = selected,
                                        enabled = state.enabled,
                                        onClick = {
                                            val updated = if (selected) {
                                                state.selectedChips - topic
                                            } else {
                                                state.selectedChips + topic
                                            }
                                            state = state.copy(selectedChips = updated)
                                        },
                                        label = { Text(topic) },
                                        leadingIcon = if (selected) {
                                            { Icon(Icons.Rounded.Check, null, Modifier.size(16.dp)) }
                                        } else null
                                    )
                                }
                            }
                        }
                    }
                }
            }
        },
        controlsContent = {
            ControlSectionCard(title = m2.inputWidgetType) {
                ChipSelectorGroup(
                    label = m2.inputWidgetType,
                    options = InputWidgetType.entries,
                    selected = state.widget,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(widget = it) }
                )
                LabeledSwitch(
                    label = m2.inputEnabled,
                    checked = state.enabled,
                    onCheckedChange = { state = state.copy(enabled = it) }
                )
            }

            when (state.widget) {
                InputWidgetType.TEXT_FIELD -> {
                    ControlSectionCard(title = m2.inputFieldStyle) {
                        ChipSelectorGroup(
                            label = m2.inputFieldStyle,
                            options = TextFieldStyle.entries,
                            selected = state.fieldStyle,
                            labelProvider = { it.label },
                            onSelect = { state = state.copy(fieldStyle = it) }
                        )
                        LabeledSwitch(
                            label = m2.inputShowError,
                            checked = state.isError,
                            onCheckedChange = { state = state.copy(isError = it) }
                        )
                        LabeledSwitch(
                            label = m2.inputSingleLine,
                            checked = state.singleLine,
                            onCheckedChange = { state = state.copy(singleLine = it) }
                        )
                        LabeledSwitch(
                            label = m2.inputShowIcons,
                            checked = state.showIcons,
                            onCheckedChange = { state = state.copy(showIcons = it) }
                        )
                        LabeledSwitch(
                            label = m2.inputPasswordMode,
                            checked = state.passwordMode,
                            onCheckedChange = { state = state.copy(passwordMode = it) }
                        )
                    }
                }

                InputWidgetType.SLIDER -> {
                    ControlSectionCard(title = "Slider Options") {
                        LabeledSwitch(
                            label = m2.inputRangeMode,
                            checked = state.rangeMode,
                            onCheckedChange = { state = state.copy(rangeMode = it) }
                        )
                        LabeledSlider(
                            label = m2.inputSliderSteps,
                            valueText = state.sliderSteps.toString(),
                            value = state.sliderSteps.toFloat(),
                            onValueChange = { state = state.copy(sliderSteps = it.roundToInt()) },
                            valueRange = 0f..9f,
                            steps = 8
                        )
                    }
                }

                else -> Unit
            }
        }
    )
}
