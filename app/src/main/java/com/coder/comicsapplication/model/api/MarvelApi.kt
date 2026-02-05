package com.coder.comicsapplication.model.api
import com.coder.comicsapplication.model.CharactersApiResponse
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface MarvelApi {
    @GET("photos")
    fun getCharacters(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int
    ): Call<CharactersApiResponse>
}