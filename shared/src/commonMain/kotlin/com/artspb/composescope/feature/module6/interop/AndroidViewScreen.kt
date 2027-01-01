package com.artspb.composescope.feature.module6.interop

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.platform.LocalPlatformServices
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import com.artspb.composescope.core.util.formatDecimal
import kotlin.math.roundToInt

@Composable
fun AndroidViewScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m6 = strings.m6
    val platform = LocalPlatformServices.current
    var state by remember { mutableStateOf(AndroidViewState()) }
    var factoryCalls by remember(state.widget) { mutableIntStateOf(0) }
    var updateCalls by remember(state.widget) { mutableIntStateOf(0) }

    val liveCode = remember(state) { AndroidViewCodeGen.generate(state) }

    LabScaffold(
        title = m6.interopTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = AndroidViewState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m6.interopTheory,
        trySteps = m6.interopTrySteps,
        previewContent = {
            PreviewStageBox(
                height = 225.dp,
                badge = state.widget.label
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 20.dp, start = 8.dp, end = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Счётчики вызовов factory (всегда 1!) vs update (растёт при каждом изменении State)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        InteropCounterPill(m6.interopFactoryCount(factoryCalls), Color(0xFF0D9488))
                        InteropCounterPill(m6.interopUpdateCount(updateCalls), Color(0xFF2563EB))
                    }

                    platform.AndroidViewInteropStage(
                        state = state,
                        onStateChange = { state = it },
                        onFactoryCall = { factoryCalls++ },
                        onUpdateCall = { updateCalls++ }
                    )
                }
            }
        },
        controlsContent = {
            ControlSectionCard(title = m6.interopWidgetTitle) {
                ChipSelectorGroup(
                    label = m6.interopWidgetTitle,
                    options = InteropWidgetOption.entries,
                    selected = state.widget,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(widget = it) }
                )

                when (state.widget) {
                    InteropWidgetOption.SEEK_BAR -> {
                        LabeledSlider(
                            label = m6.interopComposeSliderLabel,
                            valueText = "${state.progress}%",
                            value = state.progress.toFloat(),
                            onValueChange = { state = state.copy(progress = it.roundToInt()) },
                            valueRange = 0f..100f
                        )
                    }

                    InteropWidgetOption.RATING_BAR -> {
                        LabeledSlider(
                            label = m6.interopComposeSliderLabel,
                            valueText = "★ ${formatDecimal(state.rating, 1)}",
                            value = state.rating,
                            onValueChange = { state = state.copy(rating = (it * 2).roundToInt() / 2f) },
                            valueRange = 0f..5f,
                            steps = 9
                        )
                    }

                    InteropWidgetOption.HTML_TEXT_VIEW -> {
                        LabeledSwitch(
                            label = m6.interopHtmlBoldToggle,
                            checked = state.highlightHtml,
                            onCheckedChange = { state = state.copy(highlightHtml = it) }
                        )
                    }
                }
            }
        }
    )
}

@Composable
private fun InteropCounterPill(text: String, color: Color) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = color.copy(alpha = 0.14f)
    ) {
        Text(
            text = text,
            fontFamily = FontFamily.Monospace,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Bold,
            color = color,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}
