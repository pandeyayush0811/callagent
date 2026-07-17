package com.callagent.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.callagent.app.ui.home.HomeScreen
import com.callagent.app.ui.onboarding.OnboardingScreen
import com.callagent.app.ui.splash.SplashScreen

/**
 * Navigation graph: Splash → Onboarding → Home (06_Implementation_Plan, Phase 0 item 3).
 * Splash and Onboarding are removed from the back stack once passed —
 * the user should never navigate "back" into them.
 */
@Composable
fun CallAgentNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH
    ) {
        composable(Routes.SPLASH) {
            SplashScreen(
                onNavigate = { route ->
                    navController.navigate(route) {
                        popUpTo(Routes.SPLASH) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.ONBOARDING) {
            OnboardingScreen(
                onOnboardingFinished = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.ONBOARDING) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen()
        }
    }
}
