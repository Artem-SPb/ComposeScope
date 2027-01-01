<p align="center">
  🌐 <strong>English</strong> &nbsp;|&nbsp; <a href="README.ru.md">Русский</a>
</p>

<p align="center">
  <img src="docs/assets/banner.jpg" alt="ComposeScope — Interactive Jetpack Compose Sandbox (Android & Web)" width="100%" />
</p>

<p align="center">
  <strong>Interactive visual sandbox for learning Jetpack Compose</strong><br/>
  Built 100% with Jetpack Compose &amp; Material 3 · Android &amp; Web (Wasm)
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.2-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Min%20SDK-24-3DDC84?logo=android&logoColor=white" alt="Min SDK 24" />
  <img src="https://img.shields.io/badge/Version-v1.1.0-0D9488" alt="v1.1.0" />
  <a href="LICENSE">
    <img src="https://img.shields.io/badge/License-MIT-F59E0B" alt="MIT License" />
  </a>
  <a href="https://github.com/Artem-SPb/ComposeScope/actions/workflows/ci-release.yml">
    <img src="https://github.com/Artem-SPb/ComposeScope/actions/workflows/ci-release.yml/badge.svg" alt="CI" />
  </a>
</p>

<p align="center">
  <a href="https://artem-spb.github.io/ComposeScope/">
    <img src="https://img.shields.io/badge/Try%20Live-Web%20Demo%20(Wasm)-0D9488?style=for-the-badge&logo=webassembly&logoColor=white" alt="Try Live Web Demo" />
  </a>
  &nbsp;
  <a href="https://github.com/Artem-SPb/ComposeScope/releases/latest">
    <img src="https://img.shields.io/badge/Download%20APK-GitHub%20Releases-1D4ED8?style=for-the-badge&logo=android&logoColor=white" alt="Download APK" />
  </a>
  &nbsp;
  <a href="docs/USER_GUIDE.md">
    <img src="https://img.shields.io/badge/Read-User%20Guide-475569?style=for-the-badge" alt="User Guide" />
  </a>
</p>

---

## Core Concept

**ComposeScope** is designed for visual learners around a simple loop:

> **Tweak → See → Understand → Copy Code**

Every interactive lab screen combines three synchronized parts:
1. **Live Preview Stage** — pinned at the top over an engineering grid with visual guides (axes, bounds, tap counters, aspect ratios).
2. **Interactive Controls** — sliders, chips, switches, modifier chain reordering, and classic pitfall presets.
3. **Live Kotlin Code (`LiveCodeCard`)** — syntax-highlighted Jetpack Compose snippet that updates on every tweak, with one-tap **Copy**.

📖 **New here?** Read the step-by-step **[User Guide (EN)](docs/USER_GUIDE.md)** | **[Руководство пользователя (RU)](docs/USER_GUIDE.ru.md)**.

---

## How to Try ComposeScope

You do **not** need Android Studio just to use the sandbox:

| Way to Try | Who It's For | Status |
|---|---|---|
| 🌐 **[Live Web Demo (GitHub Pages)](https://artem-spb.github.io/ComposeScope/)** | Try all 19 interactive labs straight in your browser via **Compose Multiplatform (Wasm)** — zero installation! | ✅ Ready (v1.1) |
| 📱 **Android APK ([GitHub Releases](https://github.com/Artem-SPb/ComposeScope/releases/latest))** | Anyone with an Android phone (Android 7.0+) — download & install in seconds | ✅ Available with releases |
| 💻 **Build from Source (Android Studio / Gradle)** | Developers exploring the codebase, previews, or contributing | ✅ Available now |

---

## Highlights

- **Instant In-App Localization (`RU` ↔ `EN`)** — switches language on the fly without restarting the Activity.
- **Theme Switcher** — cycles between `System`, `Light`, and `Dark` Material 3 themes with persisted preferences.
- **Learning Progress Tracker** — mark labs as completed and track your progress across the catalog (saved via DataStore Preferences).
- **Bilingual Instant Search** — search topics by title, description, or Compose keywords (`padding`, `ripple`, `weight`, `ellipsis`, `ContentScale`, etc.) in either language.
- **Clean Architecture** — MVVM / Unidirectional Data Flow, type-safe Navigation Compose routes (`kotlinx.serialization`), and clean manual DI without unnecessary boilerplate.

---

## Curriculum & Roadmap

| Module | Labs | Target | Status |
|---|---|---|---|
| **1. Basics & Layout** | `Modifier Order Lab`, `Column / Row / Box`, `Text Lab`, `Image & Icon Lab`, `Button Gallery` | `v0.1 MVP` | ✅ Ready |
| **2. Lists & Material 3** | `LazyColumn / Row / Grid`, Input Controls, `Scaffold / BottomSheet / Dialog / Snackbar`, `Material 3 Theme Lab` | `v0.2` | ✅ Ready |
| **3. State & Recomposition** | `remember` vs `rememberSaveable` (+ rotation simulator), `Recomposition Visualizer`, 3 Phases of Compose | `v0.2` | ✅ Ready |
| **4. Side-Effects** | `Side-Effects Live Timeline` (`LaunchedEffect`, `DisposableEffect`, `SideEffect`, `rememberCoroutineScope`) | `v0.2` | ✅ Ready |
| **5. Animations, Gestures & Canvas** | `animate*AsState` (Spring vs Tween), `AnimatedVisibility/Content`, Gestures (`pointerInput`), `Canvas Lab` | `v1.0` | ✅ Ready |
| **6. Migration & Practice** | Interactive `XML → Compose` cheatsheet, `AndroidView` interop, *"Fix Compose"* mini-challenges | `v1.0` | ✅ Ready |
| **Web Demo (Compose Multiplatform / Wasm)** | Full 19-lab browser sandbox deployed on GitHub Pages with `localStorage` persistence | `v1.1` | ✅ Ready |

---

## What's Inside (`v1.0.0` — All 6 Modules, 19 Interactive Labs)

### Module 1 — Basics & Layout
- **Modifier Order Lab** — reorder `size`, `padding`, `clip`, `background`, `border`, and `clickable` step by step, test 6 classic trap presets, and observe real ripple boundaries.
- **Column / Row / Box Playground** — switch containers with live **Main Axis** & **Cross Axis** arrows (or 3×3 `Box` guides), explore `Arrangement`, `Alignment`, `Modifier.weight()`, and `matchParentSize()`.
- **Text Lab** — adjust container width with dashed bounds to trigger wrapping and `TextOverflow.Ellipsis`, tweak typography, and toggle `buildAnnotatedString` (`SpanStyle`).
- **Image & Icon Lab** — compare all 7 `ContentScale` modes using a procedural 16:9 test landscape with corner markers and an aspect-check circle, plus `clip`, `alpha`, `ColorFilter.tint`, and an `Icon` playground.
- **Button Gallery** — explore all 8 Material 3 buttons with custom shapes, accents, padding, and M3 usage tips.

### Module 2 — Lists & Material 3
- **LazyColumn / Row / Grid** — compare `contentPadding` vs `Modifier.padding()` with a live dashed clipping guide, `GridCells.Fixed` vs `Adaptive`, and smooth scrolling.
- **Input Controls** — `OutlinedTextField`/`TextField` (`isError`, password mask), `Switch`/`Checkbox`, `Slider`/`RangeSlider`, and multi-select `FilterChip`.
- **Scaffold, Sheet, Dialog & Snackbar** — toggle Scaffold slots live and trigger real Material 3 `Snackbar`, `AlertDialog`, and `ModalBottomSheet` overlays.
- **Material 3 Theme Lab** — swap 5 color palettes, local dark mode, `Shapes`, and `fontScale` (`0.85x–1.60x`) in real time.

### Module 3 — State & Recomposition
- **remember vs rememberSaveable** — side-by-side cards inside a simulated rotating screen so you literally see `remember` reset while `rememberSaveable` survives.
- **Recomposition Visualizer** — flashing borders & live `R: N` counters comparing unoptimized vs optimized Scopes, `LazyColumn` `key`, and `derivedStateOf`.
- **3 Phases of Compose** — live counters for `Composition`, `Layout`, and `Drawing` comparing `offset(dp)` vs `offset { }` vs `graphicsLayer { }`.

### Module 4 — Side-Effects
- **Side-Effects Live Timeline** — real-time color-coded event feed for `LaunchedEffect`, `DisposableEffect`/`onDispose`, `SideEffect`, and `rememberCoroutineScope`.

### Module 5 — Animations, Gestures & Canvas
- **Animations Lab** — side-by-side **Spring vs Tween** race (`DampingRatio`, `Stiffness`, `Easing`), plus `AnimatedVisibility` and `AnimatedContent`.
- **Gestures Lab** — live touch ripple markers for `detectTapGestures` (Tap / DoubleTap / LongPress) and 2D/horizontal `Drag` with optional spring return.
- **Canvas Lab** — visible `(0,0) → X, Y` coordinate axes with `Shapes`, `Arc / Progress Ring`, `Path / Bezier Wave`, and `Brush` gradients.

### Module 6 — Migration & Practice
- **XML → Compose Cheatsheet** — searchable 12-pattern side-by-side guide (`LinearLayout`, `RecyclerView`, `margin`, `GONE`, `ShapeDrawable`, etc.) with instant copyable Compose snippets.
- **AndroidView Interop** — real `SeekBar`, `RatingBar`, and HTML `TextView` embedded inside Compose with live `factory` vs `update` call counters.
- **'Fix Compose' Challenges** — 6 interactive real-world Jetpack Compose bug challenges with instant feedback, explanations, and clean fixes.

---

## Project Structure

```text
shared/src/
├── commonMain/kotlin/com/artspb/composescope/
│   ├── ComposeScopeRoot.kt     # Shared root & adaptive navigation (Android + Web)
│   ├── domain/model/           # AppLanguage, ThemeMode, LabModule, LabTopic
│   ├── data/                   # PreferencesStore interface, CatalogRepository
│   ├── core/
│   │   ├── i18n/               # AppStrings, StringsRu, StringsEn (all 6 modules)
│   │   ├── code/               # KotlinSyntaxHighlighter (zero-dependency lexer)
│   │   ├── platform/           # PlatformServices (Clipboard, SystemBars, Interop)
│   │   └── ui/                 # M3 theme, LabScaffold, PreviewStageBox, LiveCodeCard
│   └── feature/                # HomeScreen + Modules 1–6 (19 interactive labs)
├── commonTest/                 # Cross-platform unit tests for all 6 modules
└── wasmJsMain/                 # ComposeViewport, localStorage, Clipboard, index.html

app/src/main/java/com/artspb/composescope/
├── ComposeScopeApp.kt          # Android Application + DataStore container
├── MainActivity.kt             # Edge-to-edge Activity host
└── AndroidPlatformServices.kt  # DataStore, ClipboardManager, real AndroidView interop
```

---

## Getting Started

### Requirements
- Android Studio (latest stable / Narwhal+ with JDK 17+ / JBR)
- Android SDK 37 (`minSdk = 24`)

### Build & Run

```bash
git clone https://github.com/Artem-SPb/ComposeScope.git
cd ComposeScope
```

Open the project in Android Studio and click **Run**, or build via Gradle CLI:

```bash
# Run cross-platform unit tests
./gradlew :shared:testAndroidHostTest

# Assemble Android debug APK
./gradlew :app:assembleDebug

# Run Web/Wasm dev server locally
./gradlew :shared:wasmJsBrowserDevelopmentRun

# Build production Web/Wasm bundle
./gradlew :shared:wasmJsBrowserDistribution
```

On Windows PowerShell:

```powershell
.\gradlew.bat testDebugUnitTest assembleDebug
```

---

## Documentation

- 📘 [User Guide (English)](docs/USER_GUIDE.md)
- 📕 [Руководство пользователя (Русский)](docs/USER_GUIDE.ru.md)

---

## Author & Contacts

**Artem Shenin**

<p>
  <a href="https://github.com/Artem-SPb">
    <img src="https://img.shields.io/badge/GitHub-Artem--SPb-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub" />
  </a>
  &nbsp;
  <a href="https://t.me/the_sun34">
    <img src="https://img.shields.io/badge/Telegram-@the__sun34-26A5E4?style=for-the-badge&logo=telegram&logoColor=white" alt="Telegram" />
  </a>
  &nbsp;
  <a href="https://www.linkedin.com/in/artemshenin/">
    <img src="https://img.shields.io/badge/LinkedIn-artemshenin-0A66C2?style=for-the-badge&logo=linkedin&logoColor=white" alt="LinkedIn" />
  </a>
</p>

---

## License

This project is licensed under the **[MIT License](LICENSE)** — feel free to learn from it, fork it, and reuse the code snippets in your own apps.
