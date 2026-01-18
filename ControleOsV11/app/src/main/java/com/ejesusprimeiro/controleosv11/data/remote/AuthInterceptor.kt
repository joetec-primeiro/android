package com.ejesusprimeiro.controleosv11.data.remote

import com.ejesusprimeiro.controleosv11.data.datastore.SessionDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val sessionDataStore: SessionDataStore
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {

        val token = runBlocking {
            sessionDataStore.tokenFlow.first()
        }

        val request = chain.request().newBuilder()

        if (token.isNotEmpty()) {
            request.addHeader(
                "Authorization",
                "Bearer $token"
            )
        }

        return chain.proceed(request.build())
    }
}
