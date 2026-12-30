package com.example.e_commerce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import com.example.e_commerce.core.ui.theme.EcommerceTheme
import com.example.e_commerce.feature.auth.presentation.pages.CreateAccountScreen
import com.example.e_commerce.feature.auth.presentation.pages.LoginScreen
import com.example.e_commerce.feature.home.presentation.pages.LayoutScreen
import com.example.e_commerce.feature.splash.SplashScreen
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            EcommerceTheme {
                EcommerceApp()
            }
        }
    }
}

private enum class AppStage {
    SPLASH,
    LOGIN,
    CREATE_ACCOUNT,
    LAYOUT,
}


@PreviewScreenSizes
@Composable
fun EcommerceApp() {
    var stage by rememberSaveable { mutableStateOf(AppStage.SPLASH) }

    LaunchedEffect(Unit) {
        delay(1_500.milliseconds)
        stage = AppStage.LOGIN
    }

    when (stage) {
        AppStage.SPLASH -> SplashScreen()
        AppStage.LOGIN -> LoginScreen(
            onCreateAccount = { stage = AppStage.CREATE_ACCOUNT },
            onLoginSuccess = { stage = AppStage.LAYOUT },
        )
        AppStage.CREATE_ACCOUNT -> CreateAccountScreen(
            onBackToLogin = { stage = AppStage.LOGIN },
            onRegisterSuccess = { stage = AppStage.LAYOUT },
        )
        AppStage.LAYOUT -> LayoutScreen()
    }
}


