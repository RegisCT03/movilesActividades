package com.example.u3exam.views

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.u3exam.models.DisneyCharacter
import com.example.u3exam.viewmodels.DisneyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(viewModel: DisneyViewModel, navController: NavController) {
    val state by viewModel.state.collectAsState()
    var query by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Disney Wiki") },
                actions = {
                    IconButton(onClick = { navController.navigate("favorites") }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favoritos", tint = Color.Red)
                    }
                })
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding)) {
            OutlinedTextField(
                value = query,
                onValueChange = {
                    query = it
                    if (query.isNotEmpty()) viewModel.searchCharacter(query)
                },
                label = { Text("Buscar personaje") },
                leadingIcon = { Icon(Icons.Default.Search, "") },
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            )

            LazyColumn {
                itemsIndexed(state.characters) { index, char ->

                    if (index >= state.characters.size - 1 && query.isEmpty()) {
                        viewModel.fetchCharacters()
                    }

                    CharacterItem(
                        character = char,
                        isFav = state.favorites.any { it.id == char.id },
                        onFavClick = { viewModel.toggleFavorite(char) },
                        onClick = { navController.navigate("detail/${char.id}") }
                    )
                }

                if (state.isLoading && state.characters.isNotEmpty()) {
                    item {
                        Box(
                            modifier = Modifier.fillMaxWidth().padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }
            }

            if (state.isLoading && state.characters.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
        }
    }
}

@Composable
fun CharacterItem(character: DisneyCharacter, isFav: Boolean, onFavClick: () -> Unit, onClick: () -> Unit) {
    Card(modifier = Modifier.fillMaxWidth().padding(8.dp).clickable { onClick() }) {
        Row(modifier = Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            AsyncImage(model = character.imageUrl, contentDescription = null, modifier = Modifier.size(80.dp))
            Spacer(Modifier.width(8.dp))
            Text(text = character.name, modifier = Modifier.weight(1f))
            IconButton(onClick = onFavClick) {
                Icon(
                    imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Fav",
                    tint = if (isFav) Color.Red else Color.Gray
                )
            }
        }
    }
}