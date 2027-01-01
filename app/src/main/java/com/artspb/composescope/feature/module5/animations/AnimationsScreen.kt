package com.artspb.composescope.feature.module5.animations

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import kotlin.math.roundToInt

@Composable
fun AnimationsScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    val m5 = strings.m5
    var state by remember { mutableStateOf(AnimationsState()) }
    val liveCode = remember(state) { AnimationsCodeGen.generate(state) }

    LabScaffold(
        title = m5.animTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = AnimationsState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = m5.animTheory,
        trySteps = m5.animTrySteps,
        previewContent = {
            PreviewStageBox(
                height = 225.dp,
                badge = if (state.mode == AnimationLabMode.RACE) m5.animModeRace else m5.animModeVisibility
            ) {
                if (state.mode == AnimationLabMode.RACE) {
                    SpringVsTweenRaceStage(state)
                } else {
                    VisibilityAndContentStage(state)
                }
            }
        },
        controlsContent = {
            val modes = AnimationLabMode.entries
            val modeLabels = listOf(m5.animModeRace, m5.animModeVisibility)
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                modes.forEachIndexed { idx, mode ->
                    SegmentedButton(
                        selected = state.mode == mode,
                        onClick = { state = state.copy(mode = mode) },
                        shape = SegmentedButtonDefaults.itemShape(idx, modes.size),
                        label = { Text(modeLabels[idx], style = MaterialTheme.typography.labelMedium) }
                    )
                }
            }

            if (state.mode == AnimationLabMode.RACE) {
                Button(
                    onClick = { state = state.copy(movedRight = !state.movedRight) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(m5.animRunToggle)
                }

                ControlSectionCard(title = "Spring") {
                    ChipSelectorGroup(
                        label = m5.animSpringDamping,
                        options = SpringDampingOption.entries,
                        selected = state.damping,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(damping = it) }
                    )
                    ChipSelectorGroup(
                        label = m5.animSpringStiffness,
                        options = SpringStiffnessOption.entries,
                        selected = state.stiffness,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(stiffness = it) }
                    )
                }

                ControlSectionCard(title = "Tween") {
                    LabeledSlider(
                        label = m5.animTweenDuration,
                        valueText = "${state.durationMs} ms",
                        value = state.durationMs.toFloat(),
                        onValueChange = { state = state.copy(durationMs = (it / 50f).roundToInt() * 50) },
                        valueRange = 150f..1500f
                    )
                    ChipSelectorGroup(
                        label = m5.animTweenEasing,
                        options = TweenEasingOption.entries,
                        selected = state.easing,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(easing = it) }
                    )
                }
            } else {
                ControlSectionCard(title = "AnimatedVisibility") {
                    Button(
                        onClick = { state = state.copy(cardVisible = !state.cardVisible) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(m5.animToggleCard)
                    }
                    LabeledSwitch(
                        label = m5.animUseFade,
                        checked = state.useFade,
                        onCheckedChange = { state = state.copy(useFade = it) }
                    )
                    LabeledSwitch(
                        label = m5.animUseSlide,
                        checked = state.useSlide,
                        onCheckedChange = { state = state.copy(useSlide = it) }
                    )
                    LabeledSwitch(
                        label = m5.animUseScale,
                        checked = state.useScale,
                        onCheckedChange = { state = state.copy(useScale = it) }
                    )
                }

                ControlSectionCard(title = m5.animCounterLabel) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = { state = state.copy(counter = state.counter - 1) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(m5.animDecrement)
                        }
                        Button(
                            onClick = { state = state.copy(counter = state.counter + 1) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(m5.animIncrement)
                        }
                    }
                }
            }
        }
    )
}

@Composable
private fun SpringVsTweenRaceStage(state: AnimationsState) {
    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 24.dp, start = 8.dp, end = 8.dp, bottom = 6.dp)
    ) {
        val ballSize = 44.dp
        val maxTravel = (maxWidth - ballSize - 16.dp).coerceAtLeast(80.dp)
        val targetX = if (state.movedRight) maxTravel else 0.dp

        val springX by animateDpAsState(
            targetValue = targetX,
            animationSpec = spring(
                dampingRatio = state.damping.ratio,
                stiffness = state.stiffness.value
            ),
            label = "springX"
        )
        val tweenX by animateDpAsState(
            targetValue = targetX,
            animationSpec = tween(
                durationMillis = state.durationMs,
                easing = state.easing.easing
            ),
            label = "tweenX"
        )
        val springColor by animateColorAsState(
            targetValue = if (state.movedRight) Color(0xFF0D9488) else MaterialTheme.colorScheme.primary,
            animationSpec = spring(stiffness = state.stiffness.value),
            label = "springColor"
        )
        val tweenColor by animateColorAsState(
            targetValue = if (state.movedRight) Color(0xFFD97706) else Color(0xFF6366F1),
            animationSpec = tween(state.durationMs),
            label = "tweenColor"
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceEvenly
        ) {
            RaceLane(label = "spring(${state.damping.label})", offsetX = springX, ballSize = ballSize, color = springColor)
            RaceLane(label = "tween(${state.durationMs}ms, ${state.easing.label})", offsetX = tweenX, ballSize = ballSize, color = tweenColor)
        }
    }
}

@Composable
private fun RaceLane(label: String, offsetX: Dp, ballSize: Dp, color: Color) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(ballSize + 10.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(horizontal = 8.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Box(
                modifier = Modifier
                    .offset(x = offsetX)
                    .size(ballSize)
                    .clip(CircleShape)
                    .background(color),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Go",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun VisibilityAndContentStage(state: AnimationsState) {
    var enter: EnterTransition = EnterTransition.None
    var exit: ExitTransition = ExitTransition.None
    if (state.useFade) {
        enter += fadeIn()
        exit += fadeOut()
    }
    if (state.useSlide) {
        enter += slideInVertically { -it / 2 }
        exit += slideOutVertically { -it / 2 }
    }
    if (state.useScale) {
        enter += scaleIn(initialScale = 0.75f)
        exit += scaleOut(targetScale = 0.75f)
    }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 20.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .height(110.dp),
            contentAlignment = Alignment.Center
        ) {
            androidx.compose.animation.AnimatedVisibility(
                visible = state.cardVisible,
                enter = enter,
                exit = exit
            ) {
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer,
                    border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "AnimatedVisibility",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = "visible = true",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
                        )
                    }
                }
            }
        }

        Surface(
            modifier = Modifier.size(90.dp),
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.secondaryContainer,
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.secondary)
        ) {
            Box(contentAlignment = Alignment.Center) {
                AnimatedContent(
                    targetState = state.counter,
                    transitionSpec = {
                        if (targetState > initialState) {
                            (slideInVertically { it } + fadeIn()) togetherWith (slideOutVertically { -it } + fadeOut())
                        } else {
                            (slideInVertically { -it } + fadeIn()) togetherWith (slideOutVertically { it } + fadeOut())
                        }
                    },
                    label = "counterAnim"
                ) { value ->
                    Text(
                        text = value.toString(),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
            }
        }
    }
}
