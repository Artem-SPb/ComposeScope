package com.artspb.composescope.feature.module1.imageicon

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Palette
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.artspb.composescope.core.i18n.AppStrings
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.InsightBanner
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import com.artspb.composescope.core.util.formatDecimal
import kotlin.math.min
import kotlin.math.roundToInt

@Composable
fun ImageIconLabScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    var state by remember { mutableStateOf(ImageIconLabState()) }
    val liveCode = remember(state) { ImageIconLabCodeGen.generate(state) }
    val samplePainter = remember { SampleLandscapePainter() }

    LabScaffold(
        title = strings.imgTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = ImageIconLabState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = strings.imgTheory,
        trySteps = strings.imgTrySteps,
        previewContent = {
            val badgeText = if (state.activeTab == ImageLabTab.IMAGE) {
                "${strings.imgSourceRatioBadge} → ${state.boxWidthDp}×${state.boxHeightDp}.dp"
            } else {
                "${state.selectedIcon.label} · ${state.iconSizeDp}.dp"
            }

            PreviewStageBox(height = 225.dp, badge = badgeText) {
                if (state.activeTab == ImageLabTab.IMAGE) {
                    val clipShape = when (state.clipShape) {
                        ClipShapeOption.RECTANGLE -> RectangleShape
                        ClipShapeOption.ROUNDED -> RoundedCornerShape(16.dp)
                        ClipShapeOption.CIRCLE -> CircleShape
                    }
                    val tint = resolveTint(state.tintColor)

                    // Рамка показывает реальные границы контейнера Image
                    Box(
                        modifier = Modifier
                            .size(width = state.boxWidthDp.dp, height = state.boxHeightDp.dp)
                            .clip(clipShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant)
                            .border(2.dp, MaterialTheme.colorScheme.primary, clipShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Image(
                            painter = samplePainter,
                            contentDescription = "Sample 16:9 image",
                            contentScale = state.contentScale.value,
                            alpha = state.alpha,
                            colorFilter = if (state.useColorFilter) ColorFilter.tint(tint) else null,
                            modifier = Modifier.size(
                                width = state.boxWidthDp.dp,
                                height = state.boxHeightDp.dp
                            )
                        )
                    }
                } else {
                    val iconTint = resolveTint(state.iconTint)
                    val iconVector = resolveIcon(state.selectedIcon)
                    if (state.showIconBadge) {
                        Box(
                            modifier = Modifier
                                .size((state.iconSizeDp + 32).dp)
                                .clip(CircleShape)
                                .background(iconTint.copy(alpha = 0.16f))
                                .border(1.5.dp, iconTint.copy(alpha = 0.5f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = iconVector,
                                contentDescription = state.selectedIcon.label,
                                tint = iconTint,
                                modifier = Modifier.size(state.iconSizeDp.dp)
                            )
                        }
                    } else {
                        Icon(
                            imageVector = iconVector,
                            contentDescription = state.selectedIcon.label,
                            tint = iconTint,
                            modifier = Modifier.size(state.iconSizeDp.dp)
                        )
                    }
                }
            }
        },
        controlsContent = {
            // Переключатель Image / Icon
            val tabs = ImageLabTab.entries
            val tabLabels = listOf(strings.imgTabImage, strings.imgTabIcon)
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                tabs.forEachIndexed { index, tab ->
                    SegmentedButton(
                        selected = state.activeTab == tab,
                        onClick = { state = state.copy(activeTab = tab) },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = tabs.size),
                        label = { Text(tabLabels[index], style = MaterialTheme.typography.labelMedium) }
                    )
                }
            }

            if (state.activeTab == ImageLabTab.IMAGE) {
                InsightBanner(text = scaleHint(state.contentScale, strings))

                ControlSectionCard(title = strings.imgContentScale) {
                    ChipSelectorGroup(
                        label = strings.imgContentScale,
                        options = ContentScaleOption.entries,
                        selected = state.contentScale,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(contentScale = it) }
                    )
                    LabeledSlider(
                        label = strings.imgBoxWidth,
                        valueText = "${state.boxWidthDp}.dp",
                        value = state.boxWidthDp.toFloat(),
                        onValueChange = { state = state.copy(boxWidthDp = it.roundToInt()) },
                        valueRange = 90f..280f
                    )
                    LabeledSlider(
                        label = strings.imgBoxHeight,
                        valueText = "${state.boxHeightDp}.dp",
                        value = state.boxHeightDp.toFloat(),
                        onValueChange = { state = state.copy(boxHeightDp = it.roundToInt()) },
                        valueRange = 80f..185f
                    )
                }

                ControlSectionCard(title = "Clip, Alpha & ColorFilter") {
                    ChipSelectorGroup(
                        label = strings.imgClipShape,
                        options = ClipShapeOption.entries,
                        selected = state.clipShape,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(clipShape = it) }
                    )
                    LabeledSlider(
                        label = strings.imgAlpha,
                        valueText = "${formatDecimal(state.alpha, 2)}f",
                        value = state.alpha,
                        onValueChange = { state = state.copy(alpha = (it * 20).roundToInt() / 20f) },
                        valueRange = 0.2f..1f
                    )
                    LabeledSwitch(
                        label = strings.imgColorFilter,
                        checked = state.useColorFilter,
                        onCheckedChange = { state = state.copy(useColorFilter = it) }
                    )
                    if (state.useColorFilter) {
                        ChipSelectorGroup(
                            label = strings.imgTintColor,
                            options = TintOption.entries,
                            selected = state.tintColor,
                            labelProvider = { it.label },
                            onSelect = { state = state.copy(tintColor = it) }
                        )
                    }
                }
            } else {
                ControlSectionCard(title = strings.imgTabIcon) {
                    ChipSelectorGroup(
                        label = strings.imgIconChoice,
                        options = DemoIconOption.entries,
                        selected = state.selectedIcon,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(selectedIcon = it) }
                    )
                    LabeledSlider(
                        label = strings.imgIconSize,
                        valueText = "${state.iconSizeDp}.dp",
                        value = state.iconSizeDp.toFloat(),
                        onValueChange = { state = state.copy(iconSizeDp = it.roundToInt()) },
                        valueRange = 24f..84f
                    )
                    ChipSelectorGroup(
                        label = strings.imgTintColor,
                        options = TintOption.entries,
                        selected = state.iconTint,
                        labelProvider = { it.label },
                        onSelect = { state = state.copy(iconTint = it) }
                    )
                    LabeledSwitch(
                        label = strings.imgIconBackground,
                        checked = state.showIconBadge,
                        onCheckedChange = { state = state.copy(showIconBadge = it) }
                    )
                }
            }
        }
    )
}

/**
 * Процедурный Painter 16:9 (320×180 px) с геометрическими ориентирами:
 * круг по центру сразу показывает искажение пропорций в FillBounds,
 * а угловые маркеры — обрезку в Crop.
 */
private class SampleLandscapePainter : Painter() {
    override val intrinsicSize: Size = Size(320f, 180f)

    override fun DrawScope.onDraw() {
        val w = size.width
        val h = size.height

        // Небо
        drawRect(
            brush = Brush.verticalGradient(
                colors = listOf(Color(0xFF0EA5E9), Color(0xFF38BDF8), Color(0xFFBAE6FD))
            )
        )

        // Солнце
        drawCircle(
            color = Color(0xFFFDE047),
            radius = min(w, h) * 0.14f,
            center = Offset(w * 0.78f, h * 0.28f)
        )

        // Дальняя гора
        val farMountain = Path().apply {
            moveTo(0f, h * 0.75f)
            lineTo(w * 0.30f, h * 0.36f)
            lineTo(w * 0.62f, h * 0.75f)
            close()
        }
        drawPath(farMountain, color = Color(0xFF1D4ED8))

        // Ближняя гора
        val nearMountain = Path().apply {
            moveTo(w * 0.32f, h * 0.85f)
            lineTo(w * 0.68f, h * 0.40f)
            lineTo(w, h * 0.85f)
            close()
        }
        drawPath(nearMountain, color = Color(0xFF0F766E))

        // Земля
        drawRect(
            color = Color(0xFF065F46),
            topLeft = Offset(0f, h * 0.74f),
            size = Size(w, h * 0.26f)
        )

        // Контрольный круг в центре (для визуальной проверки искажения аспекта)
        drawCircle(
            color = Color.White.copy(alpha = 0.88f),
            radius = min(w, h) * 0.18f,
            center = Offset(w / 2f, h / 2f),
            style = Stroke(width = 3f)
        )

        // Угловые маркеры, чтобы наглядно видеть обрезку в Crop
        val m = min(w, h) * 0.10f
        val inset = 6f
        val cornerColor = Color.White.copy(alpha = 0.9f)
        // Top-Left
        drawLine(cornerColor, Offset(inset, inset), Offset(inset + m, inset), 3f)
        drawLine(cornerColor, Offset(inset, inset), Offset(inset, inset + m), 3f)
        // Top-Right
        drawLine(cornerColor, Offset(w - inset, inset), Offset(w - inset - m, inset), 3f)
        drawLine(cornerColor, Offset(w - inset, inset), Offset(w - inset, inset + m), 3f)
        // Bottom-Left
        drawLine(cornerColor, Offset(inset, h - inset), Offset(inset + m, h - inset), 3f)
        drawLine(cornerColor, Offset(inset, h - inset), Offset(inset, h - inset - m), 3f)
        // Bottom-Right
        drawLine(cornerColor, Offset(w - inset, h - inset), Offset(w - inset - m, h - inset), 3f)
        drawLine(cornerColor, Offset(w - inset, h - inset), Offset(w - inset, h - inset - m), 3f)
    }
}

@Composable
private fun resolveTint(option: TintOption): Color = when (option) {
    TintOption.PRIMARY -> MaterialTheme.colorScheme.primary
    TintOption.SECONDARY -> MaterialTheme.colorScheme.secondary
    TintOption.TERTIARY -> MaterialTheme.colorScheme.tertiary
    TintOption.ERROR -> MaterialTheme.colorScheme.error
}

private fun resolveIcon(option: DemoIconOption): ImageVector = when (option) {
    DemoIconOption.FAVORITE -> Icons.Rounded.Favorite
    DemoIconOption.ROCKET -> Icons.Rounded.RocketLaunch
    DemoIconOption.BOLT -> Icons.Rounded.Bolt
    DemoIconOption.STAR -> Icons.Rounded.Star
    DemoIconOption.PALETTE -> Icons.Rounded.Palette
    DemoIconOption.CODE -> Icons.Rounded.Code
}

private fun scaleHint(option: ContentScaleOption, strings: AppStrings): String = when (option) {
    ContentScaleOption.FIT -> strings.imgScaleHintFit
    ContentScaleOption.CROP -> strings.imgScaleHintCrop
    ContentScaleOption.FILL_BOUNDS -> strings.imgScaleHintFillBounds
    ContentScaleOption.FILL_WIDTH -> strings.imgScaleHintFillWidth
    ContentScaleOption.FILL_HEIGHT -> strings.imgScaleHintFillHeight
    ContentScaleOption.INSIDE -> strings.imgScaleHintInside
    ContentScaleOption.NONE -> strings.imgScaleHintNone
}
