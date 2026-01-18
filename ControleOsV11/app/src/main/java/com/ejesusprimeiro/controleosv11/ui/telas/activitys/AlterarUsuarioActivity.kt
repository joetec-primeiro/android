package com.ejesusprimeiro.controleosv11.ui.telas.activitys

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ejesusprimeiro.controleosv11.ui.telas.alterarusuario.AlterarUsuarioCompose
import com.ejesusprimeiro.controleosv11.ui.theme.ControleOsTheme

class AlterarUsuarioActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val usuarioId = intent.getIntExtra("USUARIO_ID", -1)

        if (usuarioId == -1) {
            finish()
            return
        }

        setContent {
            ControleOsTheme {
                AlterarUsuarioCompose(usuarioId = usuarioId)
            }
        }
    }
}