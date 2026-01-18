package com.ejesusprimeiro.controleosv11.ui.telas.telacadastro



import android.content.Context
import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ejesusprimeiro.controleosv11.data.datastore.SessionDataStore
import com.ejesusprimeiro.controleosv11.data.model.Models
import com.ejesusprimeiro.controleosv11.data.remote.RetrofitClient
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import retrofit2.HttpException
import com.ejesusprimeiro.controleosv11.util.gerarSenhaAleatoria
import com.google.gson.Gson
import com.ejesusprimeiro.controleosv11.util.isEmailValido
import com.ejesusprimeiro.controleosv11.util.validarCamposCadastro

// 1. REMOVIDA a linha: private val CadastroUsuarioViewModel.context: Context
// Propriedades de extensão não podem ser usadas assim para guardar o Context.

data class ApiError(
    val message: String?,
    val errors: Map<String, List<String>>? = null
)

// 2. ADICIONADO o context no construtor da classe
class CadastroUsuarioViewModel(
    private val context: Context, // Agora o context está disponível com segurança
    private val sessionDataStore: SessionDataStore
) : ViewModel() {

    var nome by mutableStateOf("")
        private set
    var registro by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set
    var tipo by mutableStateOf("")
        private set
    var password by mutableStateOf("")
        private set
    var mensagemSucesso by mutableStateOf<String?>(null)
        private set

    var senhaGerada by mutableStateOf("")
        private set

    var mensagemErro by mutableStateOf<String?>(null)
        private set
    val listaTipos = listOf("Administrador", "Executor", "Solicitante", "Supervisor")

    var estaCarregando by mutableStateOf(false)
        private set

    fun onNome(value: String) { nome = value }
    fun onRegistro(value: String) { registro = value }
    fun onEmail(value: String) { email = value }
    fun onTipo(value: String) { tipo = value }

    fun cadastrarUsuario() {
        val erro = validarCamposCadastro(nome, email, registro, tipo)

        if (erro != null) {
            mensagemErro = erro
            return
        }

        val senhaProvisoria = gerarSenhaAleatoria(8)

        viewModelScope.launch {
            if (!isEmailValido(email)) {
                mensagemErro = "Por favor, insira um e-mail válido (ex: nome@empresa.com)"
                return@launch
            }
            estaCarregando = true
            mensagemErro = null

            // 3. LIMPEZA: O Interceptor já faz o Bearer Token,
            // não precisamos mais de sessionDataStore.tokenFlow.first() aqui.

            val request = Models.CadastroUsuarioRequest(
                nome = nome,
                email = email,
                registro = registro,
                tipo = tipo,
                password = senhaProvisoria
            )

            try {
                // 4. CHAMADA CORRETA: getApiService(context)
                val api = RetrofitClient.getApiService(context)
                val response = api.cadastrarUsuario(request)

                senhaGerada = senhaProvisoria
                mensagemSucesso = "Cadastro do usuário $nome concluído com sucesso. A senha gerada $senhaGerada deve ser entregue ao usuário."

                limparCampos()

            } catch (e: HttpException) {
                val errorBody = e.response()?.errorBody()?.string()
                val apiError = try { Gson().fromJson(errorBody, ApiError::class.java) } catch (ex: Exception) { null }

                mensagemErro = when {
                    apiError?.message != null -> apiError.message
                    e.code() == 422 -> "Erro de validação: Verifique os dados inseridos."
                    e.code() == 401 -> "Sessão expirada. Faça login novamente."
                    else -> "Erro inesperado (Código ${e.code()})"
                }
            } catch (e: Exception) {
                mensagemErro = "Erro de conexão: Verifique sua internet."
            } finally {
                estaCarregando = false
            }
        }
    }

    private fun limparCampos() {
        nome = ""
        email = ""
        registro = ""
        tipo = ""
        password = ""
    }
}