package com.ejesusprimeiro.controleosv11.ui.telas.inicial

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ejesusprimeiro.controleosv11.data.datastore.SessionDataStore


import kotlinx.coroutines.launch

class TelaInicialViewModel( private val sessionDataStore: SessionDataStore) : ViewModel() {

    var usuarioEadm by mutableStateOf(false)
        private set
    var nomeUsuario by mutableStateOf("")
        private set
    var tipoUsuario by mutableStateOf("")
        private set
    var cadastrosExpanded by mutableStateOf(false)
        private set

    fun toggleCadastros() {
        cadastrosExpanded = !cadastrosExpanded
    }

    // 🟡 INÍCIO NOVO — evento de navegação
    var abrirCadastroUsuario by mutableStateOf(false)
        private set
// 🟡 FIM NOVO

    // 🟡 INÍCIO NOVO
    fun onCadastrarUsuarioClick() {
        abrirCadastroUsuario = true
    }
// 🟡 FIM NOVO

    // 🟡 INÍCIO NOVO
    fun onCadastroUsuarioAberto() {
        abrirCadastroUsuario = false
    }
// 🟡 FIM NOVO


    init {
        viewModelScope.launch {
            sessionDataStore.tipoFlow.collect { valor ->
                tipoUsuario = valor
            }
        }
    }

    fun configurarUsuario(token: String) {
        // Aqui depois você pode trocar por API ou JWT real
        usuarioEadm = token.contains("ADMIN", ignoreCase = true)
    }
}