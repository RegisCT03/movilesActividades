package com.example.u3exam.views

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.u3exam.viewmodels.DisneyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(viewModel: DisneyViewModel, navController: NavController) {
    val state by viewModel.state.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Mis Favoritos") }) }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(state.favorites) { char ->
                Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                    Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
                        AsyncImage(model = char.imageUrl, contentDescription = null, modifier = Modifier.size(80.dp))
                        Spacer(Modifier.width(8.dp))
                        Text(text = char.name, modifier = Modifier.weight(1f))
                        IconButton(onClick = { viewModel.deleteFavorite(char) }) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color.Black)
                        }
                    }
                }
            }
        }
    }
}