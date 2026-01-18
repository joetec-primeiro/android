package com.ejesusprimeiro.controleosv11.ui.telas.alterarusuario

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ejesusprimeiro.controleosv11.data.remote.ApiService
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.ejesusprimeiro.controleosv11.data.model.Models
import com.ejesusprimeiro.controleosv11.util.gerarSenhaAleatoria

class AlterarUsuarioViewModel(
    private val apiService: ApiService
) : ViewModel() {

    var nome by mutableStateOf("")
    var email by mutableStateOf("")
    var registro by mutableStateOf("")
    var tipo by mutableStateOf("")
    var mensagem by mutableStateOf<String?>(null)
        private set

    var novaSenha by mutableStateOf<String?>(null)
        private set
    val listaTipos = listOf(
        "Administrador",
        "Executor",
        "Solicitante",
        "Supervisor"
    )
    var carregando by mutableStateOf(true)
        private set



    fun carregarUsuario(id: Int) {
        carregando = true
        viewModelScope.launch {
            try {
                val usuario = apiService.buscarUsuarioPorId(id)
                nome = usuario.nome
                email = usuario.email
                registro = usuario.registro
                tipo = usuario.tipo
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                carregando = false
            }
        }
    }


    fun limparMensagem() {
        mensagem = null
    }
/*    fun carregarUsuario(id: Int) {
        viewModelScope.launch {
            try {
                val usuario = apiService.buscarUsuarioPorId(id)

                nome = usuario.nome
                email = usuario.email
                registro = usuario.registro
                tipo = usuario.tipo   // ✅ agora existe
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }*/
    fun salvarAlteracoes(id: Int) {
        viewModelScope.launch {
            try {
                val request = Models.AtualizarUsuarioRequest(
                    nome = nome,
                    email = email,
                    registro = registro,
                    tipo = tipo
                )
                apiService.atualizarUsuario(id, request)
                mensagem = "Alterações salvas com sucesso"
            } catch (e: Exception) {
                mensagem = "Erro ao salvar alterações"
                e.printStackTrace()
            }
        }
    }

    fun descartarAlteracoes(id: Int) {
        carregarUsuario(id) // recarrega do backend
    }

    fun gerarNovaSenha(id: Int) {
        viewModelScope.launch {
            try {
                val senhaGerada = gerarSenhaAleatoria(8)
                val request = Models.AtualizarSenhaRequest(password = senhaGerada)

                // CORREÇÃO: Chame atualizarSenha (nome que está no seu ApiService)
                apiService.atualizarSenha(id, request)

                novaSenha = senhaGerada
                mensagem = "Nova senha gerada com sucesso"
            } catch (e: Exception) {
                e.printStackTrace()
                mensagem = "Erro ao gerar nova senha: ${e.message}"
            }
        }
    }
}
