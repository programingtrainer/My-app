package com.foodies.app.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.foodies.app.ui.screens.HomeScreen
import com.foodies.app.ui.screens.LoginScreen
import com.foodies.app.ui.screens.OnboardingScreen
import com.foodies.app.ui.screens.RestaurantScreen
import com.foodies.app.ui.screens.SignupScreen
import com.foodies.app.ui.screens.SplashScreen

object Routes {
    const val SPLASH = "splash"
    const val ONBOARDING = "onboarding"
    const val LOGIN = "login"
    const val SIGNUP = "signup"
    const val HOME = "home"
    const val RESTAURANT = "restaurant/{id}"
    fun restaurant(id: String) = "restaurant/$id"
}

@Composable
fun FoodiesNavGraph() {
    val nav = rememberNavController()
    NavHost(navController = nav, startDestination = Routes.SPLASH) {
        composable(Routes.SPLASH) {
            SplashScreen(onDone = { nav.navigate(Routes.ONBOARDING) { popUpTo(Routes.SPLASH) { inclusive = true } } })
        }
        composable(Routes.ONBOARDING) {
            OnboardingScreen(onFinish = { nav.navigate(Routes.LOGIN) { popUpTo(Routes.ONBOARDING) { inclusive = true } } })
        }
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoggedIn = { nav.navigate(Routes.HOME) { popUpTo(Routes.LOGIN) { inclusive = true } } },
                onSignup = { nav.navigate(Routes.SIGNUP) }
            )
        }
        composable(Routes.SIGNUP) {
            SignupScreen(
                onSignedUp = { nav.navigate(Routes.HOME) { popUpTo(Routes.LOGIN) { inclusive = true } } },
                onBack = { nav.popBackStack() }
            )
        }
        composable(Routes.HOME) {
            HomeScreen(
                onOpen = { nav.navigate(Routes.restaurant(it)) },
                onLogout = { nav.navigate(Routes.LOGIN) { popUpTo(Routes.HOME) { inclusive = true } } }
            )
        }
        composable(Routes.RESTAURANT, arguments = listOf(navArgument("id") { type = NavType.StringType })) { entry ->
            RestaurantScreen(id = entry.arguments?.getString("id").orEmpty(), onBack = { nav.popBackStack() })
        }
    }
}
