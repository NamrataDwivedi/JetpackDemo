package com.coder.comicsapplication.model.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create


object ApiService {
    private const val BASE_URL: String = "https://api.slingacademy.com/v1/sample-data/"

    private fun getRetrofit(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()

    }

    val api : MarvelApi = getRetrofit().create(MarvelApi::class.java)
}