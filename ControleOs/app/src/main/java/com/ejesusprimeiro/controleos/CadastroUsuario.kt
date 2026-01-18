package com.ejesusprimeiro.controleos

import android.R.attr.title
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ejesusprimeiro.controleos.ui.theme.ControleOsTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Response
import android.R.attr.title


class CadastroUsuario  : ComponentActivity() { // inicia classe CadastroUsuario


        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)

            val token = intent.getStringExtra("TOKEN") ?: ""
            Log.d("TOKEN_RECEBIDO", token)
            setContent {
                ControleOsTheme {
                    telaCadastroUsuario(token = token, title = "Cadastro")
                    //telaCadastroUsuario(token = token)
                    //telaCadastroUsuario("Cadastro")

                }//
            }
        }
    }



// finaliza classe CadastroUsuario

//começa teste
fun cadastrarUsuario(

    nome: String,

    email: String,

    registro: String,

    tipo: String,

    password: String,

    token: String

) {
// Limpe o token antes de usar!
    val cleanedToken = token.trim()
    val authorizationHeader = "Bearer $cleanedToken"
    val request = Models.CadastroUsuarioRequest(

        nome = nome,

        email = email,

        registro = registro,

        tipo = tipo,

        password= password

    )

   // val authorizationHeader = "Bearer $token"

    CoroutineScope(Dispatchers.IO).launch {

        try {

            val response = RetrofitClient.apiService.cadastrarUsuario(

                request,

                token = authorizationHeader



            )



            Log.i("API", "Usuário cadastrado: ${response.cadastrousuario}")



        } catch (e: retrofit2.HttpException) {
            // Captura erros de resposta HTTP (401, 403, 422, 500)
            val errorBody = e.response()?.errorBody()?.string() ?: "Corpo do erro vazio."
            Log.e("API_HTTP_ERRO", "Status: ${e.code()}, Detalhes: $errorBody")

        } catch (e: Exception) {
            // Captura erros de rede/conexão genéricos (DNS, Timeout)
            Log.e("API_GENERICO_ERRO", "Erro de rede/conexão: ${e.message}")
        }
    }
}


// finaliza teste

    @Composable
    fun telaCadastroUsuario(
        token: String, title: String
             // token recebido da Activity
    )
    {
        var txnome by remember { mutableStateOf("") }
        var txregistro by remember { mutableStateOf("") }
        var txemail by remember { mutableStateOf("") }
        var txtipo by remember { mutableStateOf("") }
        var txpassword by remember { mutableStateOf("") }


        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        )
        {
            Column(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            )
            {
                Text("Token recebido: $token")

                Text(
                    text = "Cadastro de usuário",
                    fontSize = 20.sp,
                    color = Color.Black
                ) // finaliza  texto Cadastro usuário

                TextField(
                    modifier = Modifier.padding(8.dp).padding(top = 8.dp),
                    value = txnome,
                    label = { Text(text = "Nome") },
                    onValueChange = { onvaluenome ->
                        txnome = onvaluenome
                    }

                ) // finaliza campo texto tx nome

                TextField(
                    modifier = Modifier.padding(8.dp),
                    value = txregistro,
                    label = { Text(text = "Registro") },
                    onValueChange = { onvalueregistro ->
                        txregistro = onvalueregistro
                    }
                )// finaliza campo texto txregistro

                TextField(
                    modifier = Modifier.padding(8.dp),
                    value = txemail,
                    label = { Text(text = "E-mail") },
                    onValueChange = { onvalueemail ->
                        txemail = onvalueemail
                    }
                )// finaliza campo texto txemail

                TextField(
                    modifier = Modifier.padding(8.dp),
                    value = txtipo,
                    label = { Text(text = "Administrador,Solicitante,Executor") },
                    onValueChange = { onvaluetipo ->
                        txtipo = onvaluetipo
                    }
                )// finaliza campo texto txtipo
                TextField(
                    modifier = Modifier.padding(8.dp),
                    value = txpassword,
                    label = { Text(text = "password") },
                    onValueChange = { onvaluepassword ->
                        txpassword = onvaluepassword
                    }
                )// finaliza campo texto txtipo

                Button(
                    onClick = {
                        cadastrarUsuario(txnome, txemail, txregistro, txtipo,txpassword, token = token,
                        )},
                    modifier = Modifier.padding(8.dp)
                        .fillMaxWidth()
                        .padding(top = 8.dp)

                )
                {
                    Text("Cadastrar")

                }// finaliza button

            }//finaliza column

        }//finaliza box

    }// finaliza fun telaCadastroUsuario

@Preview(showBackground = true)
@Composable
fun telaCadastroUsuarioPreview() {
   ControleOsTheme {
        telaCadastroUsuario("texto", title = "",)
   }



}// finaliza função CadastroUsuarioPreview