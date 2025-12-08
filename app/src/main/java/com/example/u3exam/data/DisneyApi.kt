package com.example.u3exam.data

import com.example.u3exam.models.DisneyListResponse
import com.example.u3exam.utils.Constants.ENDPOINT
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface DisneyApi {
    @GET(ENDPOINT)
    suspend fun getCharacters(@Query("page") page: Int): Response<DisneyListResponse>

    @GET(ENDPOINT)
    suspend fun searchCharacter(@Query("name") name: String): Response<DisneyListResponse>
}