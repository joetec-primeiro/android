package com.ejesusprimeiro.controleosv11.data.model


class Models {
    // LoginRequest: O que o cliente envia para a API
    data class LoginRequest(
        val email: String,
        // O nome do campo DEVE ser 'password', conforme a API espera.
        val password: String
    )

    // LoginResponse: O que a API retorna em caso de sucesso
    data class LoginResponse(
        // As chaves devem coincidir com o JSON de resposta da API
        val user: User,
        val token: String
    )

    // User: O objeto de usuário dentro da resposta
    data class User(
        val id: Int,
        val nome: String,
        val registro: String,
        val email: String,
        val tipo: String
    )

    // data Class cadastro usuario

    data class CadastroUsuarioRequest
        (
        val nome: String,
        val email: String,
        val registro: String,
        val tipo: String,
        val password: String
    )

    data class CadastroUsuario
        (
        val id: Int,
        val nome: String,
        val registro: String,
        val email: String,
        val tipo: String,
        val password: String


    )

    data class CadastroUsuarioResponse(
        val message: String,
        val cadastrousuario: CadastroUsuario?
    )

    data class UsuarioResponse(
        val id: Int,
        val nome: String,
        val email: String,
        val registro: String,
        val tipo: String
        // Não coloque a senha aqui por segurança
    )
    data class AtualizarUsuarioRequest(
        val nome: String,
        val email: String,
        val registro: String,
        val tipo: String
    )
    data class NovaSenhaResponse(
        val senha: String
    )
    data class AtualizarSenhaRequest(
        val password: String
    )
}