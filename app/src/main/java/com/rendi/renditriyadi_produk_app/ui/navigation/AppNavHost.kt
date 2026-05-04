package com.rendi.renditriyadi_produk_app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.rendi.renditriyadi_produk_app.viewmodel.ProductViewModel
import com.rendi.renditriyadi_produk_app.ui.screens.SplashScreen
import com.rendi.renditriyadi_produk_app.ui.screens.DashboardScreen
import com.rendi.renditriyadi_produk_app.ui.screens.ProductFormScreen

@Composable
fun AppNavHost(navController: NavHostController, viewModel: ProductViewModel) {
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(onNavigateToDashboard = {
                navController.navigate("dashboard") {
                    popUpTo("splash") { inclusive = true }
                }
            })
        }
        composable("dashboard") {
            DashboardScreen(navController, viewModel)
        }
        composable("add_product") {
            ProductFormScreen(navController, viewModel, null)
        }
        composable(
            "edit_product/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id")
            ProductFormScreen(navController, viewModel, id)
        }
    }
}
