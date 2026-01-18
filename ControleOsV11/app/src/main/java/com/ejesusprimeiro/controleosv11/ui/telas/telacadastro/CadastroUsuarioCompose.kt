package com.ejesusprimeiro.controleosv11.ui.telas.telacadastro

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.ejesusprimeiro.controleosv11.ui.components.LogoControleOs
import com.ejesusprimeiro.controleosv11.ui.components.MenuDrawer
import com.ejesusprimeiro.controleosv11.ui.components.MenuDrawerModel
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.AzulEscuro
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.CinzaFundo
import com.ejesusprimeiro.controleosv11.ui.components.AppTopBar
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.platform.Clipboard
import androidx.compose.ui.platform.LocalClipboard
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.platform.LocalClipboardManager // Use o MANAGER
import com.ejesusprimeiro.controleosv11.ui.telas.telacadastro.CadastroUsuarioModelFactory
import kotlinx.coroutines.launch
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CadastroUsuarioCompose() {
    val clipboardManager = LocalClipboardManager.current
    val scrollState = rememberScrollState() // ADICIONE AQUI
    var expanded by remember { mutableStateOf(false) }
    val context = LocalContext.current

    // ViewModel da tela
    val cadastroViewModel: CadastroUsuarioViewModel = viewModel(
        factory = CadastroUsuarioModelFactory(context)
    )

    // ViewModel do menu (igual TelaInicial)
    val menuViewModel: MenuDrawerModel = viewModel()

    val drawerState = rememberDrawerState(DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            MenuDrawer() // ✅ Só isso!
        }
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
                contentAlignment = Alignment.TopCenter
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth(0.85f)
                        .padding(top = 24.dp)
                    .verticalScroll(scrollState),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "Cadastro de Usuário",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = AzulEscuro
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    TextField(
                        value = cadastroViewModel.nome,
                        onValueChange = cadastroViewModel::onNome,
                        modifier = Modifier.fillMaxWidth()
                        .padding(top = 8.dp),
                        label = { Text("Nome") }
                    )

                    TextField(
                        value = cadastroViewModel.email,
                        onValueChange = cadastroViewModel::onEmail,
                        modifier = Modifier.fillMaxWidth()
                            .padding(top = 8.dp),
                        label = { Text("E-mail") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
                    )

                    TextField(
                        value = cadastroViewModel.registro,
                        onValueChange = cadastroViewModel::onRegistro,
                        modifier = Modifier.fillMaxWidth()
                            .padding(top = 8.dp),
                        label = { Text("Registro") }
                    )
//inicio campo lista


                    ExposedDropdownMenuBox(
                        expanded = expanded,
                        onExpandedChange = { expanded = !expanded },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp)
                    ) {
                        TextField(
                            value = cadastroViewModel.tipo,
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
                            cadastroViewModel.listaTipos.forEach { opcao ->
                                DropdownMenuItem(
                                    text = { Text(opcao) },
                                    onClick = {
                                        cadastroViewModel.onTipo(opcao)
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                    // fim campo lista
                   /* TextField(
                        value = cadastroViewModel.tipo,
                        onValueChange = cadastroViewModel::onTipo,
                        modifier = Modifier.fillMaxWidth()
                            .padding(top = 8.dp),
                        label = { Text("Tipo") }
                    )*/

                  /*  TextField(
                        value = cadastroViewModel.password,
                        onValueChange = cadastroViewModel::onPassword,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        label = { Text("Senha") },
                        // Transforma o texto em "pontinhos" (********)
                        visualTransformation = PasswordVisualTransformation(),
                        // Configura o teclado para modo senha e muda o botão "Enter" para "Concluído"
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        )
                    )*/

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        // Desabilita o clique se estiver carregando para evitar duplicatas
                        enabled = !cadastroViewModel.estaCarregando,
                        onClick = {
                            cadastroViewModel.cadastrarUsuario()
                        }
                    ) {
                        // Se estiver carregando, mostra um texto diferente ou um ícone
                        if (cadastroViewModel.estaCarregando) {
                            Text("Processando...")
                        } else {
                            Text("Cadastrar")
                        }
                    }
                    cadastroViewModel.mensagemErro?.let { erro ->
                        Text(
                            text = erro,
                            color = Color.Red,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        )
                    }

                    if (cadastroViewModel.senhaGerada.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(16.dp))

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9)), // Verde bem claro
                            border = BorderStroke(1.dp, Color(0xFF81C784))
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text("Senha Gerada (Clique na senha para copiar):", fontSize = 12.sp)

                                // Texto da senha clicável para copiar
                                TextButton(onClick = {
                                    clipboardManager.setText(AnnotatedString(cadastroViewModel.senhaGerada))
                                }) {
                                    Text(
                                        text = cadastroViewModel.senhaGerada,
                                        fontSize = 26.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color(0xFF2E7D32) // Verde escuro
                                    )
                                }

                                Text(
                                    text = "Copie a senha acima e envie ao usuário.",
                                    fontSize = 11.sp,
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                    cadastroViewModel.mensagemSucesso?.let {
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = it,
                            color = AzulEscuro
                        )
                    }
                }
            }
        }
    }
}


