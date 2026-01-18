package com.ejesusprimeiro.controleosv11.ui.telas.inicial

import android.content.Intent
import android.media.session.MediaSession
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ejesusprimeiro.controleosv11.ui.theme.ControleOsTheme
import kotlinx.coroutines.launch
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.rememberDrawerState
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.ui.platform.LocalContext
import com.ejesusprimeiro.controleosv11.ui.components.AppTopBar
import com.ejesusprimeiro.controleosv11.ui.telas.activitys.CadastroUsuarioActivity
import com.ejesusprimeiro.controleosv11.ui.components.MenuDrawer
import com.ejesusprimeiro.controleosv11.ui.components.LogoControleOs
// Importe os ícones específicos


// Cores definidas na nossa identidade visual
val AzulEscuro = Color(0xFF1B263B)
val Turquesa = Color(0xFF2EC4B6)
val CinzaFundo = Color(0xFFF8F9FA)


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaInicialCompose( viewModel: TelaInicialViewModel ) {

        val context = LocalContext.current // Contexto para abrir as telas
        val scope = rememberCoroutineScope()
        val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            MenuDrawer() // ✅ Só isso!
        }
    ){
        Scaffold(
            topBar = {
                AppTopBar(
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    }
                )
            }
        )  { paddingValues ->
            // Conteúdo Principal
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                LogoControleOs()
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = viewModel.tipoUsuario,
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 160.dp),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = AzulEscuro
                )
            }
        }
    }



}
@Preview(showBackground = true)
@Composable
fun TelaInicialComposePreview() {
    ControleOsTheme {
        // Remova o "" daqui de dentro
     //   TelaInicialCompose()
    }
}