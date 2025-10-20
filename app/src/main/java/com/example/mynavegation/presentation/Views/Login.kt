package com.example.mynavegation.presentation.Views

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.mynavegation.presentation.Components.NormalButton

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginView(navController: NavController){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {Text("Login")},
            )
        }
    ) {
        LoginContent(it, navController)
    }
}

@Composable
fun LoginContent(innerPaddingValues: PaddingValues, navController: NavController){
    Column(
        modifier = Modifier
            .padding(innerPaddingValues)
    ) {
        Text("Email:")
        Text("Password:")
        NormalButton("Login", onClick = {
            navController.navigate("Home")
        })
    }

}


@Composable
fun CounterContent(){
    var counter by remember { mutableIntStateOf(0) }
    NormalButton("Click", onClick = {
        counter++
    })
    Text("$counter")
}