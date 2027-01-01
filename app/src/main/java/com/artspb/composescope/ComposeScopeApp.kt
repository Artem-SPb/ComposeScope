package com.artspb.composescope

import android.app.Application
import com.artspb.composescope.data.PreferencesRepository

/**
 * Простой контейнер зависимостей (manual DI).
 * Без лишней магии — легко читать и расширять в следующих версиях.
 */
class AppContainer(application: Application) {
    val preferencesRepository: PreferencesRepository by lazy {
        PreferencesRepository(application.applicationContext)
    }
}

class ComposeScopeApp : Application() {
    lateinit var container: AppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = AppContainer(this)
    }
}
