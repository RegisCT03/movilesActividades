package com.example.mynavegation.presentation.NavManager

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mynavegation.presentation.Views.DetailsView
import com.example.mynavegation.presentation.Views.HomeView
import com.example.mynavegation.presentation.Views.LoginView

@Composable
fun NavManager(){
    val navController = rememberNavController()
    NavHost(
        navController = navController,
        startDestination = "Home"
    ){
        composable("Home") {
            HomeView(navController)
        }
        composable("Details") {
            DetailsView(navController)
        }
        composable ("Login"){
            LoginView(navController)
        }
    }
}