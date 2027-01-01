<p align="center">
  🌐 <a href="README.md">English</a> &nbsp;|&nbsp; <strong>Русский</strong>
</p>

<p align="center">
  <img src="docs/assets/banner.jpg" alt="ComposeScope — Интерактивный визуальный тренажёр Jetpack Compose (Android & Web)" width="100%" />
</p>

<p align="center">
  <strong>Интерактивный визуальный тренажёр-песочница для изучения Jetpack Compose</strong><br/>
  Написан на 100% Jetpack Compose и Material 3 · Android и Web (Wasm)
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Kotlin-2.2-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Min%20SDK-24-3DDC84?logo=android&logoColor=white" alt="Min SDK 24" />
  <img src="https://img.shields.io/badge/Версия-v1.1.0-0D9488" alt="v1.1.0" />
  <a href="LICENSE">
    <img src="https://img.shields.io/badge/Лицензия-MIT-F59E0B" alt="Лицензия MIT" />
  </a>
  <a href="https://github.com/Artem-SPb/ComposeScope/actions/workflows/ci-release.yml">
    <img src="https://github.com/Artem-SPb/ComposeScope/actions/workflows/ci-release.yml/badge.svg" alt="CI" />
  </a>
</p>

<p align="center">
  <a href="https://artem-spb.github.io/ComposeScope/">
    <img src="https://img.shields.io/badge/Открыть%20в%20браузере-Web%20Demo%20(Wasm)-0D9488?style=for-the-badge&logo=webassembly&logoColor=white" alt="Открыть Web Demo" />
  </a>
  &nbsp;
  <a href="https://github.com/Artem-SPb/ComposeScope/releases/latest">
    <img src="https://img.shields.io/badge/Скачать%20APK-GitHub%20Releases-1D4ED8?style=for-the-badge&logo=android&logoColor=white" alt="Скачать APK" />
  </a>
  &nbsp;
  <a href="docs/USER_GUIDE.ru.md">
    <img src="https://img.shields.io/badge/Открыть-Руководство-475569?style=for-the-badge" alt="Руководство пользователя" />
  </a>
</p>

---

## Концепция продукта

**ComposeScope** создан для визуального изучения Jetpack Compose по формуле:

> **Покрутил → Увидел → Понял → Скопировал код**

Каждый экран лаборатории состоит из трёх синхронизированных частей:
1. **Живая сцена (`PreviewStageBox`)** — закреплена сверху на инженерной сетке с визуальными подсказками (оси, пунктирные границы, счётчики нажатий, пропорции).
2. **Интерактивные контролы** — ползунки, чипы, переключатели, перестановка порядка `Modifier`'ов и готовые пресеты-ловушки.
3. **Живой Kotlin-код (`LiveCodeCard`)** — сниппет с подсветкой синтаксиса, мгновенно меняющийся от любого контрола, + кнопка **Копировать** в один тап.

📖 **Как пользоваться приложением?** Подробная инструкция: **[Руководство пользователя (RU)](docs/USER_GUIDE.ru.md)** | **[User Guide (EN)](docs/USER_GUIDE.md)**.

---

## Как попробовать ComposeScope

Чтобы пользоваться тренажёром, **Android Studio не обязательна**:

| Способ | Для кого | Статус |
|---|---|---|
| 🌐 **[Web-версия в браузере (GitHub Pages)](https://artem-spb.github.io/ComposeScope/)** | Все 19 лабораторий прямо в браузере на **Compose Multiplatform (Wasm)** — без установки! | ✅ Готово (v1.1) |
| 📱 **Готовый APK ([GitHub Releases](https://github.com/Artem-SPb/ComposeScope/releases/latest))** | Для любого Android-смартфона (Android 7.0+) — скачай и установи за 10 секунд | ✅ Доступно в релизах |
| 💻 **Сборка из исходников (Android Studio / Gradle)** | Для разработчиков, которые хотят изучить код, превью или внести PR | ✅ Доступно сейчас |

---

## Ключевые возможности

- **Мгновенная смена языка (`RU` ↔ `EN`)** прямо внутри приложения без перезапуска экрана.
- **Переключение темы (`System / Light / Dark`)** в фирменной палитре Material 3 с сохранением выбора.
- **Трекер прогресса обучения** — отмечай изученные лаборатории и отслеживай общий прогресс в каталоге (хранится в DataStore Preferences).
- **Двуязычный поиск по темам** — ищет по названиям, описаниям и ключевым словам (`padding`, `ripple`, `weight`, `ellipsis`, `ContentScale`, `вёрстка` и др.).
- **Чистая архитектура** — MVVM / Unidirectional Data Flow, типобезопасная Navigation Compose (`kotlinx.serialization`) и понятный manual DI без лишней сложности.

---

## Программа и дорожная карта

| Модуль | Лаборатории | Версия | Статус |
|---|---|---|---|
| **1. Основы и вёрстка** | `Modifier Order Lab`, `Column / Row / Box`, `Text Lab`, `Image & Icon Lab`, `Button Gallery` | `v0.1 MVP` | ✅ Готово |
| **2. Списки и Material 3** | `LazyColumn / Row / Grid`, контролы ввода, `Scaffold / BottomSheet / Dialog / Snackbar`, `Material 3 Theme Lab` | `v0.2` | ✅ Готово |
| **3. State и рекомпозиция** | `remember` vs `rememberSaveable` (+ симулятор поворота), `Recomposition Visualizer`, 3 фазы Compose | `v0.2` | ✅ Готово |
| **4. Side-эффекты** | `Side-Effects Live Timeline` (`LaunchedEffect`, `DisposableEffect`, `SideEffect`, `rememberCoroutineScope`) | `v0.2` | ✅ Готово |
| **5. Анимации, жесты и Canvas** | `animate*AsState` (Spring vs Tween), `AnimatedVisibility/Content`, жесты (`pointerInput`), `Canvas Lab` | `v1.0` | ✅ Готово |
| **6. Миграция и практика** | Интерактивная шпаргалка `XML → Compose`, `AndroidView` interop, мини-челленджи «Почини Compose» | `v1.0` | ✅ Готово |
| **Web-версия (Compose Multiplatform / Wasm)** | Все 19 лабораторий в браузере на GitHub Pages с сохранением прогресса в `localStorage` | `v1.1` | ✅ Готово |

---

## Что доступно в `v1.0.0` (все 6 модулей, 19 интерактивных лабораторий)

### Модуль 1 — Основы и вёрстка
- **Modifier Order Lab** — меняй порядок `size`, `padding`, `clip`, `background`, `border` и `clickable` стрелками ↑ / ↓, проверяй 6 классических пресетов-ловушек и зону ripple.
- **Column / Row / Box Playground** — визуальные стрелки **Main Axis** и **Cross Axis**, 3×3 сетка `Box`, `Arrangement`, `Alignment`, `Modifier.weight()` и `matchParentSize()`.
- **Text Lab** — регулируемая ширина с пунктирной рамкой, перенос строк, `TextOverflow.Ellipsis` и `buildAnnotatedString` (`SpanStyle`).
- **Image & Icon Lab** — все 7 режимов `ContentScale` на процедурной 16:9 иллюстрации с угловыми маркерами и контрольным кругом, плюс `clip`, `alpha`, `ColorFilter.tint` и вкладка `Icon`.
- **Button Gallery** — все 8 кнопок Material 3 с настройкой формы, акцента, отступов и подсказками по гайдлайнам M3.

### Модуль 2 — Списки и Material 3
- **LazyColumn / Row / Grid** — сравнение `contentPadding` против `Modifier.padding()` с пунктирной границей обрезки, `GridCells.Fixed` vs `Adaptive`, плавный скролл.
- **Контролы ввода** — `OutlinedTextField`/`TextField` (`isError`, маска пароля), `Switch`/`Checkbox`, `Slider`/`RangeSlider` и мультивыбор `FilterChip`.
- **Scaffold, Sheet, Dialog & Snackbar** — переключение слотов `Scaffold` + реальные `Snackbar`, `AlertDialog` и `ModalBottomSheet`.
- **Material 3 Theme Lab** — 5 палитр, локальный Dark-режим, `Shapes` и ползунок `fontScale` (`0.85x–1.60x`).

### Модуль 3 — State и рекомпозиция
- **remember vs rememberSaveable** — две карточки рядом + кнопка «Повернуть экран»: наглядно видно, как `remember` обнуляется, а `rememberSaveable` выживает.
- **Recomposition Visualizer** — мигающие рамки + счётчики `R: N` для сравнения скоупов, `key` в `LazyColumn` и `derivedStateOf`.
- **3 фазы Compose** — живые счётчики `Composition`, `Layout` и `Drawing` для `offset(dp)` vs `offset { }` vs `graphicsLayer { }`.

### Модуль 4 — Side-эффекты
- **Side-Effects Live Timeline** — живая цветная лента событий для `LaunchedEffect`, `DisposableEffect`/`onDispose`, `SideEffect` и `rememberCoroutineScope`.

### Модуль 5 — Анимации, жесты и Canvas
- **Animations Lab** — гонка **Spring vs Tween** (`DampingRatio`, `Stiffness`, `Easing`), а также `AnimatedVisibility` и `AnimatedContent`.
- **Gestures Lab** — визуальные круги в точке касания для `detectTapGestures` (Tap / DoubleTap / LongPress) и перетаскивание 2D / Horizontal с пружинным возвратом.
- **Canvas Lab** — наглядные оси координат `(0,0) → X, Y`, `Shapes`, `Arc / Progress Ring`, `Path / Bezier Wave` и градиенты `Brush`.

### Модуль 6 — Миграция и практика
- **Шпаргалка «XML → Compose»** — 12 самых частых паттернов миграции (`LinearLayout`, `RecyclerView`, `margin`, `GONE`, `ShapeDrawable` и др.) с поиском и готовыми сниппетами.
- **AndroidView Interop** — настоящие `SeekBar`, `RatingBar` и HTML `TextView` внутри Compose с живыми счётчиками `factory` vs `update`.
- **Челленджи «Почини Compose»** — 6 практических задач на поиск реальных багов Jetpack Compose с разбором и исправленным кодом.

---

## Структура проекта

```text
shared/src/
├── commonMain/kotlin/com/artspb/composescope/
│   ├── ComposeScopeRoot.kt     # Общий корень и адаптивная навигация (Android + Web)
│   ├── domain/model/           # AppLanguage, ThemeMode, LabModule, LabTopic
│   ├── data/                   # Интерфейс PreferencesStore и CatalogRepository
│   ├── core/
│   │   ├── i18n/               # AppStrings, StringsRu, StringsEn (все 6 модулей)
│   │   ├── code/               # KotlinSyntaxHighlighter (лёгкий лексер без библиотек)
│   │   ├── platform/           # PlatformServices (Clipboard, SystemBars, Interop)
│   │   └── ui/                 # Тема M3, LabScaffold, PreviewStageBox, LiveCodeCard
│   └── feature/                # HomeScreen + Модули 1–6 (19 интерактивных лабораторий)
├── commonTest/                 # Кроссплатформенные unit-тесты для всех 6 модулей
└── wasmJsMain/                 # ComposeViewport, localStorage, Clipboard, index.html

app/src/main/java/com/artspb/composescope/
├── ComposeScopeApp.kt          # Android Application + DataStore контейнер
├── MainActivity.kt             # Edge-to-edge хост Activity
└── AndroidPlatformServices.kt  # DataStore, ClipboardManager, настоящий AndroidView
```

---

## Быстрый старт

### Требования
- Актуальная Android Studio (JDK 17+ / встроенный JBR)
- Android SDK 37 (`minSdk = 24`)

### Сборка и запуск

```bash
git clone https://github.com/Artem-SPb/ComposeScope.git
cd ComposeScope
```

Открой проект в Android Studio и нажми **Run**, либо собери через Gradle:

```bash
# Запуск кроссплатформенных unit-тестов
./gradlew :shared:testAndroidHostTest

# Сборка Android debug APK
./gradlew :app:assembleDebug

# Локальный запуск Web/Wasm в браузере
./gradlew :shared:wasmJsBrowserDevelopmentRun

# Production-сборка Web/Wasm для хостинга
./gradlew :shared:wasmJsBrowserDistribution
```

В Windows PowerShell:

```powershell
.\gradlew.bat testDebugUnitTest assembleDebug
```

---

## Документация

- 📕 [Руководство пользователя (Русский)](docs/USER_GUIDE.ru.md)
- 📘 [User Guide (English)](docs/USER_GUIDE.md)

---

## Автор и контакты

**Артём Шенин**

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

## Лицензия

Проект распространяется под лицензией **[MIT License](LICENSE)** — код и сниппеты можно свободно изучать, форкать и использовать в своих проектах с указанием авторства.
