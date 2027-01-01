package com.artspb.composescope.feature.module1

import com.artspb.composescope.data.CatalogRepository
import com.artspb.composescope.feature.module1.buttons.ButtonAccentOption
import com.artspb.composescope.feature.module1.buttons.ButtonGalleryCodeGen
import com.artspb.composescope.feature.module1.buttons.ButtonGalleryState
import com.artspb.composescope.feature.module1.buttons.ButtonVariant
import com.artspb.composescope.feature.module1.imageicon.ContentScaleOption
import com.artspb.composescope.feature.module1.imageicon.ImageIconLabCodeGen
import com.artspb.composescope.feature.module1.imageicon.ImageIconLabState
import com.artspb.composescope.feature.module1.imageicon.ImageLabTab
import com.artspb.composescope.feature.module1.layouts.LayoutContainerType
import com.artspb.composescope.feature.module1.layouts.LayoutPlaygroundCodeGen
import com.artspb.composescope.feature.module1.layouts.LayoutPlaygroundState
import com.artspb.composescope.feature.module1.modifierorder.ModifierOrderCodeGen
import com.artspb.composescope.feature.module1.modifierorder.ModifierOrderState
import com.artspb.composescope.feature.module1.modifierorder.ModifierPreset
import com.artspb.composescope.feature.module1.modifierorder.ModifierStepType
import com.artspb.composescope.feature.module1.text.TextLabCodeGen
import com.artspb.composescope.feature.module1.text.TextLabState
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class Module1LabsTest {

    @Test
    fun modifierOrderReorderingChangesGeneratedCodeOrder() {
        val outer = ModifierOrderState().applyPreset(ModifierPreset.OUTER_PADDING)
        val inner = ModifierOrderState().applyPreset(ModifierPreset.INNER_PADDING)

        val outerCode = ModifierOrderCodeGen.generate(outer)
        val innerCode = ModifierOrderCodeGen.generate(inner)

        assertTrue(outerCode.indexOf(".padding(") < outerCode.indexOf(".background("))
        assertTrue(innerCode.indexOf(".background(") < innerCode.indexOf(".padding("))
        assertEquals(ModifierPreset.INNER_PADDING, inner.activePreset)

        val bgBeforeClip = outer.applyPreset(ModifierPreset.BG_BEFORE_CLIP)
        val bgBeforeClipCode = ModifierOrderCodeGen.generate(bgBeforeClip)
        assertTrue(bgBeforeClipCode.indexOf(".background(") < bgBeforeClipCode.indexOf(".clip("))

        val moved = outer.moveStep(1, +1)
        assertEquals(ModifierStepType.PADDING, moved.steps[2].type)
        assertEquals(null, moved.activePreset)
    }

    @Test
    fun layoutPlaygroundGeneratesColumnRowAndBoxCode() {
        val colCode = LayoutPlaygroundCodeGen.generate(
            LayoutPlaygroundState(container = LayoutContainerType.COLUMN, useWeights = true)
        )
        assertTrue(colCode.contains("Column("))
        assertTrue(colCode.contains(".weight("))

        val rowCode = LayoutPlaygroundCodeGen.generate(
            LayoutPlaygroundState(container = LayoutContainerType.ROW)
        )
        assertTrue(rowCode.contains("Row("))
        assertTrue(rowCode.contains("horizontalArrangement"))

        val boxCode = LayoutPlaygroundCodeGen.generate(
            LayoutPlaygroundState(container = LayoutContainerType.BOX, useMatchParentSize = true)
        )
        assertTrue(boxCode.contains("Box("))
        assertTrue(boxCode.contains("matchParentSize()"))
    }

    @Test
    fun textLabSupportsAnnotatedStringMode() {
        val plain = TextLabCodeGen.generate(TextLabState(useAnnotatedString = false))
        val styled = TextLabCodeGen.generate(TextLabState(useAnnotatedString = true))

        assertTrue(plain.contains("Text("))
        assertTrue(styled.contains("buildAnnotatedString"))
        assertTrue(styled.contains("SpanStyle"))
    }

    @Test
    fun imageAndIconLabGeneratesCodeForBothTabs() {
        val imgCode = ImageIconLabCodeGen.generate(
            ImageIconLabState(
                activeTab = ImageLabTab.IMAGE,
                contentScale = ContentScaleOption.CROP,
                useColorFilter = true
            )
        )
        assertTrue(imgCode.contains("ContentScale.Crop"))
        assertTrue(imgCode.contains("ColorFilter.tint"))

        val iconCode = ImageIconLabCodeGen.generate(
            ImageIconLabState(activeTab = ImageLabTab.ICON, iconSizeDp = 64)
        )
        assertTrue(iconCode.contains("Icon("))
        assertTrue(iconCode.contains("64.dp"))
    }

    @Test
    fun buttonGalleryGeneratesCodeForVariants() {
        val fabCode = ButtonGalleryCodeGen.generate(
            ButtonGalleryState(variant = ButtonVariant.EXTENDED_FAB, accent = ButtonAccentOption.SECONDARY)
        )
        assertTrue(fabCode.contains("ExtendedFloatingActionButton("))
        assertTrue(fabCode.contains("MaterialTheme.colorScheme.secondary"))
    }

    @Test
    fun catalogSearchMatchesBothLanguagesAndKeywords() {
        val module1 = CatalogRepository.modules.first()
        assertEquals(5, module1.topics.size)
        assertTrue(module1.topics.any { it.matchesQuery("ripple") })
        assertTrue(module1.topics.any { it.matchesQuery("вёрстка") })
        assertTrue(module1.topics.any { it.matchesQuery("ContentScale") })
    }
}
