package com.artspb.composescope.feature.module1.buttons

import androidx.compose.runtime.Immutable

enum class ButtonVariant(val label: String, val composableName: String) {
    FILLED("Filled", "Button"),
    TONAL("Filled Tonal", "FilledTonalButton"),
    ELEVATED("Elevated", "ElevatedButton"),
    OUTLINED("Outlined", "OutlinedButton"),
    TEXT("Text", "TextButton"),
    ICON("IconButton", "IconButton"),
    FAB("FAB", "FloatingActionButton"),
    EXTENDED_FAB("Extended FAB", "ExtendedFloatingActionButton")
}

enum class ButtonShapeOption(val label: String, val codeExpr: String?) {
    DEFAULT("Default (Pill)", null),
    ROUNDED_12("Rounded 12dp", "RoundedCornerShape(12.dp)"),
    ROUNDED_4("Rounded 4dp", "RoundedCornerShape(4.dp)"),
    CUT_12("Cut 12dp", "CutCornerShape(12.dp)")
}

enum class ButtonAccentOption(val label: String, val containerExpr: String, val contentExpr: String) {
    PRIMARY("Primary", "MaterialTheme.colorScheme.primary", "MaterialTheme.colorScheme.onPrimary"),
    SECONDARY("Secondary", "MaterialTheme.colorScheme.secondary", "MaterialTheme.colorScheme.onSecondary"),
    TERTIARY("Tertiary", "MaterialTheme.colorScheme.tertiary", "MaterialTheme.colorScheme.onTertiary"),
    ERROR("Error", "MaterialTheme.colorScheme.error", "MaterialTheme.colorScheme.onError")
}

@Immutable
data class ButtonGalleryState(
    val variant: ButtonVariant = ButtonVariant.FILLED,
    val enabled: Boolean = true,
    val showIcon: Boolean = true,
    val shape: ButtonShapeOption = ButtonShapeOption.DEFAULT,
    val accent: ButtonAccentOption = ButtonAccentOption.PRIMARY,
    val horizontalPaddingDp: Int = 24,
    val clicks: Int = 0
)

object ButtonGalleryCodeGen {

    fun generate(state: ButtonGalleryState): String = when (state.variant) {
        ButtonVariant.ICON -> buildString {
            appendLine("IconButton(")
            appendLine("    onClick = { clicks++ },")
            if (!state.enabled) appendLine("    enabled = false,")
            appendLine(") {")
            appendLine("    Icon(Icons.Rounded.Favorite, contentDescription = \"Action\")")
            append("}")
        }
        ButtonVariant.FAB -> buildString {
            appendLine("FloatingActionButton(")
            appendLine("    onClick = { clicks++ },")
            if (state.shape.codeExpr != null) {
                appendLine("    shape = ${state.shape.codeExpr},")
            }
            if (state.accent != ButtonAccentOption.PRIMARY) {
                appendLine("    containerColor = ${state.accent.containerExpr},")
                appendLine("    contentColor = ${state.accent.contentExpr},")
            }
            appendLine(") {")
            appendLine("    Icon(Icons.Rounded.Add, contentDescription = \"Add\")")
            append("}")
        }
        ButtonVariant.EXTENDED_FAB -> buildString {
            appendLine("ExtendedFloatingActionButton(")
            appendLine("    onClick = { clicks++ },")
            if (state.shape.codeExpr != null) {
                appendLine("    shape = ${state.shape.codeExpr},")
            }
            if (state.accent != ButtonAccentOption.PRIMARY) {
                appendLine("    containerColor = ${state.accent.containerExpr},")
                appendLine("    contentColor = ${state.accent.contentExpr},")
            }
            appendLine("    icon = { Icon(Icons.Rounded.Add, contentDescription = null) },")
            appendLine("    text = { Text(\"Action\") }")
            append(")")
        }
        else -> {
            val lines = mutableListOf<String>()
            lines += "${state.variant.composableName}("
            lines += "    onClick = { clicks++ },"
            if (!state.enabled) {
                lines += "    enabled = false,"
            }
            if (state.shape.codeExpr != null) {
                lines += "    shape = ${state.shape.codeExpr},"
            }
            if (state.horizontalPaddingDp != 24) {
                lines += "    contentPadding = PaddingValues(horizontal = ${state.horizontalPaddingDp}.dp, vertical = 10.dp),"
            }
            if (state.accent != ButtonAccentOption.PRIMARY && state.variant == ButtonVariant.FILLED) {
                lines += "    colors = ButtonDefaults.buttonColors("
                lines += "        containerColor = ${state.accent.containerExpr},"
                lines += "        contentColor = ${state.accent.contentExpr}"
                lines += "    ),"
            }
            lines += ") {"
            if (state.showIcon) {
                lines += "    Icon(Icons.Rounded.Bolt, contentDescription = null, modifier = Modifier.size(18.dp))"
                lines += "    Spacer(Modifier.width(8.dp))"
            }
            lines += "    Text(\"Action\")"
            lines += "}"
            lines.joinToString("\n")
        }
    }
}
