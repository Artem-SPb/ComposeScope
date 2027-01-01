package com.artspb.composescope.feature.module1.imageicon

import androidx.compose.runtime.Immutable
import androidx.compose.ui.layout.ContentScale
import com.artspb.composescope.core.util.formatDecimal

enum class ImageLabTab { IMAGE, ICON }

enum class ContentScaleOption(val codeName: String, val label: String, val value: ContentScale) {
    FIT("ContentScale.Fit", "Fit", ContentScale.Fit),
    CROP("ContentScale.Crop", "Crop", ContentScale.Crop),
    FILL_BOUNDS("ContentScale.FillBounds", "FillBounds", ContentScale.FillBounds),
    FILL_WIDTH("ContentScale.FillWidth", "FillWidth", ContentScale.FillWidth),
    FILL_HEIGHT("ContentScale.FillHeight", "FillHeight", ContentScale.FillHeight),
    INSIDE("ContentScale.Inside", "Inside", ContentScale.Inside),
    NONE("ContentScale.None", "None", ContentScale.None)
}

enum class ClipShapeOption(val codeName: String, val label: String) {
    RECTANGLE("RectangleShape", "Rectangle"),
    ROUNDED("RoundedCornerShape(16.dp)", "Rounded 16dp"),
    CIRCLE("CircleShape", "Circle")
}

enum class TintOption(val codeName: String, val label: String) {
    PRIMARY("MaterialTheme.colorScheme.primary", "Primary"),
    SECONDARY("MaterialTheme.colorScheme.secondary", "Secondary"),
    TERTIARY("MaterialTheme.colorScheme.tertiary", "Tertiary"),
    ERROR("MaterialTheme.colorScheme.error", "Error")
}

enum class DemoIconOption(val codeName: String, val label: String) {
    FAVORITE("Icons.Rounded.Favorite", "Favorite"),
    ROCKET("Icons.Rounded.RocketLaunch", "Rocket"),
    BOLT("Icons.Rounded.Bolt", "Bolt"),
    STAR("Icons.Rounded.Star", "Star"),
    PALETTE("Icons.Rounded.Palette", "Palette"),
    CODE("Icons.Rounded.Code", "Code")
}

@Immutable
data class ImageIconLabState(
    val activeTab: ImageLabTab = ImageLabTab.IMAGE,
    val contentScale: ContentScaleOption = ContentScaleOption.FIT,
    val boxWidthDp: Int = 180,
    val boxHeightDp: Int = 160,
    val clipShape: ClipShapeOption = ClipShapeOption.ROUNDED,
    val alpha: Float = 1f,
    val useColorFilter: Boolean = false,
    val tintColor: TintOption = TintOption.PRIMARY,
    // Icon tab
    val selectedIcon: DemoIconOption = DemoIconOption.ROCKET,
    val iconSizeDp: Int = 48,
    val iconTint: TintOption = TintOption.PRIMARY,
    val showIconBadge: Boolean = true
)

object ImageIconLabCodeGen {

    fun generate(state: ImageIconLabState): String = when (state.activeTab) {
        ImageLabTab.IMAGE -> generateImageCode(state)
        ImageLabTab.ICON -> generateIconCode(state)
    }

    private fun generateImageCode(state: ImageIconLabState): String {
        val lines = mutableListOf<String>()
        lines += "Image("
        lines += "    painter = painterResource(R.drawable.sample_16_9),"
        lines += "    contentDescription = \"Sample landscape\","
        lines += "    contentScale = ${state.contentScale.codeName},"
        if (state.alpha < 0.99f) {
            lines += "    alpha = ${formatDecimal(state.alpha, 2)}f,"
        }
        if (state.useColorFilter) {
            lines += "    colorFilter = ColorFilter.tint(${state.tintColor.codeName}),"
        }
        lines += "    modifier = Modifier"
        lines += "        .size(width = ${state.boxWidthDp}.dp, height = ${state.boxHeightDp}.dp)"
        if (state.clipShape != ClipShapeOption.RECTANGLE) {
            lines += "        .clip(${state.clipShape.codeName})"
        }
        lines += ")"
        return lines.joinToString("\n")
    }

    private fun generateIconCode(state: ImageIconLabState): String {
        val lines = mutableListOf<String>()
        if (state.showIconBadge) {
            lines += "Box("
            lines += "    modifier = Modifier"
            lines += "        .size(${state.iconSizeDp + 28}.dp)"
            lines += "        .clip(CircleShape)"
            lines += "        .background(MaterialTheme.colorScheme.primaryContainer),"
            lines += "    contentAlignment = Alignment.Center"
            lines += ") {"
            lines += "    Icon("
            lines += "        imageVector = ${state.selectedIcon.codeName},"
            lines += "        contentDescription = \"${state.selectedIcon.label}\","
            lines += "        tint = ${state.iconTint.codeName},"
            lines += "        modifier = Modifier.size(${state.iconSizeDp}.dp)"
            lines += "    )"
            lines += "}"
        } else {
            lines += "Icon("
            lines += "    imageVector = ${state.selectedIcon.codeName},"
            lines += "    contentDescription = \"${state.selectedIcon.label}\","
            lines += "    tint = ${state.iconTint.codeName},"
            lines += "    modifier = Modifier.size(${state.iconSizeDp}.dp)"
            lines += ")"
        }
        return lines.joinToString("\n")
    }
}
