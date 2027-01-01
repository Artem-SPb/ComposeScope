package com.artspb.composescope.feature.module2to4

import com.artspb.composescope.data.CatalogRepository
import com.artspb.composescope.feature.module2.inputs.InputControlsCodeGen
import com.artspb.composescope.feature.module2.inputs.InputControlsState
import com.artspb.composescope.feature.module2.inputs.InputWidgetType
import com.artspb.composescope.feature.module2.lazylists.GridCellsMode
import com.artspb.composescope.feature.module2.lazylists.LazyContainerType
import com.artspb.composescope.feature.module2.lazylists.LazyListsCodeGen
import com.artspb.composescope.feature.module2.lazylists.LazyListsState
import com.artspb.composescope.feature.module2.lazylists.LazyPaddingMode
import com.artspb.composescope.feature.module2.overlays.ActiveOverlaySnippet
import com.artspb.composescope.feature.module2.overlays.OverlaysCodeGen
import com.artspb.composescope.feature.module2.overlays.OverlaysState
import com.artspb.composescope.feature.module2.theme.ThemeLabCodeGen
import com.artspb.composescope.feature.module2.theme.ThemeLabState
import com.artspb.composescope.feature.module2.theme.ThemePaletteOption
import com.artspb.composescope.feature.module3.phases.ComposePhaseMode
import com.artspb.composescope.feature.module3.phases.PhasesLabCodeGen
import com.artspb.composescope.feature.module3.recomposition.RecompositionLabCodeGen
import com.artspb.composescope.feature.module3.recomposition.RecompositionLabState
import com.artspb.composescope.feature.module3.recomposition.RecompositionScenario
import com.artspb.composescope.feature.module3.state.RememberLabCodeGen
import com.artspb.composescope.feature.module4.sideeffects.SideEffectsCodeGen
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class Module2To4LabsTest {

    @Test
    fun catalogHas13AvailableTopicsAcrossModules1To4() {
        assertEquals(13, CatalogRepository.availableTopicIds.size)
        assertTrue(CatalogRepository.modules[1].isAvailable)
        assertTrue(CatalogRepository.modules[2].isAvailable)
        assertTrue(CatalogRepository.modules[3].isAvailable)
    }

    @Test
    fun lazyListsCodeGenReflectsPaddingModeAndGridCells() {
        val contentPad = LazyListsCodeGen.generate(
            LazyListsState(paddingMode = LazyPaddingMode.CONTENT_PADDING)
        )
        assertTrue(contentPad.contains("contentPadding = PaddingValues("))

        val modPadGrid = LazyListsCodeGen.generate(
            LazyListsState(
                container = LazyContainerType.GRID,
                paddingMode = LazyPaddingMode.MODIFIER_PADDING,
                gridMode = GridCellsMode.ADAPTIVE
            )
        )
        assertTrue(modPadGrid.contains("LazyVerticalGrid("))
        assertTrue(modPadGrid.contains("GridCells.Adaptive"))
        assertTrue(modPadGrid.contains(".padding("))
    }

    @Test
    fun inputControlsGeneratesAllWidgetSnippets() {
        val tf = InputControlsCodeGen.generate(
            InputControlsState(widget = InputWidgetType.TEXT_FIELD, isError = true, passwordMode = true)
        )
        assertTrue(tf.contains("isError = true"))
        assertTrue(tf.contains("PasswordVisualTransformation"))

        val range = InputControlsCodeGen.generate(
            InputControlsState(widget = InputWidgetType.SLIDER, rangeMode = true, sliderSteps = 4)
        )
        assertTrue(range.contains("RangeSlider("))
        assertTrue(range.contains("steps = 4"))
    }

    @Test
    fun overlaysAndThemeLabGenerateValidSnippets() {
        val sheet = OverlaysCodeGen.generate(OverlaysState(lastSnippet = ActiveOverlaySnippet.SHEET))
        assertTrue(sheet.contains("ModalBottomSheet("))

        val theme = ThemeLabCodeGen.generate(
            ThemeLabState(palette = ThemePaletteOption.EMERALD, darkPreview = true, fontScale = 1.4f)
        )
        assertTrue(theme.contains("darkColorScheme"))
        assertTrue(theme.contains("fontScale = 1.40f"))
    }

    @Test
    fun module3And4GeneratorsCoverAllModes() {
        val rem = RememberLabCodeGen.generate(rotationsCount = 3)
        assertTrue(rem.contains("rememberSaveable"))

        val derived = RecompositionLabCodeGen.generate(
            RecompositionLabState(scenario = RecompositionScenario.DERIVED_STATE, optimized = true)
        )
        assertTrue(derived.contains("derivedStateOf"))

        val drawPhase = PhasesLabCodeGen.generate(ComposePhaseMode.DRAW)
        assertTrue(drawPhase.contains("graphicsLayer"))

        val fx = SideEffectsCodeGen.generate(userId = 2, isMounted = true)
        assertTrue(fx.contains("LaunchedEffect(userId)"))
        assertTrue(fx.contains("DisposableEffect(userId)"))
        assertTrue(fx.contains("onDispose"))
        assertTrue(fx.contains("SideEffect"))
    }
}
