package com.ejesusprimeiro.controleosv11.ui.telas.activitys

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.platform.LocalContext
//import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ejesusprimeiro.controleosv11.R
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.TelaInicialCompose
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.TelaInicialViewModel
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.TelaInicialViewModelFactory
import com.ejesusprimeiro.controleosv11.ui.telas.telacadastro.CadastroUsuarioCompose
import com.ejesusprimeiro.controleosv11.ui.theme.ControleOsTheme
class InicialActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

       // val token = intent.getStringExtra("TOKEN") ?: ""

        enableEdgeToEdge()

        setContent {
            ControleOsTheme {
                val context = LocalContext.current
                val factory = TelaInicialViewModelFactory(context)
                TelaInicialCompose(viewModel = viewModel<TelaInicialViewModel>(factory = factory))
            }
        }
    }
}
