package com.ejesusprimeiro.controleosv11.ui.telas.telapesquisausuario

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
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

//private val CoroutineScope.context: Any

class PesquisaUsuarioViewModel(
    private val context: Context,
    private val sessionDataStore: SessionDataStore) : ViewModel() {

    // Estados dos campos de texto

    var nome by mutableStateOf("")
        private set
    var registro by mutableStateOf("")
        private set
    var email by mutableStateOf("")
        private set

    // --- ESTA É A VARIÁVEL QUE FALTAVA ---
    // Ela guarda os resultados que vêm do Laravel
    var resultadosPesquisa by mutableStateOf<List<Models.UsuarioResponse>>(emptyList())
        private set

    // Estado para mostrar se está carregando (opcional)
    var estaCarregando by mutableStateOf(false)
        private set

    // Funções de atualização dos campos
    fun onNome(value: String) { nome = value }
    fun onEmail(value: String) { email = value }
    fun onRegistro(value: String) { registro = value }

    // Função para buscar no servidor Laravel
    fun pesquisarNoLaravel() {
        viewModelScope.launch {
            estaCarregando = true
            try {
                // Pegamos o termo de busca (qualquer um dos campos preenchidos)
                val termoBusca = when {
                    nome.isNotEmpty() -> nome
                    email.isNotEmpty() -> email
                    registro.isNotEmpty() -> registro
                    else -> ""
                }

                if (termoBusca.isNotEmpty()) {
                    context
                    // Chama a API usando o seu RetrofitClient ajustado
                    val api = RetrofitClient.getApiService(context)
                    val resposta = api.pesquisarUsuarios(termoBusca)

                    // Atualiza a lista - Isso faz o Compose redesenhar a LazyColumn
                    resultadosPesquisa = resposta
                }
            } catch (e: Exception) {
                Log.e("API_ERROR", "Erro ao pesquisar: ${e.message}")
                // Opcional: você pode limpar a lista se der erro
                resultadosPesquisa = emptyList()
            } finally {
                estaCarregando = false
            }
        }
    }
}