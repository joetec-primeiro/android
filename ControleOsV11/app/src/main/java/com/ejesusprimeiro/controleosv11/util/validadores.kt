package com.ejesusprimeiro.controleosv11.util
import android.util.Patterns
/**
 * Gera uma senha aleatória contendo letras maiúsculas, minúsculas e números.
 * @param tamanho Quantidade de caracteres da senha (padrão 8).
 */
fun gerarSenhaAleatoria(tamanho: Int = 8): String {
    val caracteres = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
    return (1..tamanho)
        .map { caracteres.random() }
        .joinToString("")
}


fun isEmailValido(email: String): Boolean {
    return email.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(email).matches()
}

fun validarCamposCadastro(nome: String, email: String, registro: String, tipo: String): String? {
    return when {
        nome.isBlank() -> "O nome é obrigatório."
        registro.isBlank() -> "O registro é obrigatório."
        tipo.isBlank() -> "Selecione o tipo de usuário."
        !isEmailValido(email) -> "E-mail inválido."
        else -> null // Tudo ok
    }
}