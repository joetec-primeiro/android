package com.ejesusprimeiro.controleosv11.ui.telas.telapesquisausuario

import android.content.Intent
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items // Importação necessária para o 'items'
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.ejesusprimeiro.controleosv11.data.model.Models // Verifique se o caminho está correto
import com.ejesusprimeiro.controleosv11.ui.components.AppTopBar
import com.ejesusprimeiro.controleosv11.ui.components.MenuDrawer
import com.ejesusprimeiro.controleosv11.ui.telas.activitys.AlterarUsuarioActivity
import kotlinx.coroutines.launch
import com.ejesusprimeiro.controleosv11.ui.telas.telacadastro.CadastroUsuarioCompose

@Composable
fun PesquisaUsuarioCompose() {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current

    // ViewModel da tela
    val pesquisaViewModel: PesquisaUsuarioViewModel = viewModel(
        factory = PesquisaUsuarioFactory(context)
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = { MenuDrawer() }
    ) {
        Scaffold(
            topBar = {
                AppTopBar(
                    onMenuClick = {
                        scope.launch { drawerState.open() }
                    }
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.TopCenter // Alinhado ao topo para a lista crescer
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth(1f) // Um pouco mais largo para caber as 3 colunas
                        .padding(top = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // CAMPOS DE PESQUISA
                    TextField(
                        value = pesquisaViewModel.nome,
                        onValueChange = pesquisaViewModel::onNome,
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        label = { Text("Nome") }
                    )

                    TextField(
                        value = pesquisaViewModel.email,
                        onValueChange = pesquisaViewModel::onEmail,
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        label = { Text("E-mail") },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                    )

                    TextField(
                        value = pesquisaViewModel.registro,
                        onValueChange = pesquisaViewModel::onRegistro,
                        modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                        label = { Text("Registro") }
                    )

                    Button(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                        onClick = { pesquisaViewModel.pesquisarNoLaravel() }
                    ) {
                        Text("Pesquisar")
                    }

                    // TABELA DE RESULTADOS
                    if (pesquisaViewModel.resultadosPesquisa.isNotEmpty()) {
                        TabelaResultados(
                            usuarios = pesquisaViewModel.resultadosPesquisa,
                            onEditClick = { usuario ->

                                println("Abrindo edição de: ${usuario.nome}")
                                Log.d("NAVIGATION_DEBUG", "onEditClick acionado para o usuário ID: ${usuario.id}")
                                val intent = Intent(context, AlterarUsuarioActivity::class.java)
                                intent.putExtra("USUARIO_ID", usuario.id)
                                context.startActivity(intent)



                             /*   try {
                                    context.startActivity(intent)
                                    Log.d("NAVIGATION_DEBUG", "startActivity chamado com sucesso, sem exceções.")
                                } catch (e: Exception) {
                                    Log.e("NAVIGATION_DEBUG", "ERRO AO CHAMAR startActivity: ${e.message}", e)
                                }*/

                                Log.d("NAVIGATION_DEBUG", "-----------------------------------------")
                                // --------------------------------


                            }
                        )
                    }


                }
            }
        }
    }
}

// FUNÇÃO FORA DA PESQUISAUSUARIOCOMPOSE
@Composable
fun TabelaResultados(
    usuarios: List<Models.UsuarioResponse>,
    onEditClick: (Models.UsuarioResponse) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // CABEÇALHO
        Row(
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Nome", Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("E-mail", Modifier.weight(1f), fontWeight = FontWeight.Bold)
            Text("Reg.", Modifier.weight(0.6f), fontWeight = FontWeight.Bold)
        }

        HorizontalDivider()

        // LISTA (Funciona como o antigo RecyclerView)
        LazyColumn(modifier = Modifier.fillMaxHeight()) {
            items(usuarios) { usuario ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onEditClick(usuario) }
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(usuario.nome, Modifier.weight(1f), maxLines = 1)
                    Text(usuario.email, Modifier.weight(1f), maxLines = 1)
                    Text(usuario.registro, Modifier.weight(0.6f))
                }
                HorizontalDivider(thickness = 0.5.dp)
            }
        }
    }
}