package com.example.zd5_2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.zd5_2.ui.screens.DetailScreen
import com.example.zd5_2.ui.screens.ListScreen

@Composable
fun AppNavHost(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "list") {
        composable("list") {
            ListScreen(navController)
        }
        composable("detail/{productId}") { backStackEntry ->
            val id = backStackEntry.arguments?.getString("productId")?.toInt() ?: 0
            DetailScreen(productId = id, navController = navController)
        }
    }
}