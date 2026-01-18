package com.ejesusprimeiro.controleosv11.ui.telas.activitys

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ejesusprimeiro.controleosv11.ui.telas.telacadastro.CadastroUsuarioCompose
import com.ejesusprimeiro.controleosv11.ui.theme.ControleOsTheme
import com.ejesusprimeiro.controleosv11.ui.telas.telapesquisausuario.PesquisaUsuarioCompose


class  PesquisaUsuarioActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val token = intent.getStringExtra("TOKEN") ?: ""

        setContent {
            ControleOsTheme {
                PesquisaUsuarioCompose()
            }
        }
    }
}

