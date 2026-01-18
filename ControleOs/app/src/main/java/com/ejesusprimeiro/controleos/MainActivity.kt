package com.ejesusprimeiro.controleos

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.PixelCopy.request
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ejesusprimeiro.controleos.ui.theme.ControleOsTheme
import kotlinx.coroutines.launch

// IMPORTANTE: Assumindo que essas classes/objetos (e as dependências) existem e estão corretos:
import com.ejesusprimeiro.controleos.LoginRequest
import com.ejesusprimeiro.controleos.RetrofitClient
import kotlin.jvm.java

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ControleOsTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    telaLogin(
                        name = "Android",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun telaLogin(name: String, modifier: Modifier = Modifier) { // INICIO TELA LOGIN
    val context = LocalContext.current
    var loginemail by remember { mutableStateOf("") }
    var senha by remember { mutableStateOf("") }
    var token by remember { mutableStateOf("") }
    // Variável para exibir o status do login para o usuário
    var loginStatus by remember { mutableStateOf("Aguardando login...") }

    // Obtenha o CoroutineScope para iniciar a chamada assíncrona
    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(0.5f)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) { // inicio da coluna

            Text(
                text = "$name!",
                fontSize = 30.sp
            )

            // Exibir status do login
            Text(
                text = loginStatus,
                color = if (loginStatus.contains("Sucesso")) Color.Green else Color.Red, // <--- CORRIGIDO
                modifier = Modifier.padding(vertical = 8.dp)
            )

            // Campo de Email
            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                value = loginemail,
                onValueChange = { txemail ->
                    loginemail = txemail
                },
                label = { Text("Email") }
            )

            // Campo de Senha
            TextField(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                value = senha,
                onValueChange = { txsenha ->
                    senha = txsenha
                },
                label = { Text("Senha") }
            )

            // BOTÃO DE LOGIN COM A LÓGICA CORRIGIDA
            Button(
                onClick = {
                    // 1. Inicia uma Coroutine para não travar a UI
                    coroutineScope.launch {
                        // 2. Prepara a requisição
                        val request = Models.LoginRequest(
                            email = loginemail,
                            password = senha // O nome do campo deve ser 'password'
                        )

                        try {
                            // 3. Chama a API
                            val response = RetrofitClient.apiService.login(request)
                            val loginResponse: Models.LoginResponse = RetrofitClient.apiService.login(request)
                            token = loginResponse.token.toString()
                            // 4. Sucesso! Atualiza o status
                            Log.d("API_SUCCESS", "Token: ${response.token}")
                            loginStatus = "Sucesso! Usuário: ${response.user.nome}"
                            // Aqui você adicionaria a navegação para a próxima tela

                        } catch (e: Exception) {
                            // 5. Trata a falha
                            val message = e.message ?: "Erro desconhecido"
                            Log.e("API_ERROR", "Falha no login: $message")
                            loginStatus = "Falha no login. Credenciais inválidas ou erro de rede. Erro: $message"
                        }
                    } // Fim da coroutine.launch
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text(text = "Logar")
            }

            Button(
                onClick = {
                    // Abre a tela de cadastro diretamente
                    val intent = Intent(context, CadastroUsuario::class.java)

                   intent.putExtra("TOKEN",token) // opcional, se você quiser passar o token

                    context.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text("Ir para Cadastro")
            }



        } // fim da coluna
    } // fim tela login
}

@Preview(showBackground = true)
@Composable
fun telaLoginPreview() {
    ControleOsTheme {
        telaLogin("FAÇA LOGIN")
    }
}