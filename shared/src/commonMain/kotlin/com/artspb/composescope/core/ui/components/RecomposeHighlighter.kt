package com.artspb.composescope.core.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Храню счётчик в обычном объекте (не в MutableState), чтобы сам подсчёт
 * рекомпозиций не запускал бесконечную перерисовку.
 */
class CounterRef(var value: Int = 0)

/**
 * Рисует вспыхивающую цветную рамку на каждую рекомпозицию узла.
 * Анимация читается только в фазе Draw, поэтому сама подсветка не создаёт лишних рекомпозиций.
 */
fun Modifier.recomposeHighlighter(
    flashColor: Color = Color(0xFFEF4444)
): Modifier = composed {
    val countRef = remember { CounterRef(0) }
    SideEffect { countRef.value++ }
    val currentTick = countRef.value + 1

    val flashAlpha = remember { Animatable(0f) }
    LaunchedEffect(currentTick) {
        flashAlpha.snapTo(0.95f)
        flashAlpha.animateTo(0f, animationSpec = tween(durationMillis = 650))
    }

    Modifier.drawWithContent {
        drawContent()
        val alpha = flashAlpha.value
        if (alpha > 0.01f) {
            drawRoundRect(
                color = flashColor.copy(alpha = alpha),
                cornerRadius = CornerRadius(12.dp.toPx()),
                style = Stroke(width = 3.dp.toPx())
            )
            drawRoundRect(
                color = flashColor.copy(alpha = alpha * 0.14f),
                cornerRadius = CornerRadius(12.dp.toPx())
            )
        }
    }
}

/**
 * Компактный бейдж с точным числом рекомпозиций.
 */
@Composable
fun RecomposeBadge(
    count: Int,
    modifier: Modifier = Modifier,
    accentColor: Color = if (count <= 2) Color(0xFF0D9488) else Color(0xFFDC2626)
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(6.dp),
        color = accentColor.copy(alpha = 0.16f)
    ) {
        Text(
            text = "R: $count",
            fontFamily = FontFamily.Monospace,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            color = accentColor,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

/**
 * Удобная обёртка, которая и подсвечивает рекомпозиции мигающей рамкой,
 * и показывает счётчик R: N в углу блока.
 */
@Composable
fun RecompositionTrackedBox(
    modifier: Modifier = Modifier,
    flashColor: Color = Color(0xFFF97316),
    content: @Composable (recompCount: Int) -> Unit
) {
    val countRef = remember { CounterRef(0) }
    SideEffect { countRef.value++ }
    val count = countRef.value + 1

    Box(
        modifier = modifier.recomposeHighlighter(flashColor = flashColor)
    ) {
        content(count)
        RecomposeBadge(
            count = count,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(6.dp)
        )
    }
}
