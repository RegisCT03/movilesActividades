package com.example.u3exam.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.u3exam.viewmodels.DisneyViewModel
import com.example.u3exam.views.DetailScreen
import com.example.u3exam.views.FavoritesScreen
import com.example.u3exam.views.SearchScreen
import com.example.u3exam.views.SplashScreen

@Composable
fun NavManager(viewModel: DisneyViewModel) {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(navController)
        }
        composable("home") {
            SearchScreen(viewModel, navController)
        }
        composable("favorites") {
            FavoritesScreen(viewModel, navController)
        }
        composable(
            "detail/{id}",
            arguments = listOf(navArgument("id") { type = NavType.IntType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            DetailScreen(viewModel, id)
        }
    }
}