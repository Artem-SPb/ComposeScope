package com.artspb.composescope.feature.module5.animations

import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.EaseOutBack
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.runtime.Immutable

enum class AnimationLabMode { RACE, VISIBILITY }

enum class SpringDampingOption(val label: String, val codeName: String, val ratio: Float) {
    HIGH_BOUNCY("HighBouncy", "Spring.DampingRatioHighBouncy", Spring.DampingRatioHighBouncy),
    MEDIUM_BOUNCY("MediumBouncy", "Spring.DampingRatioMediumBouncy", Spring.DampingRatioMediumBouncy),
    LOW_BOUNCY("LowBouncy", "Spring.DampingRatioLowBouncy", Spring.DampingRatioLowBouncy),
    NO_BOUNCY("NoBouncy", "Spring.DampingRatioNoBouncy", Spring.DampingRatioNoBouncy)
}

enum class SpringStiffnessOption(val label: String, val codeName: String, val value: Float) {
    LOW("Low", "Spring.StiffnessLow", Spring.StiffnessLow),
    MEDIUM_LOW("MediumLow", "Spring.StiffnessMediumLow", Spring.StiffnessMediumLow),
    MEDIUM("Medium", "Spring.StiffnessMedium", Spring.StiffnessMedium),
    HIGH("High", "Spring.StiffnessHigh", Spring.StiffnessHigh)
}

enum class TweenEasingOption(val label: String, val codeName: String, val easing: Easing) {
    FAST_OUT_SLOW_IN("FastOutSlowIn", "FastOutSlowInEasing", FastOutSlowInEasing),
    LINEAR("Linear", "LinearEasing", LinearEasing),
    EASE_OUT_BACK("EaseOutBack", "EaseOutBack", EaseOutBack)
}

@Immutable
data class AnimationsState(
    val mode: AnimationLabMode = AnimationLabMode.RACE,
    val movedRight: Boolean = false,
    val damping: SpringDampingOption = SpringDampingOption.MEDIUM_BOUNCY,
    val stiffness: SpringStiffnessOption = SpringStiffnessOption.LOW,
    val durationMs: Int = 650,
    val easing: TweenEasingOption = TweenEasingOption.FAST_OUT_SLOW_IN,
    // Visibility & Content
    val cardVisible: Boolean = true,
    val useFade: Boolean = true,
    val useSlide: Boolean = true,
    val useScale: Boolean = false,
    val counter: Int = 1
)

object AnimationsCodeGen {

    fun generate(state: AnimationsState): String = when (state.mode) {
        AnimationLabMode.RACE -> buildString {
            appendLine("// 1. Физика пружины (плавно перехватывает прерывания)")
            appendLine("val springOffset by animateDpAsState(")
            appendLine("    targetValue = if (moved) 180.dp else 0.dp,")
            appendLine("    animationSpec = spring(")
            appendLine("        dampingRatio = ${state.damping.codeName},")
            appendLine("        stiffness = ${state.stiffness.codeName}")
            appendLine("    )")
            appendLine(")")
            appendLine("")
            appendLine("// 2. Фиксированное время + кривая Easing")
            appendLine("val tweenOffset by animateDpAsState(")
            appendLine("    targetValue = if (moved) 180.dp else 0.dp,")
            appendLine("    animationSpec = tween(")
            appendLine("        durationMillis = ${state.durationMs},")
            appendLine("        easing = ${state.easing.codeName}")
            appendLine("    )")
            append(")")
        }

        AnimationLabMode.VISIBILITY -> buildString {
            val enters = buildList {
                if (state.useFade) add("fadeIn()")
                if (state.useSlide) add("slideInVertically()")
                if (state.useScale) add("scaleIn()")
            }.ifEmpty { listOf("EnterTransition.None") }

            val exits = buildList {
                if (state.useFade) add("fadeOut()")
                if (state.useSlide) add("slideOutVertically()")
                if (state.useScale) add("scaleOut()")
            }.ifEmpty { listOf("ExitTransition.None") }

            appendLine("AnimatedVisibility(")
            appendLine("    visible = isVisible,")
            appendLine("    enter = ${enters.joinToString(" + ")},")
            appendLine("    exit = ${exits.joinToString(" + ")}")
            appendLine(") {")
            appendLine("    PromoCard()")
            appendLine("}")
            appendLine("")
            appendLine("AnimatedContent(targetState = count) { value ->")
            appendLine("    Text(\"\$value\", style = MaterialTheme.typography.headlineSmall)")
            append("}")
        }
    }
}
