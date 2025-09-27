package org.megamind.yanguphar.ui.navigation

import androidx.compose.material3.adaptive.currentWindowAdaptiveInfo

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.window.core.layout.WindowSizeClass
import org.megamind.yanguphar.ui.screen.splash.SplashScreen
import org.megamind.yanguphar.ui.screen.auth.SignInScreen
import org.megamind.yanguphar.ui.screen.main.MainScreen


@Composable
fun MyNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    windowSizeClass: WindowSizeClass = currentWindowAdaptiveInfo().windowSizeClass
) {

    NavHost(
        navController = navController,
        startDestination = Routes.SPLASH.name,
        modifier = modifier
    ) {


        composable(Routes.SPLASH.name) {

            SplashScreen(modifier = modifier, navigaToLogin = {
                navController.navigate(Routes.LOGIN.name) {
                    popUpTo(Routes.SPLASH.name) {
                        inclusive = true
                    }
                }
            })

        }
        composable(Routes.LOGIN.name) {

            SignInScreen(
                windowSizeClass = windowSizeClass,
                navigateToHome = {
                    navController.navigate(Routes.MAIN.name)
                }

            )

        }

        composable(Routes.MAIN.name) {
            MainScreen()
        }

    }

}