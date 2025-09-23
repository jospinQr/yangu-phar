package org.megamind.yanguphar.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.megamind.yanguphar.ui.theme.screen.auth.SignInScreen
import org.megamind.yanguphar.ui.theme.screen.main.MainScreen


@Composable
fun MyNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN.name,
        modifier = modifier
    ) {


        composable(Routes.LOGIN.name) {

            SignInScreen(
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