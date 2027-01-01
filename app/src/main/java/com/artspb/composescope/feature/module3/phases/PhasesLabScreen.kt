package com.artspb.composescope.feature.module3.phases

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.State
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.CounterRef
import com.artspb.composescope.core.ui.components.InsightBanner
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@Composable
fun PhasesLabScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m3 = strings.m3
    var state by remember { mutableStateOf(PhasesLabState()) }
    var resetEpoch by remember { mutableIntStateOf(0) }
    val manualOffsetDp = remember { mutableFloatStateOf(0f) }

    val infiniteTransition = rememberInfiniteTransition(label = "phaseAnim")
    val animatedOffsetDp = infiniteTransition.animateFloat(
        initialValue = -80f,
        targetValue = 80f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1600, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "offsetAnim"
    )

    val offsetState: State<Float> = if (state.autoAnimate) animatedOffsetDp else manualOffsetDp

    // Независимые ссылки счётчиков фаз (не вызывают рекомпозицию самого двигаемого узла)
    val compRef = remember(state.mode, resetEpoch) { CounterRef(0) }
    val layoutRef = remember(state.mode, resetEpoch) { CounterRef(0) }
    val drawRef = remember(state.mode, resetEpoch) { CounterRef(0) }

    val liveCode = remember(state.mode) { PhasesLabCodeGen.generate(state.mode) }
    val insight = when (state.mode) {
        ComposePhaseMode.COMPOSITION -> m3.phaseInsightComposition
        ComposePhaseMode.LAYOUT -> m3.phaseInsightLayout
        ComposePhaseMode.DRAW -> m3.phaseInsightDraw
    }

    LabScaffold(
        title = m3.phaseTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = {
            state = PhasesLabState()
            manualOffsetDp.floatValue = 0f
            resetEpoch++
        },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m3.phaseTheory,
        trySteps = m3.phaseTrySteps,
        previewContent = {
            PreviewStageBox(
                height = 235.dp,
                badge = state.mode.label
            ) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.SpaceBetween,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Дашборд 3 фаз обновляется с небольшой частотой и изолирован от тестируемого блока
                    PhaseMetricsRow(
                        compRef = compRef,
                        layoutRef = layoutRef,
                        drawRef = drawRef,
                        compLabel = m3.phaseCompositionLabel,
                        layoutLabel = m3.phaseLayoutLabel,
                        drawLabel = m3.phaseDrawLabel
                    )

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        key(state.mode, resetEpoch) {
                            when (state.mode) {
                                ComposePhaseMode.COMPOSITION -> CompositionPhaseBox(
                                    offsetDp = offsetState.value,
                                    compRef = compRef,
                                    layoutRef = layoutRef,
                                    drawRef = drawRef
                                )
                                ComposePhaseMode.LAYOUT -> LayoutPhaseBox(
                                    offsetDpProvider = { offsetState.value },
                                    compRef = compRef,
                                    layoutRef = layoutRef,
                                    drawRef = drawRef
                                )
                                ComposePhaseMode.DRAW -> DrawPhaseBox(
                                    offsetDpProvider = { offsetState.value },
                                    compRef = compRef,
                                    layoutRef = layoutRef,
                                    drawRef = drawRef
                                )
                            }
                        }
                    }
                }
            }
        },
        controlsContent = {
            InsightBanner(text = insight)

            ControlSectionCard(title = m3.phaseModeTitle) {
                ChipSelectorGroup(
                    label = m3.phaseModeTitle,
                    options = ComposePhaseMode.entries,
                    selected = state.mode,
                    labelProvider = { it.label },
                    onSelect = { state = state.copy(mode = it) }
                )

                LabeledSwitch(
                    label = m3.phaseAutoAnimate,
                    checked = state.autoAnimate,
                    onCheckedChange = { state = state.copy(autoAnimate = it) }
                )

                if (!state.autoAnimate) {
                    LabeledSlider(
                        label = m3.phaseOffsetSlider,
                        valueText = "${manualOffsetDp.floatValue.roundToInt()}.dp",
                        value = manualOffsetDp.floatValue,
                        onValueChange = { manualOffsetDp.floatValue = it },
                        valueRange = -90f..90f
                    )
                }
            }
        }
    )
}

@Composable
private fun PhaseMetricsRow(
    compRef: CounterRef,
    layoutRef: CounterRef,
    drawRef: CounterRef,
    compLabel: String,
    layoutLabel: String,
    drawLabel: String
) {
    var comp by remember(compRef) { mutableIntStateOf(0) }
    var layout by remember(layoutRef) { mutableIntStateOf(0) }
    var draw by remember(drawRef) { mutableIntStateOf(0) }

    LaunchedEffect(compRef, layoutRef, drawRef) {
        while (true) {
            comp = compRef.value
            layout = layoutRef.value
            draw = drawRef.value
            delay(80)
        }
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 22.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        PhaseCounterPill(compLabel, comp, Modifier.weight(1f))
        PhaseCounterPill(layoutLabel, layout, Modifier.weight(1f))
        PhaseCounterPill(drawLabel, draw, Modifier.weight(1f))
    }
}

@Composable
private fun PhaseCounterPill(label: String, count: Int, modifier: Modifier = Modifier) {
    val active = count > 2
    val color = if (active) Color(0xFFDC2626) else Color(0xFF0D9488)

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = color.copy(alpha = 0.13f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.45f))
    ) {
        Column(
            modifier = Modifier.padding(vertical = 6.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1
            )
            Text(
                text = count.toString(),
                fontFamily = FontFamily.Monospace,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = color
            )
        }
    }
}

@Composable
private fun CompositionPhaseBox(
    offsetDp: Float,
    compRef: CounterRef,
    layoutRef: CounterRef,
    drawRef: CounterRef
) {
    SideEffect { compRef.value++ }
    Box(
        modifier = Modifier
            .offset(x = offsetDp.dp)
            .countLayout(layoutRef)
            .drawWithContent {
                drawRef.value++
                drawContent()
            }
            .size(64.dp)
            .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text("Box", color = MaterialTheme.colorScheme.onPrimary, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun LayoutPhaseBox(
    offsetDpProvider: () -> Float,
    compRef: CounterRef,
    layoutRef: CounterRef,
    drawRef: CounterRef
) {
    val density = LocalDensity.current
    SideEffect { compRef.value++ }
    Box(
        modifier = Modifier
            .layout { measurable, constraints ->
                layoutRef.value++
                val placeable = measurable.measure(constraints)
                val xPx = with(density) { offsetDpProvider().dp.roundToPx() }
                layout(placeable.width, placeable.height) {
                    placeable.place(IntOffset(xPx, 0))
                }
            }
            .drawWithContent {
                drawRef.value++
                drawContent()
            }
            .size(64.dp)
            .background(MaterialTheme.colorScheme.secondary, RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text("Box", color = MaterialTheme.colorScheme.onSecondary, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun DrawPhaseBox(
    offsetDpProvider: () -> Float,
    compRef: CounterRef,
    layoutRef: CounterRef,
    drawRef: CounterRef
) {
    val density = LocalDensity.current
    SideEffect { compRef.value++ }
    Box(
        modifier = Modifier
            .countLayout(layoutRef)
            .graphicsLayer {
                translationX = with(density) { offsetDpProvider().dp.toPx() }
            }
            .drawWithContent {
                drawRef.value++
                drawContent()
            }
            .size(64.dp)
            .background(Color(0xFF0D9488), RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        Text("Box", color = Color.White, fontWeight = FontWeight.Bold)
    }
}

private fun Modifier.countLayout(ref: CounterRef): Modifier = this.layout { measurable, constraints ->
    ref.value++
    val placeable = measurable.measure(constraints)
    layout(placeable.width, placeable.height) {
        placeable.place(0, 0)
    }
}
