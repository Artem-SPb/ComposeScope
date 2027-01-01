package com.artspb.composescope

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val container = (application as ComposeScopeApp).container
        val platformServices = AndroidPlatformServices(applicationContext)

        setContent {
            ComposeScopeRoot(
                preferencesStore = container.preferencesRepository,
                platformServices = platformServices
            )
        }
    }
}
