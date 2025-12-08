package com.example.u3exam.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.u3exam.models.DisneyCharacter

@Database(entities = [DisneyCharacter::class], version = 1, exportSchema = false)
abstract class DisneyDatabase : RoomDatabase() {
    abstract fun disneyDao(): DisneyDao
}