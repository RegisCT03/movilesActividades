package com.example.u3exam.models

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName

data class DisneyListResponse(
    val data: List<DisneyCharacter>
)

@Entity(tableName = "favorites_table")
data class DisneyCharacter(
    @PrimaryKey
    @SerializedName("_id")
    val id: Int,
    val name: String,
    val imageUrl: String?
)