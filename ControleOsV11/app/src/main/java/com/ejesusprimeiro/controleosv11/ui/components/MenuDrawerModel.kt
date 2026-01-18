package com.ejesusprimeiro.controleosv11.ui.components

import android.content.Intent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.ejesusprimeiro.controleosv11.ui.telas.activitys.CadastroUsuarioActivity
import com.ejesusprimeiro.controleosv11.ui.telas.activitys.PesquisaUsuarioActivity

class MenuDrawerModel : ViewModel() {
    var tipoUsuario by mutableStateOf("admin")
    var cadastrosExpanded by mutableStateOf(false)

    fun toggleCadastros() {
        cadastrosExpanded = !cadastrosExpanded
    }

    // A MÁGICA ACONTECE AQUI:
    fun onCadastrarUsuarioClick(context: android.content.Context) {
        val intent = Intent(context, CadastroUsuarioActivity::class.java)
        context.startActivity(intent)
    }

    fun onPesquisarUsuarioClick(context: android.content.Context) {
        // Use o nome exato da sua Activity de pesquisa pronta
        val intent = Intent(context, PesquisaUsuarioActivity::class.java)
        context.startActivity(intent)
    }
}