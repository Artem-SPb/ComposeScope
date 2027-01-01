// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.kmp.library) apply false
    alias(libs.plugins.kotlin.multiplatform) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.compose.multiplatform) apply false
}

// В Gradle 9.x задача сохранения yarn.lock падает, если файл ещё не создан на первом прогоне.
tasks.matching { it.name == "kotlinWasmStoreYarnLock" }.configureEach {
    enabled = false
}
