<p align="center">
  🌐 <strong>English</strong> &nbsp;|&nbsp; <a href="USER_GUIDE.ru.md">Русский</a>
  &nbsp;&nbsp;•&nbsp;&nbsp;
  <a href="../README.md">← Back to README</a>
</p>

# ComposeScope — User Guide

Welcome to **ComposeScope**! This guide explains how to install and navigate the app, get the most out of every lab screen, and run hands-on visual experiments to build strong Jetpack Compose intuition.

---

## 0. Installing & Running

- **In Your Browser (Zero Install):** Open **[ComposeScope Web Demo](https://artem-spb.github.io/ComposeScope/)** (powered by Compose Multiplatform / Wasm) from any modern desktop or mobile browser.
- **Android Phone (no Android Studio needed):** Open **[GitHub Releases](https://github.com/Artem-SPb/ComposeScope/releases/latest)** on your Android device (Android 7.0+), download the latest `ComposeScope-*.apk`, and install it.
- **Developers:** Clone the repository and press **Run** in Android Studio, or run `./gradlew :app:assembleDebug` / `./gradlew :shared:wasmJsBrowserDevelopmentRun`.

---

## 1. Home Screen (Catalog)

When you launch **ComposeScope**, you land on the main catalog screen:

- **Language Switch (`EN` / `RU`)** — located in the top-right corner of the app bar with a globe icon. The badge always shows the target language you can switch to (`RU` while in English, `EN` while in Russian) and updates instantly without losing your place.
- **Theme Switch** — icon right next to the language button. Cycles through **System → Light → Dark** and saves your choice automatically.
- **Learning Progress Card** — displays how many available labs you have completed and fills the progress bar as you mark topics done.
- **Search Bar** — filters the 6 modules in real time. You can type in English or Russian, or search by Compose API names such as `padding`, `ripple`, `weight`, `ellipsis`, `ContentScale`, or `FAB`.
- **Module List** — All 6 modules (**19 interactive labs**) are fully unlocked in `v1.0.0`, from layout fundamentals to animations, Canvas, XML migration, and bug-fixing challenges.

---

## 2. How Every Lab Screen Works

All labs share the same unified workspace designed around **Tweak → See → Understand → Copy Code**:

1. **Top App Bar**
   - **Back (`←`)** — returns to the catalog.
   - **Reset (`↺`)** — restores all controls in the current lab to their default values.
   - **Mark done / Done (`✓`)** — toggles the completion status of the lab (persisted immediately to your overall progress).
2. **Pinned Preview Stage (Top ~40%)**
   - Always stays visible while you scroll controls below, so every slider move or chip tap gives immediate visual feedback.
   - Displays helpful badges (click counters, dimensions, container type) and visual overlays (dashed bounds, Main/Cross axes).
3. **Three Workspace Tabs (`Theory` | `Settings` | `Code`)**
   - **`Theory`** — concise concept overview and 3 hands-on steps ("Try this right now") with a quick button to jump into Settings. Opens by default on uncompleted labs.
   - **`Settings`** — trap presets, sliders, switches, and chips to manipulate the live preview stage.
   - **`Code`** — full-height `LiveCodeCard` with Kotlin syntax highlighting that updates automatically as you tweak Settings.
4. **LiveCodeCard**
   - Syntax-highlighted Kotlin/Compose code with line numbers, text selection, and horizontal scroll.
   - Tap **Copy** to put the snippet straight onto your clipboard (confirmed with a green **Copied!** state).

---

## 3. Hands-On Experiments (Module 1)

Try these quick experiments to get immediate "aha!" moments in each lab:

### 1.1. Modifier Order Lab
> **Goal:** See why Compose evaluates modifiers strictly top-to-bottom.
1. Tap the **`padding → bg (margin)`** preset, then tap **`bg → padding (inner)`** — watch the blue fill expand right up to the dashed outer container border.
2. Tap **`clickable → padding`** and tap near the outer edge of the dashed box — notice the ripple covers the padding! Switch to **`padding → clickable`** and compare the clickable area.
3. Use the **`↑` / `↓`** buttons next to `.clip(...)` and `.border(...)` to see how clipping affects borders and background corners.

### 1.2. Column / Row / Box Playground
> **Goal:** Internalize `Arrangement` vs `Alignment`, `weight()`, and `Box` layers.
1. Keep **Show axes** enabled. Switch between **`Column`** and **`Row`** and watch how the **Main Axis** (blue, controlled by `Arrangement`) and **Cross Axis** (teal, controlled by `Alignment`) swap directions.
2. Try `SpaceBetween`, `SpaceAround`, and `SpaceEvenly` side by side.
3. Enable **`Modifier.weight()`** and slide Item #1 and Item #2 weights to see proportional sizing in action.
4. Switch to **`Box`**, adjust `contentAlignment` for the main card and `Modifier.align()` for the orange badge, and toggle **`matchParentSize()`** on/off.

### 1.3. Text Lab
> **Goal:** Master text wrapping, truncation, and rich styled spans.
1. Drag **Container width** down to `130.dp` and set **`maxLines = 2`**.
2. Switch between **`Clip`**, **`Ellipsis`**, and **`Visible`** to observe how overflowing text behaves against the dashed container bounds.
3. Turn off **`softWrap`** to see single-line overflow behavior.
4. Toggle **`AnnotatedString (SpanStyle) mode`** to inspect how `buildAnnotatedString` highlights part of a sentence and copy the generated snippet.

### 1.4. Image & Icon Lab (`ContentScale`)
> **Goal:** Never guess `ContentScale` modes again.
1. Look at the procedural 16:9 landscape: it has **white corner brackets** and a **perfect circle in the center**.
2. Make the container narrow (`110×170.dp`) or wide (`260×100.dp`) and cycle through all 7 modes:
   - **`Fit`** — all 4 corner brackets remain visible, letterboxing appears.
   - **`Crop`** — fills the frame cleanly, corner brackets get clipped, center circle stays round.
   - **`FillBounds`** — watch the center circle stretch into an oval!
   - **`Inside` vs `Fit`** — notice `Inside` never scales up beyond source dimensions.
3. Switch to the **`Icon`** tab to test Material Icons, sizes, `tint` tokens, and circular badge containers.

### 1.5. Button Gallery
> **Goal:** Pick the right Material 3 button emphasis and customize its shape & padding.
1. Cycle through all 8 variants (`Filled`, `Filled Tonal`, `Elevated`, `Outlined`, `Text`, `IconButton`, `FAB`, `Extended FAB`) and read the M3 usage hint under the stage.
2. Toggle **Enabled** off to inspect disabled Material 3 states.
3. Try different **Shapes** (`Cut 12dp`, `Rounded 4dp`) and **Color Accents**, then switch to the **`Code`** tab and copy the exact composable call.

---

## 4. Tips & FAQ

- **Does my progress stay saved after closing the app?**  
  Yes — completed labs, selected language, and theme mode are stored locally using Jetpack DataStore.
- **Can I copy the generated code directly into my own Android project?**  
  Yes! Generated snippets use standard Compose Foundation & Material 3 APIs. Just make sure you have the corresponding imports (`androidx.compose.material3.*`, `androidx.compose.foundation.layout.*`, `androidx.compose.ui.unit.dp`, etc.).
- **How do I reset a messy experiment?**  
  Tap the **Reset (`↺`)** icon in the top bar of any lab to return instantly to clean defaults.
