package com.example.u3exam.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.u3exam.models.DisneyCharacter
import kotlinx.coroutines.flow.Flow

@Dao
interface DisneyDao {
    @Query("SELECT * FROM favorites_table")
    fun getFavorites(): Flow<List<DisneyCharacter>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(character: DisneyCharacter)

    @Delete
    suspend fun deleteFavorite(character: DisneyCharacter)
}