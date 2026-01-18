package com.ejesusprimeiro.controleosv11.data.remote
import retrofit2.http.Body
import retrofit2.http.POST
import com.ejesusprimeiro.controleosv11.data.model.Models
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.PATCH
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {
    // Define a chamada POST para o endpoint 'api/login'
    // A função é 'suspend' porque será chamada dentro de uma Coroutine
    @POST("login")
    // suspend fun login(@Body request: LoginRequest): Response<Models.LoginResponse>
    suspend fun login(@Body request: Models.LoginRequest): Models.LoginResponse
    // Endpoint de cadastro de usuário
    @POST("usuarios")
    @Headers("Accept: application/json") // <-- ISSO DIZ AO PHP PARA NÃO REDIRECIONAR
    //@POST("seu-endpoint-de-cadastro")
    suspend fun cadastrarUsuario(
        @Body request: Models.CadastroUsuarioRequest,
       // @retrofit2.http.Header("Authorization") token: String
    ): Models.CadastroUsuarioResponse
    @PUT("usuarios/{id}")
    suspend fun atualizarUsuario(
        @Path("id") id: Int,
        @Body body: Models.AtualizarUsuarioRequest
    )
    @GET("usuarios/pesquisar")
    suspend fun pesquisarUsuarios(
        @Query("termo") termo: String
    ): List<Models.UsuarioResponse> // Use a lista de modelos que o Laravel retorna
    @GET("usuarios/{id}")
    suspend fun buscarUsuarioPorId(
        @Path("id") id: Int
    ): Models.UsuarioResponse

    @PUT("usuarios/{id}")
    suspend fun atualizarSenha( // Mudei o nome para evitar confusão
        @Path("id") id: Int,
        @Body request: Models.AtualizarSenhaRequest
    )







}
