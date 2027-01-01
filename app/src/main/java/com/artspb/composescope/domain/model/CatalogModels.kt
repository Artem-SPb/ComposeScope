package com.artspb.composescope.domain.model

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Идентификаторы доступных лабораторий (использую их и как ключи прогресса в DataStore).
 */
object LabIds {
    // Модуль 1: Основы и вёрстка
    const val MODIFIER_ORDER = "m1_modifier_order"
    const val LAYOUT_PLAYGROUND = "m1_layout_playground"
    const val TEXT_LAB = "m1_text_lab"
    const val IMAGE_ICON_LAB = "m1_image_icon_lab"
    const val BUTTON_GALLERY = "m1_button_gallery"

    // Модуль 2: Списки и Material 3
    const val LAZY_LISTS = "m2_lazy_lists"
    const val INPUT_CONTROLS = "m2_inputs"
    const val OVERLAYS = "m2_overlays"
    const val THEME_LAB = "m2_theme"

    // Модуль 3: State и рекомпозиция
    const val REMEMBER_LAB = "m3_remember"
    const val RECOMPOSITION_LAB = "m3_recomposition"
    const val PHASES_LAB = "m3_phases"

    // Модуль 4: Side-эффекты
    const val SIDE_EFFECTS = "m4_timeline"

    // Модуль 5: Анимации, жесты и Canvas
    const val ANIMATIONS_LAB = "m5_animations"
    const val GESTURES_LAB = "m5_gestures"
    const val CANVAS_LAB = "m5_canvas"

    // Модуль 6: Миграция и практика
    const val XML_CHEATSHEET = "m6_cheatsheet"
    const val ANDROID_VIEW_INTEROP = "m6_interop"
    const val FIX_CHALLENGES = "m6_challenges"
}

/**
 * Описание одной темы (лаборатории) в каталоге.
 * Заголовок и описание храню на двух языках, чтобы поиск работал и на RU, и на EN.
 */
data class LabTopic(
    val id: String,
    val titleRu: String,
    val titleEn: String,
    val subtitleRu: String,
    val subtitleEn: String,
    val keywords: List<String>,
    val icon: ImageVector,
    val isAvailable: Boolean = true,
    val targetVersion: String? = null
) {
    fun title(lang: AppLanguage): String = if (lang == AppLanguage.RU) titleRu else titleEn
    fun subtitle(lang: AppLanguage): String = if (lang == AppLanguage.RU) subtitleRu else subtitleEn

    fun matchesQuery(query: String): Boolean {
        if (query.isBlank()) return true
        val q = query.trim().lowercase()
        return titleRu.lowercase().contains(q) ||
            titleEn.lowercase().contains(q) ||
            subtitleRu.lowercase().contains(q) ||
            subtitleEn.lowercase().contains(q) ||
            keywords.any { it.lowercase().contains(q) }
    }
}

/**
 * Модуль учебного каталога (всего 6 модулей).
 */
data class LabModule(
    val number: Int,
    val titleRu: String,
    val titleEn: String,
    val descriptionRu: String,
    val descriptionEn: String,
    val topics: List<LabTopic>,
    val targetVersion: String? = null
) {
    val isAvailable: Boolean get() = topics.any { it.isAvailable }

    fun title(lang: AppLanguage): String = if (lang == AppLanguage.RU) titleRu else titleEn
    fun description(lang: AppLanguage): String = if (lang == AppLanguage.RU) descriptionRu else descriptionEn
}
