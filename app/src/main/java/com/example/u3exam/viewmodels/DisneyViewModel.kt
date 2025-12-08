package com.example.u3exam.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.u3exam.models.DisneyCharacter
import com.example.u3exam.repositories.DisneyRepository
import com.example.u3exam.state.DisneyState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DisneyViewModel @Inject constructor(
    private val repo: DisneyRepository
) : ViewModel() {

    private val _state = MutableStateFlow(DisneyState())
    val state = _state.asStateFlow()

    private var currentPage = 1
    private var isLastPage = false

    init {
        viewModelScope.launch {
            repo.favorites.collect { favs ->
                _state.update { it.copy(favorites = favs) }
            }
        }
        fetchCharacters()
    }

    fun fetchCharacters() {
        if (_state.value.isLoading || isLastPage) return

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val response = repo.getCharacters(currentPage)

                if (response.isSuccessful) {
                    val newItems = response.body()?.data ?: emptyList()

                    if (newItems.isEmpty()) {
                        isLastPage = true
                    } else {
                        _state.update { currentState ->
                            currentState.copy(
                                isLoading = false,
                                characters = currentState.characters + newItems
                            )
                        }
                        currentPage++
                    }
                }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = e.message) }
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    fun searchCharacter(name: String) {
        currentPage = 1
        isLastPage = true

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, characters = emptyList()) }
            try {
                val response = repo.searchCharacter(name)
                if (response.isSuccessful) {
                    _state.update {
                        it.copy(isLoading = false, characters = response.body()?.data ?: emptyList())
                    }
                }
            } catch (e: Exception) {
                _state.update { it.copy(isLoading = false, error = "Error buscando") }
            }
        }
    }

    fun toggleFavorite(character: DisneyCharacter) {
        viewModelScope.launch {
            val isFavorite = _state.value.favorites.any { it.id == character.id }
            if (isFavorite) {
                repo.deleteFavorite(character)
            } else {
                repo.insertFavorite(character)
            }
        }
    }

    fun deleteFavorite(character: DisneyCharacter){
        viewModelScope.launch {
            repo.deleteFavorite(character)
        }
    }
}
