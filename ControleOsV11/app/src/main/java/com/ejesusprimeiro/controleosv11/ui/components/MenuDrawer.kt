package com.ejesusprimeiro.controleosv11.ui.components


import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.font.FontWeight
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.AzulEscuro
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.ui.platform.LocalContext
import com.ejesusprimeiro.controleosv11.ui.telas.activitys.CadastroUsuarioActivity
import com.ejesusprimeiro.controleosv11.ui.telas.activitys.PesquisaUsuarioActivity
import com.ejesusprimeiro.controleosv11.ui.components.MenuDrawerModel
@Composable
fun MenuDrawer(
// 💡 A mágica está aqui: tornamos os parâmetros opcionais com um valor padrão
    viewModel: MenuDrawerModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    // Se você ainda quiser manter os parâmetros para controle manual, coloque "= {}" neles:
    onToggleCadastros: () -> Unit = { viewModel.toggleCadastros() },
    onCadastrarUsuarioClick: () -> Unit = { /* este será tratado pelo context abaixo */ },
    onPesquisarUsuarioClick: () -> Unit = { /* este será tratado pelo context abaixo */ }
) {
    val context = LocalContext.current // Pega o contexto da tela atual
    ModalDrawerSheet(
        drawerContainerColor = Color.White,
        modifier = Modifier.width(280.dp)
    ) {

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Acesse",
            modifier = Modifier.padding(16.dp),
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = AzulEscuro
        )

        NavigationDrawerItem(
            label = { Text("Abrir Chamado") },
            selected = false,
            onClick = { /* navegar */ },
            icon = { Icon(Icons.Default.Add, contentDescription = null) },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )

        NavigationDrawerItem(
            label = { Text("Pesquisar um chamado") },
            selected = false,
            onClick = { /* navegar */ },
            icon = { Icon(Icons.Default.Add, contentDescription = null) },
            modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
        )

        // 🔐 Menu exclusivo ADMIN
        if (viewModel.tipoUsuario == "admin") {
            NavigationDrawerItem(
                label = { Text("Cadastros") },
                selected = viewModel.cadastrosExpanded,
                onClick = { viewModel.toggleCadastros() },
                icon = { Icon(Icons.Default.Person, contentDescription = null) }
            )

            if (viewModel.cadastrosExpanded) {
                NavigationDrawerItem(
                    label = { Text("Cadastrar Usuários") },
                    selected = false,
                    onClick = { viewModel.onCadastrarUsuarioClick(context) }, // <--- Ação direta!
                    modifier = Modifier.padding(start = 32.dp)
                )

                NavigationDrawerItem(
                    label = { Text("Pesquisar/alterar usuários") },
                    selected = false,
                    onClick = { viewModel.onPesquisarUsuarioClick(context) }, // <--- Ação direta!
                    modifier = Modifier.padding(start = 32.dp)
                )
            }
        }
    }
}