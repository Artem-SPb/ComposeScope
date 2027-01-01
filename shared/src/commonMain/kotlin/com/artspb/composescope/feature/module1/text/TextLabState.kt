package com.artspb.composescope.feature.module1.text

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import com.artspb.composescope.core.util.formatDecimal

enum class FontWeightOption(val codeName: String, val value: FontWeight) {
    LIGHT("FontWeight.Light", FontWeight.Light),
    NORMAL("FontWeight.Normal", FontWeight.Normal),
    MEDIUM("FontWeight.Medium", FontWeight.Medium),
    SEMI_BOLD("FontWeight.SemiBold", FontWeight.SemiBold),
    BOLD("FontWeight.Bold", FontWeight.Bold),
    BLACK("FontWeight.Black", FontWeight.Black)
}

enum class FontFamilyOption(val codeName: String, val value: FontFamily) {
    DEFAULT("FontFamily.Default", FontFamily.Default),
    SANS_SERIF("FontFamily.SansSerif", FontFamily.SansSerif),
    SERIF("FontFamily.Serif", FontFamily.Serif),
    MONOSPACE("FontFamily.Monospace", FontFamily.Monospace)
}

enum class TextAlignOption(val codeName: String, val value: TextAlign) {
    START("TextAlign.Start", TextAlign.Start),
    CENTER("TextAlign.Center", TextAlign.Center),
    END("TextAlign.End", TextAlign.End),
    JUSTIFY("TextAlign.Justify", TextAlign.Justify)
}

enum class TextOverflowOption(val codeName: String, val value: TextOverflow) {
    CLIP("TextOverflow.Clip", TextOverflow.Clip),
    ELLIPSIS("TextOverflow.Ellipsis", TextOverflow.Ellipsis),
    VISIBLE("TextOverflow.Visible", TextOverflow.Visible)
}

enum class TextDecorationOption(val codeName: String, val value: TextDecoration) {
    NONE("TextDecoration.None", TextDecoration.None),
    UNDERLINE("TextDecoration.Underline", TextDecoration.Underline),
    LINE_THROUGH("TextDecoration.LineThrough", TextDecoration.LineThrough)
}

@Immutable
data class TextLabState(
    val containerWidthDp: Int = 240,
    val fontSizeSp: Int = 18,
    val lineHeightSp: Int = 26,
    val letterSpacingSp: Float = 0f,
    val maxLines: Int = 3,
    val fontWeight: FontWeightOption = FontWeightOption.SEMI_BOLD,
    val fontFamily: FontFamilyOption = FontFamilyOption.DEFAULT,
    val textAlign: TextAlignOption = TextAlignOption.START,
    val overflow: TextOverflowOption = TextOverflowOption.ELLIPSIS,
    val decoration: TextDecorationOption = TextDecorationOption.NONE,
    val isItalic: Boolean = false,
    val softWrap: Boolean = true,
    val useAnnotatedString: Boolean = false
)

object TextLabCodeGen {

    fun generate(state: TextLabState): String {
        val lines = mutableListOf<String>()
        if (state.useAnnotatedString) {
            lines += "val styledText = buildAnnotatedString {"
            lines += "    append(\"Compose makes it easy to style \")"
            lines += "    withStyle(SpanStyle(color = Color.Primary, fontWeight = FontWeight.Bold)) {"
            lines += "        append(\"highlighted spans\")"
            lines += "    }"
            lines += "    append(\" with SpanStyle.\")"
            lines += "}"
            lines += ""
            lines += "Text("
            lines += "    text = styledText,"
        } else {
            lines += "Text("
            lines += "    text = \"Jetpack Compose ...\","
        }

        lines += "    modifier = Modifier.width(${state.containerWidthDp}.dp),"
        lines += "    fontSize = ${state.fontSizeSp}.sp,"
        lines += "    lineHeight = ${state.lineHeightSp}.sp,"
        if (state.letterSpacingSp != 0f) {
            lines += "    letterSpacing = ${formatDecimal(state.letterSpacingSp, 1)}.sp,"
        }
        lines += "    fontWeight = ${state.fontWeight.codeName},"
        if (state.isItalic) {
            lines += "    fontStyle = FontStyle.Italic,"
        }
        if (state.fontFamily != FontFamilyOption.DEFAULT) {
            lines += "    fontFamily = ${state.fontFamily.codeName},"
        }
        if (state.decoration != TextDecorationOption.NONE) {
            lines += "    textDecoration = ${state.decoration.codeName},"
        }
        lines += "    textAlign = ${state.textAlign.codeName},"
        lines += "    maxLines = ${state.maxLines},"
        lines += "    overflow = ${state.overflow.codeName},"
        lines += "    softWrap = ${state.softWrap}"
        lines += ")"
        return lines.joinToString("\n")
    }
}
