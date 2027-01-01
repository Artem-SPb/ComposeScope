package com.artspb.composescope.domain.model

/**
 * Язык интерфейса внутри приложения.
 * Переключается мгновенно без перезапуска Activity.
 */
enum class AppLanguage(val code: String, val badge: String) {
    RU("ru", "RU"),
    EN("en", "EN");

    fun toggle(): AppLanguage = if (this == RU) EN else RU

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: RU
    }
}

/**
 * Режим оформления приложения.
 */
enum class ThemeMode(val key: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    fun next(): ThemeMode = when (this) {
        SYSTEM -> LIGHT
        LIGHT -> DARK
        DARK -> SYSTEM
    }

    companion object {
        fun fromKey(key: String?): ThemeMode =
            entries.firstOrNull { it.key == key } ?: SYSTEM
    }
}
