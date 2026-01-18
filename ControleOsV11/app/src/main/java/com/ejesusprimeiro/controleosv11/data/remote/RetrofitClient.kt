package com.ejesusprimeiro.controleosv11.data.remote

import android.content.Context
import com.ejesusprimeiro.controleosv11.data.datastore.SessionDataStore
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "http://10.0.2.2:8000/api/"
    private var apiService: ApiService? = null

    fun getApiService(context: Context): ApiService {
        return apiService ?: synchronized(this) {
            val sessionDataStore = SessionDataStore(context)

            // Aqui conectamos o SEU AuthInterceptor
            val okHttpClient = OkHttpClient.Builder()
                .addInterceptor(AuthInterceptor(sessionDataStore))
                .build()

            val retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(okHttpClient) // <--- ESSA LINHA ATIVA O TOKEN AUTOMÁTICO
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            val service = retrofit.create(ApiService::class.java)
            apiService = service
            service
        }
    }
}