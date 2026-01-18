package com.ejesusprimeiro.controleos

// Esta é uma "data class" simples que representa a estrutura do JSON de login
data class LoginRequest(
    // Os nomes das variáveis DEVEM ser exatamente iguais aos esperados pela sua API
    val usuario: String,
    val password: String
    // Se a sua API espera outros campos, adicione-os aqui:
    // val tokenDispositivo: String? = null
)