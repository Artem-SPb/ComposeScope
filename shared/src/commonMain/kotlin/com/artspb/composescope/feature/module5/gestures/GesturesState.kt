package com.artspb.composescope.feature.module5.gestures

import androidx.compose.runtime.Immutable

enum class GestureLabMode { TAP, DRAG }

@Immutable
data class GesturesState(
    val mode: GestureLabMode = GestureLabMode.TAP,
    val springReturn: Boolean = true,
    val lockHorizontal: Boolean = false
)

object GesturesCodeGen {

    fun generate(state: GesturesState): String = when (state.mode) {
        GestureLabMode.TAP -> """
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .pointerInput(Unit) {
                        detectTapGestures(
                            onTap = { pos -> last = "Tap (${'$'}{pos.x.toInt()}, ${'$'}{pos.y.toInt()})" },
                            onDoubleTap = { pos -> last = "DoubleTap" },
                            onLongPress = { pos -> last = "LongPress" }
                        )
                    }
            )
        """.trimIndent()

        GestureLabMode.DRAG -> if (state.lockHorizontal) {
            buildString {
                appendLine("val offsetX = remember { Animatable(0f) }")
                appendLine("Box(")
                appendLine("    modifier = Modifier")
                appendLine("        .offset { IntOffset(offsetX.value.roundToInt(), 0) }")
                appendLine("        .draggable(")
                appendLine("            orientation = Orientation.Horizontal,")
                appendLine("            state = rememberDraggableState { delta ->")
                appendLine("                scope.launch { offsetX.snapTo(offsetX.value + delta) }")
                appendLine("            },")
                if (state.springReturn) {
                    appendLine("            onDragStopped = { offsetX.animateTo(0f, spring()) }")
                }
                appendLine("        )")
                append(")")
            }
        } else {
            buildString {
                appendLine("val offset = remember { Animatable(Offset.Zero, Offset.VectorConverter) }")
                appendLine("Box(")
                appendLine("    modifier = Modifier")
                appendLine("        .offset { IntOffset(offset.value.x.roundToInt(), offset.value.y.roundToInt()) }")
                appendLine("        .pointerInput(Unit) {")
                appendLine("            detectDragGestures(")
                if (state.springReturn) {
                    appendLine("                onDragEnd = { scope.launch { offset.animateTo(Offset.Zero, spring()) } },")
                }
                appendLine("                onDrag = { change, dragAmount ->")
                appendLine("                    change.consume()")
                appendLine("                    scope.launch { offset.snapTo(offset.value + dragAmount) }")
                appendLine("                }")
                appendLine("            )")
                appendLine("        }")
                append(")")
            }
        }
    }
}
