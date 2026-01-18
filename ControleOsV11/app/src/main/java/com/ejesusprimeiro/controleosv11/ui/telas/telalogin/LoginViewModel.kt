package com.ejesusprimeiro.controleosv11.ui.telas.telalogin

import android.content.Context // Importe o Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ejesusprimeiro.controleosv11.data.datastore.SessionDataStore
import com.ejesusprimeiro.controleosv11.data.model.Models
import com.ejesusprimeiro.controleosv11.data.remote.RetrofitClient
import com.ejesusprimeiro.controleosv11.util.isEmailValido
import kotlinx.coroutines.launch

// AJUSTE: Adicionado 'private val context: Context' no construtor
class LoginViewModel(
    private val context: Context,
    private val sessionDataStore: SessionDataStore
) : ViewModel() {

    // Estados dos campos
    var loginemail by mutableStateOf("")
        private set
    var senha by mutableStateOf("")
        private set
    var loginStatus by mutableStateOf("Aguardando login...")
        private set
    var loginSucesso by mutableStateOf(false)
        private set

    fun setEmail(value: String) { loginemail = value }
    fun onSenhaChange(value: String) { senha = value }
    fun onLoginConsumido() { loginSucesso = false }

    fun loginSucesso(response: Models.LoginResponse) {
        viewModelScope.launch {
            sessionDataStore.salvarSessao(
                token = response.token,
                id = response.user.id.toString(),
                nome = response.user.nome,
                tipo = response.user.tipo
            )
        }
    }

    fun botaoLogar() {
        if (!isEmailValido(loginemail)) {
            loginStatus = "Por favor, insira um e-mail válido."
            return
        }

        viewModelScope.launch {
            loginStatus = "Autenticando..."
            val request = Models.LoginRequest(email = loginemail, password = senha)

            try {
                // Agora o 'context' abaixo será RECONHECIDO porque está no construtor!
                val api = RetrofitClient.getApiService(context)
                val response = api.login(request)

                loginStatus = "Sucesso! Usuário: ${response.user.nome}"
                loginSucesso(response)
                loginSucesso = true

            } catch (e: Exception) {
                loginStatus = "Erro ao fazer login: Dados incorretos."
                Log.e("API_ERROR2", e.message ?: "Erro desconhecido")
            }
        }
    }
}