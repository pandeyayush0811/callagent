package com.callagent.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.callagent.app.ui.navigation.CallAgentNavHost
import com.callagent.app.ui.theme.CallAgentTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        // System splash (branded, per 03_AppFlow "app logo") shows during cold start,
        // then the in-app Splash route decides Onboarding vs Home.
        installSplashScreen()
        super.onCreate(savedInstanceState)

        setContent {
            CallAgentTheme {
                CallAgentNavHost()
            }
        }
    }
}
