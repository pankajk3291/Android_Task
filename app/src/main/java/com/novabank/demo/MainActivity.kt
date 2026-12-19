package com.novabank.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.lifecycle.lifecycleScope
import com.novabank.demo.domain.repository.AuthRepository
import com.novabank.demo.ui.navigation.AppNavGraph
import com.novabank.demo.ui.navigation.Routes
import com.novabank.demo.ui.theme.NovaBankTheme
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject
    lateinit var authRepository: AuthRepository

    private var keepSplashOnScreen = true

    override fun onCreate(savedInstanceState: Bundle?) {
        // Official SplashScreen API: must be installed before super.onCreate()
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState) // Hilt injects authRepository here
        enableEdgeToEdge()

        // Keep the logo visible for a moment on a fresh app start only (not on rotation)
        keepSplashOnScreen = savedInstanceState == null
        splashScreen.setKeepOnScreenCondition { keepSplashOnScreen }
        if (keepSplashOnScreen) {
            lifecycleScope.launch {
                delay(SPLASH_DURATION_MS)
                keepSplashOnScreen = false
            }
        }

        // Mock session: go straight to Home if the user was already logged in
        val startDestination = if (authRepository.isLoggedIn()) Routes.MAIN else Routes.LOGIN

        setContent {
            NovaBankTheme {
                AppNavGraph(startDestination = startDestination)
            }
        }
    }

    private companion object {
        const val SPLASH_DURATION_MS = 1500L
    }
}
