package com.example.u3exam.repositories

import com.example.u3exam.data.DisneyApi
import com.example.u3exam.data.DisneyDao
import com.example.u3exam.models.DisneyCharacter
import javax.inject.Inject

class DisneyRepository @Inject constructor(
    private val api: DisneyApi,
    private val dao: DisneyDao
) {
    suspend fun getCharacters(page: Int) = api.getCharacters(page)

    suspend fun searchCharacter(name: String) = api.searchCharacter(name)

    val favorites = dao.getFavorites()

    suspend fun insertFavorite(character: DisneyCharacter) = dao.insertFavorite(character)
    suspend fun deleteFavorite(character: DisneyCharacter) = dao.deleteFavorite(character)
}