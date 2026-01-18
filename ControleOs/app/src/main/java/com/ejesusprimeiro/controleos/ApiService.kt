package com.ejesusprimeiro.controleos
import retrofit2.http.Body
import retrofit2.http.POST
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

    interface ApiService {
        // Define a chamada POST para o endpoint 'api/login'
        // A função é 'suspend' porque será chamada dentro de uma Coroutine
        @POST("login")
       // suspend fun login(@Body request: LoginRequest): Response<Models.LoginResponse>
        suspend fun login(@Body request: Models.LoginRequest): Models.LoginResponse
        // Endpoint de cadastro de usuário
        @POST("usuarios")
        suspend fun cadastrarUsuario(
            @Body request: Models.CadastroUsuarioRequest,
            @retrofit2.http.Header("Authorization") token: String
        ): Models.CadastroUsuarioResponse

    }

