package com.artspb.composescope.feature.module5to6

import com.artspb.composescope.data.CatalogRepository
import com.artspb.composescope.feature.module5.animations.AnimationLabMode
import com.artspb.composescope.feature.module5.animations.AnimationsCodeGen
import com.artspb.composescope.feature.module5.animations.AnimationsState
import com.artspb.composescope.feature.module5.canvas.CanvasDrawMode
import com.artspb.composescope.feature.module5.canvas.CanvasLabCodeGen
import com.artspb.composescope.feature.module5.canvas.CanvasLabState
import com.artspb.composescope.feature.module5.gestures.GestureLabMode
import com.artspb.composescope.feature.module5.gestures.GesturesCodeGen
import com.artspb.composescope.feature.module5.gestures.GesturesState
import com.artspb.composescope.feature.module6.challenges.FixComposeRepository
import com.artspb.composescope.feature.module6.cheatsheet.CheatCategory
import com.artspb.composescope.feature.module6.cheatsheet.XmlCheatsheetRepository
import com.artspb.composescope.feature.module6.interop.AndroidViewCodeGen
import com.artspb.composescope.feature.module6.interop.AndroidViewState
import com.artspb.composescope.feature.module6.interop.InteropWidgetOption
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class Module5To6LabsTest {

    @Test
    fun allSixModulesAnd19LabsAreAvailableInV1() {
        assertEquals(6, CatalogRepository.modules.size)
        assertTrue(CatalogRepository.modules.all { it.isAvailable })
        assertEquals(19, CatalogRepository.availableTopicIds.size)
    }

    @Test
    fun animationsAndGesturesCodeGenCoverBothModes() {
        val race = AnimationsCodeGen.generate(AnimationsState(mode = AnimationLabMode.RACE))
        assertTrue(race.contains("spring("))
        assertTrue(race.contains("tween("))

        val vis = AnimationsCodeGen.generate(AnimationsState(mode = AnimationLabMode.VISIBILITY, useScale = true))
        assertTrue(vis.contains("AnimatedVisibility"))
        assertTrue(vis.contains("scaleIn()"))

        val tap = GesturesCodeGen.generate(GesturesState(mode = GestureLabMode.TAP))
        assertTrue(tap.contains("detectTapGestures"))

        val horiz = GesturesCodeGen.generate(GesturesState(mode = GestureLabMode.DRAG, lockHorizontal = true))
        assertTrue(horiz.contains("Orientation.Horizontal"))
    }

    @Test
    fun canvasCodeGenHandlesModes() {
        val arc = CanvasLabCodeGen.generate(CanvasLabState(mode = CanvasDrawMode.ARC, sweepAngle = 180))
        assertTrue(arc.contains("drawArc("))
        assertTrue(arc.contains("180f"))

        val path = CanvasLabCodeGen.generate(CanvasLabState(mode = CanvasDrawMode.BEZIER_PATH))
        assertTrue(path.contains("cubicTo("))
    }

    @Test
    fun xmlCheatsheetSearchAndInteropCodeGenWork() {
        val recycler = XmlCheatsheetRepository.items.filter { it.matches("RecyclerView", CheatCategory.ALL) }
        assertEquals(1, recycler.size)
        assertEquals("LazyColumn / LazyRow", recycler.first().composeName)

        val ruSearch = XmlCheatsheetRepository.items.filter { it.matches("отступ", CheatCategory.LAYOUT) }
        assertTrue(ruSearch.isNotEmpty())

        val ratingCode = AndroidViewCodeGen.generate(AndroidViewState(widget = InteropWidgetOption.RATING_BAR))
        assertTrue(ratingCode.contains("RatingBar(context)"))
        assertTrue(ratingCode.contains("AndroidView("))
    }

    @Test
    fun fixComposeChallengesAreValidAndUnique() {
        val list = FixComposeRepository.challenges
        assertEquals(6, list.size)
        assertEquals(list.size, list.map { it.id }.toSet().size)
        list.forEach { ch ->
            assertEquals(3, ch.optionsRu.size)
            assertEquals(3, ch.optionsEn.size)
            assertTrue(ch.correctIndex in 0..2)
        }
    }
}
