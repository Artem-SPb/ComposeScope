package com.artspb.composescope.feature.module5.gestures

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.VectorConverter
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun GesturesScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m5 = strings.m5
    var state by remember { mutableStateOf(GesturesState()) }
    val liveCode = remember(state) { GesturesCodeGen.generate(state) }

    // Tap state
    var tapCount by remember { mutableIntStateOf(0) }
    var doubleTapCount by remember { mutableIntStateOf(0) }
    var longPressCount by remember { mutableIntStateOf(0) }
    var lastGesture by remember { mutableStateOf("—") }
    var lastTapPoint by remember { mutableStateOf<Offset?>(null) }
    var lastTapColor by remember { mutableStateOf(Color(0xFF1D4ED8)) }
    val rippleProgress = remember { Animatable(1f) }

    // Drag state
    val dragOffset = remember { Animatable(Offset.Zero, Offset.VectorConverter) }
    val scope = rememberCoroutineScope()

    fun triggerRipple(pos: Offset, color: Color) {
        lastTapPoint = pos
        lastTapColor = color
        scope.launch {
            rippleProgress.snapTo(0f)
            rippleProgress.animateTo(1f, tween(500))
        }
    }

    LabScaffold(
        title = m5.gestTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = {
            state = GesturesState()
            tapCount = 0
            doubleTapCount = 0
            longPressCount = 0
            lastGesture = "—"
            lastTapPoint = null
            scope.launch { dragOffset.animateTo(Offset.Zero, spring()) }
        },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m5.gestTheory,
        trySteps = m5.gestTrySteps,
        previewContent = {
            val badge = if (state.mode == GestureLabMode.TAP) {
                m5.gestLastGesture(lastGesture)
            } else {
                "dx=${dragOffset.value.x.roundToInt()} · dy=${dragOffset.value.y.roundToInt()}"
            }

            PreviewStageBox(height = 235.dp, badge = badge) {
                if (state.mode == GestureLabMode.TAP) {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .pointerInput(Unit) {
                                detectTapGestures(
                                    onTap = { pos ->
                                        tapCount++
                                        lastGesture = "Tap (${pos.x.toInt()}, ${pos.y.toInt()})"
                                        triggerRipple(pos, Color(0xFF2563EB))
                                    },
                                    onDoubleTap = { pos ->
                                        doubleTapCount++
                                        lastGesture = "DoubleTap (${pos.x.toInt()}, ${pos.y.toInt()})"
                                        triggerRipple(pos, Color(0xFF0D9488))
                                    },
                                    onLongPress = { pos ->
                                        longPressCount++
                                        lastGesture = "LongPress (${pos.x.toInt()}, ${pos.y.toInt()})"
                                        triggerRipple(pos, Color(0xFFD97706))
                                    }
                                )
                            },
                        contentAlignment = Alignment.Center
                    ) {
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val pt = lastTapPoint
                            val p = rippleProgress.value
                            if (pt != null && p < 0.99f) {
                                drawCircle(
                                    color = lastTapColor.copy(alpha = 1f - p),
                                    radius = 16.dp.toPx() + 44.dp.toPx() * p,
                                    center = pt,
                                    style = Stroke(width = 3.dp.toPx())
                                )
                                drawCircle(
                                    color = lastTapColor.copy(alpha = (1f - p) * 0.25f),
                                    radius = 14.dp.toPx() + 26.dp.toPx() * p,
                                    center = pt
                                )
                            }
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = m5.gestTapPrompt,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = m5.gestCounters(tapCount, doubleTapCount, longPressCount),
                                style = MaterialTheme.typography.labelMedium,
                                fontFamily = FontFamily.Monospace,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                } else {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Surface(
                            modifier = Modifier
                                .offset {
                                    IntOffset(
                                        dragOffset.value.x.roundToInt(),
                                        dragOffset.value.y.roundToInt()
                                    )
                                }
                                .size(width = 128.dp, height = 76.dp)
                                .pointerInput(state.lockHorizontal, state.springReturn) {
                                    detectDragGestures(
                                        onDragEnd = {
                                            if (state.springReturn) {
                                                scope.launch {
                                                    dragOffset.animateTo(
                                                        Offset.Zero,
                                                        spring(
                                                            dampingRatio = Spring.DampingRatioMediumBouncy,
                                                            stiffness = Spring.StiffnessMediumLow
                                                        )
                                                    )
                                                }
                                            }
                                        },
                                        onDrag = { change, dragAmount ->
                                            change.consume()
                                            val dx = dragAmount.x
                                            val dy = if (state.lockHorizontal) 0f else dragAmount.y
                                            val next = Offset(
                                                (dragOffset.value.x + dx).coerceIn(-260f, 260f),
                                                (dragOffset.value.y + dy).coerceIn(-160f, 160f)
                                            )
                                            scope.launch { dragOffset.snapTo(next) }
                                        }
                                    )
                                },
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.primaryContainer,
                            border = BorderStroke(2.dp, MaterialTheme.colorScheme.primary),
                            shadowElevation = 4.dp
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = m5.gestDragPrompt,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer
                                    )
                                    Text(
                                        text = "(${dragOffset.value.x.roundToInt()}, ${dragOffset.value.y.roundToInt()})",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontFamily = FontFamily.Monospace,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        },
        controlsContent = {
            val modes = GestureLabMode.entries
            val labels = listOf(m5.gestModeTap, m5.gestModeDrag)
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                modes.forEachIndexed { idx, mode ->
                    SegmentedButton(
                        selected = state.mode == mode,
                        onClick = { state = state.copy(mode = mode) },
                        shape = SegmentedButtonDefaults.itemShape(idx, modes.size),
                        label = { Text(labels[idx], style = MaterialTheme.typography.labelMedium) }
                    )
                }
            }

            if (state.mode == GestureLabMode.DRAG) {
                ControlSectionCard(title = m5.gestModeDrag) {
                    LabeledSwitch(
                        label = m5.gestSpringReturn,
                        checked = state.springReturn,
                        onCheckedChange = { state = state.copy(springReturn = it) }
                    )
                    LabeledSwitch(
                        label = m5.gestLockHorizontal,
                        checked = state.lockHorizontal,
                        onCheckedChange = {
                            state = state.copy(lockHorizontal = it)
                            if (it) {
                                scope.launch {
                                    dragOffset.animateTo(Offset(dragOffset.value.x, 0f), spring())
                                }
                            }
                        }
                    )
                    FilledTonalButton(
                        onClick = {
                            scope.launch { dragOffset.animateTo(Offset.Zero, spring()) }
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(m5.gestResetPos)
                    }
                }
            } else {
                ControlSectionCard(title = m5.gestModeTap) {
                    Text(
                        text = m5.gestCounters(tapCount, doubleTapCount, longPressCount),
                        style = MaterialTheme.typography.titleSmall,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    )
}
