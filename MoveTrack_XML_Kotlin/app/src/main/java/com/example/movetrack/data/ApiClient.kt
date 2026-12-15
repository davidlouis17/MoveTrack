package com.example.movetrack.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import com.example.movetrack.BuildConfig

object ApiClient {
    val service: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BuildConfig.API_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
