package com.example.u3exam.views

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.u3exam.viewmodels.DisneyViewModel

@Composable
fun DetailScreen(viewModel: DisneyViewModel, id: Int) {
    val state by viewModel.state.collectAsState()
    val character = state.characters.find { it.id == id } ?: state.favorites.find { it.id == id }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        character?.let {
            AsyncImage(model = it.imageUrl, contentDescription = null, modifier = Modifier.size(200.dp))
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = it.name, fontSize = 24.sp)
            Text(text = "ID: ${it.id}")
        } ?: Text("Cargando o no encontrado")
    }
}