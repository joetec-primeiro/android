package com.ejesusprimeiro.controleosv11.ui.telas.activitys

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.ejesusprimeiro.controleosv11.ui.theme.ControleOsTheme
import com.ejesusprimeiro.controleosv11.ui.telas.telalogin.telaLogin

//@AndroidEntryPoint // Se estiver usando Hilt
class LoginActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) { // <-- OBRIGATÓRIO!
        super.onCreate(savedInstanceState)

        setContent { // Carrega o Compose UI
            ControleOsTheme {

                telaLogin("FAÇA LOGIN") // Sua função Composable

            }
        }
    }

}