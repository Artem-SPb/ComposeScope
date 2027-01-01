package com.artspb.composescope.feature.module1.modifierorder

import androidx.compose.runtime.Immutable

enum class ModifierStepType(val displayName: String) {
    SIZE("size"),
    PADDING("padding"),
    CLIP("clip"),
    BACKGROUND("background"),
    BORDER("border"),
    CLICKABLE("clickable")
}

@Immutable
data class ModifierStep(
    val type: ModifierStepType,
    val enabled: Boolean = true
)

enum class ModifierPreset {
    OUTER_PADDING,
    INNER_PADDING,
    CLIP_BEFORE_BG,
    BG_BEFORE_CLIP,
    CLICK_BEFORE_PADDING,
    PADDING_BEFORE_CLICK
}

@Immutable
data class ModifierOrderState(
    val steps: List<ModifierStep> = defaultSteps(),
    val activePreset: ModifierPreset? = ModifierPreset.OUTER_PADDING,
    val sizeDp: Int = 156,
    val paddingDp: Int = 18,
    val cornerRadiusDp: Int = 22,
    val borderWidthDp: Int = 3,
    val showOuterBounds: Boolean = true,
    val clickCount: Int = 0
) {
    fun moveStep(index: Int, delta: Int): ModifierOrderState {
        val target = index + delta
        if (index !in steps.indices || target !in steps.indices) return this
        val mutable = steps.toMutableList()
        val item = mutable.removeAt(index)
        mutable.add(target, item)
        return copy(steps = mutable, activePreset = null)
    }

    fun toggleStep(type: ModifierStepType): ModifierOrderState = copy(
        steps = steps.map { if (it.type == type) it.copy(enabled = !it.enabled) else it },
        activePreset = null
    )

    fun applyPreset(preset: ModifierPreset): ModifierOrderState {
        val orderedTypes = when (preset) {
            ModifierPreset.OUTER_PADDING -> listOf(
                ModifierStepType.SIZE,
                ModifierStepType.PADDING,
                ModifierStepType.CLIP,
                ModifierStepType.BACKGROUND,
                ModifierStepType.BORDER,
                ModifierStepType.CLICKABLE
            )
            ModifierPreset.INNER_PADDING -> listOf(
                ModifierStepType.SIZE,
                ModifierStepType.CLIP,
                ModifierStepType.BACKGROUND,
                ModifierStepType.BORDER,
                ModifierStepType.CLICKABLE,
                ModifierStepType.PADDING
            )
            ModifierPreset.CLIP_BEFORE_BG -> listOf(
                ModifierStepType.SIZE,
                ModifierStepType.PADDING,
                ModifierStepType.CLIP,
                ModifierStepType.BACKGROUND,
                ModifierStepType.BORDER,
                ModifierStepType.CLICKABLE
            )
            ModifierPreset.BG_BEFORE_CLIP -> listOf(
                ModifierStepType.SIZE,
                ModifierStepType.PADDING,
                ModifierStepType.BACKGROUND,
                ModifierStepType.CLIP,
                ModifierStepType.BORDER,
                ModifierStepType.CLICKABLE
            )
            ModifierPreset.CLICK_BEFORE_PADDING -> listOf(
                ModifierStepType.SIZE,
                ModifierStepType.CLICKABLE,
                ModifierStepType.PADDING,
                ModifierStepType.CLIP,
                ModifierStepType.BACKGROUND,
                ModifierStepType.BORDER
            )
            ModifierPreset.PADDING_BEFORE_CLICK -> listOf(
                ModifierStepType.SIZE,
                ModifierStepType.PADDING,
                ModifierStepType.CLIP,
                ModifierStepType.BACKGROUND,
                ModifierStepType.BORDER,
                ModifierStepType.CLICKABLE
            )
        }
        return copy(
            steps = orderedTypes.map { ModifierStep(it, enabled = true) },
            activePreset = preset,
            paddingDp = 20,
            cornerRadiusDp = 24,
            borderWidthDp = 3
        )
    }

    companion object {
        fun defaultSteps(): List<ModifierStep> = listOf(
            ModifierStep(ModifierStepType.SIZE),
            ModifierStep(ModifierStepType.PADDING),
            ModifierStep(ModifierStepType.CLIP),
            ModifierStep(ModifierStepType.BACKGROUND),
            ModifierStep(ModifierStepType.BORDER),
            ModifierStep(ModifierStepType.CLICKABLE)
        )
    }
}

/**
 * Генератор чистого Kotlin-кода для Modifier Order Lab.
 */
object ModifierOrderCodeGen {
    fun generate(state: ModifierOrderState): String {
        val activeSteps = state.steps.filter { it.enabled }
        val lines = mutableListOf<String>()
        lines += "Box("
        if (activeSteps.isEmpty()) {
            lines += "    modifier = Modifier,"
        } else {
            lines += "    modifier = Modifier"
            activeSteps.forEachIndexed { index, step ->
                val isLast = index == activeSteps.lastIndex
                val suffix = if (isLast) "," else ""
                val call = when (step.type) {
                    ModifierStepType.SIZE -> ".size(${state.sizeDp}.dp)"
                    ModifierStepType.PADDING -> ".padding(${state.paddingDp}.dp)"
                    ModifierStepType.CLIP -> ".clip(RoundedCornerShape(${state.cornerRadiusDp}.dp))"
                    ModifierStepType.BACKGROUND -> ".background(MaterialTheme.colorScheme.primaryContainer)"
                    ModifierStepType.BORDER ->
                        ".border(${state.borderWidthDp}.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(${state.cornerRadiusDp}.dp))"
                    ModifierStepType.CLICKABLE -> ".clickable { clicks++ }"
                }
                lines += "        $call$suffix"
            }
        }
        lines += "    contentAlignment = Alignment.Center"
        lines += ") {"
        lines += "    Text(\"Compose\")"
        lines += "}"
        return lines.joinToString("\n")
    }
}
