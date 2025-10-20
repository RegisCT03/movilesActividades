package com.example.mynavegation.presentation.Views

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.mynavegation.presentation.Components.NormalButton
import com.example.mynavegation.presentation.Components.CustomIconButton
import com.example.mynavegation.presentation.Components.CustomOutlinedButton
import com.example.mynavegation.presentation.Components.CustomFloatingActionButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeView(navController: NavController){
    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("Titulo")}
            )
        },
        floatingActionButton = {
            CustomFloatingActionButton()
        }
    ) {
        Content(it, navController)
    }
}
@Composable
fun Content(innerPaddingValues: PaddingValues, navController: NavController){
    Column(
        modifier = Modifier
            .padding(innerPaddingValues)
    ) {
        NormalButton("Click 1", onClick = {
            navController.navigate("Details")
        })
        NormalButton("Click 2", onClick = {
            navController.navigate("Details")
        })
        NormalButton("Click 3", onClick = {
            navController.navigate("Details")
        })
        NormalButton("Logout", onClick = {
            navController.navigate("Login")
        })
    }
}