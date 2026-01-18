package com.ejesusprimeiro.controleosv11.ui.telas.alterarusuario

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ejesusprimeiro.controleosv11.ui.components.AppTopBar
import com.ejesusprimeiro.controleosv11.ui.components.MenuDrawer
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.AzulEscuro
import com.ejesusprimeiro.controleosv11.ui.telas.telacadastro.CadastroUsuarioModelFactory
import kotlinx.coroutines.launch
import com.ejesusprimeiro.controleosv11.ui.telas.telacadastro.CadastroUsuarioCompose
import com.ejesusprimeiro.controleosv11.ui.telas.telacadastro.CadastroUsuarioViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlterarUsuarioCompose(usuarioId: Int){
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val context = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    val viewModel : AlterarUsuarioViewModel = viewModel(
        factory = AlterarUsuarioModelFactory(context)

    )
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.carregarUsuario(usuarioId)
    }
    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = { MenuDrawer() }
    ) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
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
                contentAlignment = Alignment.TopCenter
            ) {
                if (viewModel.carregando) {
                    Text("Carregando usuário.....")
                } else {


                Column(
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .padding(top = 24.dp),
                       // .verticalScroll(scrollState),
                    horizontalAlignment = Alignment.CenterHorizontally
                )  {
                    Text(
                        text = "Usuário: $usuarioId",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = AzulEscuro

                    )
                    TextField(
                        modifier = Modifier.fillMaxWidth()
                        .padding(top = 8.dp),
                        value = viewModel.nome,
                        onValueChange = { viewModel.nome = it },
                        label = { Text("Nome")

                        }
                    )

                    TextField(
                        modifier = Modifier.fillMaxWidth()
                            .padding(top = 8.dp),
                        value = viewModel.email,
                        onValueChange = { viewModel.email = it },
                        label = { Text("E-mail")
                            }
                    )

                    TextField(

                        modifier = Modifier.fillMaxWidth()
                            .padding(top = 8.dp),
                        value = viewModel.registro,
                        onValueChange = { viewModel.registro = it },
                        label = { Text("Registro")
                       }
                    )
                        //inicio campo lista tipo

                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded },
                        modifier = Modifier
                            .fillMaxWidth()

                    ) {
                        TextField(

                            value = viewModel.tipo,
                            onValueChange = {}, // Vazio pois a seleção vem do menu
                            readOnly = true,    // Impede o usuário de digitar
                            label = { Text("Tipo de Usuário") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                            },
                            colors = ExposedDropdownMenuDefaults.textFieldColors(),
                            modifier = Modifier.menuAnchor() // Vincula o menu ao TextField
                                .fillMaxWidth()
                                .padding(top = 8.dp)
                        )

                        ExposedDropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            viewModel.listaTipos.forEach { opcao ->
                                DropdownMenuItem(
                                    text = { Text(opcao) },
                                    onClick = {
                                        viewModel.tipo = opcao
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }//fim da lista tipo
                    Spacer(modifier = Modifier.height(24.dp))

// Botão Gerar Nova Senha
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            viewModel.gerarNovaSenha(usuarioId)
                        }
                    ) {
                        Text("Gerar nova senha")
                    }
                    viewModel.novaSenha?.let { senha ->
                        Text(
                            text = "Nova senha: $senha",
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

// Botão Salvar
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            viewModel.salvarAlteracoes(usuarioId)
                        }
                    ) {
                        Text("Salvar alterações")
                    }

                    Spacer(modifier = Modifier.height(12.dp))

// Botão Descartar
                    OutlinedButton(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = {
                            viewModel.descartarAlteracoes(usuarioId)
                        }
                    ) {
                        Text("Descartar alterações")
                    }



                        }

                 }}
        }}
    LaunchedEffect(viewModel.mensagem) {
        viewModel.mensagem?.let { texto ->
            snackbarHostState.showSnackbar(texto)
            viewModel.limparMensagem()
        }
    }
}