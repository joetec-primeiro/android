package com.ejesusprimeiro.controleos

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // URL base do seu servidor
    private const val BASE_URL = "http://10.0.2.2:8000/api/" // Note que o '/api/' já está aqui

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // Instância da API service
    val apiService: ApiService by lazy {
        retrofit.create(ApiService::class.java)
    }
}