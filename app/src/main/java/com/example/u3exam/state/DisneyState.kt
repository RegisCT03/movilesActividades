package com.example.u3exam.state

import com.example.u3exam.models.DisneyCharacter

data class DisneyState(
    val isLoading: Boolean = false,
    val characters: List<DisneyCharacter> = emptyList(),
    val favorites: List<DisneyCharacter> = emptyList(),
    val error: String? = null
)