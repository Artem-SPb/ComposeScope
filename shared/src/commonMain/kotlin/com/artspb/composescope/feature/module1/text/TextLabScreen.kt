package com.artspb.composescope.feature.module1.text

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.artspb.composescope.core.i18n.LocalStrings
import com.artspb.composescope.core.ui.components.ChipSelectorGroup
import com.artspb.composescope.core.ui.components.ControlSectionCard
import com.artspb.composescope.core.ui.components.LabScaffold
import com.artspb.composescope.core.ui.components.LabeledSlider
import com.artspb.composescope.core.ui.components.LabeledSwitch
import com.artspb.composescope.core.ui.components.PreviewStageBox
import com.artspb.composescope.core.util.formatDecimal
import kotlin.math.roundToInt

@Composable
fun TextLabScreen(
    isCompleted: Boolean,
    onBack: () -> Unit,
    onToggleCompleted: () -> Unit
) {
    val strings = LocalStrings.current
    var state by remember { mutableStateOf(TextLabState()) }
    val liveCode = remember(state) { TextLabCodeGen.generate(state) }

    LabScaffold(
        title = strings.textTitle,
        isCompleted = isCompleted,
        onBack = onBack,
        onReset = { state = TextLabState() },
        onToggleCompleted = onToggleCompleted,
        liveCode = liveCode,
        theory = strings.textTheory,
        trySteps = strings.textTrySteps,
        previewContent = {
            val borderColor = MaterialTheme.colorScheme.primary
            val highlightColor = MaterialTheme.colorScheme.primary
            val highlightBg = MaterialTheme.colorScheme.primaryContainer

            PreviewStageBox(
                height = 210.dp,
                badge = "${state.containerWidthDp}.dp · maxLines=${state.maxLines}"
            ) {
                Box(
                    modifier = Modifier
                        .width(state.containerWidthDp.dp)
                        .background(
                            MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                            RoundedCornerShape(10.dp)
                        )
                        .drawBehind {
                            drawRoundRect(
                                color = borderColor.copy(alpha = 0.7f),
                                cornerRadius = CornerRadius(10.dp.toPx()),
                                style = Stroke(
                                    width = 1.5.dp.toPx(),
                                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
                                )
                            )
                        }
                        .padding(12.dp)
                ) {
                    if (state.useAnnotatedString) {
                        val annotated = buildAnnotatedString {
                            append(strings.textAnnotatedPrefix)
                            withStyle(
                                SpanStyle(
                                    color = highlightColor,
                                    background = highlightBg,
                                    fontWeight = FontWeight.Bold
                                )
                            ) {
                                append(strings.textAnnotatedHighlight)
                            }
                            append(strings.textAnnotatedSuffix)
                        }
                        Text(
                            text = annotated,
                            fontSize = state.fontSizeSp.sp,
                            lineHeight = state.lineHeightSp.sp,
                            letterSpacing = state.letterSpacingSp.sp,
                            fontWeight = state.fontWeight.value,
                            fontStyle = if (state.isItalic) FontStyle.Italic else FontStyle.Normal,
                            fontFamily = state.fontFamily.value,
                            textDecoration = state.decoration.value,
                            textAlign = state.textAlign.value,
                            maxLines = state.maxLines,
                            overflow = state.overflow.value,
                            softWrap = state.softWrap
                        )
                    } else {
                        Text(
                            text = strings.textSampleContent,
                            fontSize = state.fontSizeSp.sp,
                            lineHeight = state.lineHeightSp.sp,
                            letterSpacing = state.letterSpacingSp.sp,
                            fontWeight = state.fontWeight.value,
                            fontStyle = if (state.isItalic) FontStyle.Italic else FontStyle.Normal,
                            fontFamily = state.fontFamily.value,
                            textDecoration = state.decoration.value,
                            textAlign = state.textAlign.value,
                            maxLines = state.maxLines,
                            overflow = state.overflow.value,
                            softWrap = state.softWrap
                        )
                    }
                }
            }
        },
        controlsContent = {
            ControlSectionCard(title = "Dimensions & Wrapping") {
                LabeledSwitch(
                    label = strings.textAnnotatedMode,
                    checked = state.useAnnotatedString,
                    onCheckedChange = { state = state.copy(useAnnotatedString = it) }
                )
                LabeledSlider(
                    label = strings.textContainerWidth,
                    valueText = "${state.containerWidthDp}.dp",
                    value = state.containerWidthDp.toFloat(),
                    onValueChange = { state = state.copy(containerWidthDp = it.roundToInt()) },
                    valueRange = 120f..310f
                )
                LabeledSlider(
                    label = strings.textMaxLines,
                    valueText = state.maxLines.toString(),
                    value = state.maxLines.toFloat(),
                    onValueChange = { state = state.copy(maxLines = it.roundToInt()) },
                    valueRange = 1f..5f,
                    steps = 3
                )
                ChipSelectorGroup(
                    label = strings.textOverflow,
                    options = TextOverflowOption.entries,
                    selected = state.overflow,
                    labelProvider = { it.name.lowercase().replaceFirstChar(Char::uppercase) },
                    onSelect = { state = state.copy(overflow = it) }
                )
                LabeledSwitch(
                    label = strings.textSoftWrap,
                    checked = state.softWrap,
                    onCheckedChange = { state = state.copy(softWrap = it) }
                )
            }

            ControlSectionCard(title = "Typography") {
                LabeledSlider(
                    label = strings.textFontSize,
                    valueText = "${state.fontSizeSp}.sp",
                    value = state.fontSizeSp.toFloat(),
                    onValueChange = { newSize ->
                        val sizeInt = newSize.roundToInt()
                        state = state.copy(
                            fontSizeSp = sizeInt,
                            lineHeightSp = maxOf(state.lineHeightSp, sizeInt + 4)
                        )
                    },
                    valueRange = 12f..32f
                )
                LabeledSlider(
                    label = strings.textLineHeight,
                    valueText = "${state.lineHeightSp}.sp",
                    value = state.lineHeightSp.toFloat(),
                    onValueChange = { state = state.copy(lineHeightSp = it.roundToInt()) },
                    valueRange = 16f..44f
                )
                LabeledSlider(
                    label = strings.textLetterSpacing,
                    valueText = "${formatDecimal(state.letterSpacingSp, 1)}.sp",
                    value = state.letterSpacingSp,
                    onValueChange = { state = state.copy(letterSpacingSp = (it * 2).roundToInt() / 2f) },
                    valueRange = -1f..4f,
                    steps = 9
                )
                ChipSelectorGroup(
                    label = strings.textFontWeight,
                    options = FontWeightOption.entries,
                    selected = state.fontWeight,
                    labelProvider = { it.codeName.removePrefix("FontWeight.") },
                    onSelect = { state = state.copy(fontWeight = it) }
                )
                ChipSelectorGroup(
                    label = strings.textFontFamily,
                    options = FontFamilyOption.entries,
                    selected = state.fontFamily,
                    labelProvider = { it.codeName.removePrefix("FontFamily.") },
                    onSelect = { state = state.copy(fontFamily = it) }
                )
                ChipSelectorGroup(
                    label = strings.textAlign,
                    options = TextAlignOption.entries,
                    selected = state.textAlign,
                    labelProvider = { it.codeName.removePrefix("TextAlign.") },
                    onSelect = { state = state.copy(textAlign = it) }
                )
                ChipSelectorGroup(
                    label = strings.textDecoration,
                    options = TextDecorationOption.entries,
                    selected = state.decoration,
                    labelProvider = { it.codeName.removePrefix("TextDecoration.") },
                    onSelect = { state = state.copy(decoration = it) }
                )
                LabeledSwitch(
                    label = strings.textItalic,
                    checked = state.isItalic,
                    onCheckedChange = { state = state.copy(isItalic = it) }
                )
            }
        }
    )
}
