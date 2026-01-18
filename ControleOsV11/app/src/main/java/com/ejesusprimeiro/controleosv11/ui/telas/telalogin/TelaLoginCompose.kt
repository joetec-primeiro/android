package com.ejesusprimeiro.controleosv11.ui.telas.telalogin

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ejesusprimeiro.controleosv11.R
import com.ejesusprimeiro.controleosv11.ui.telas.activitys.CadastroUsuarioActivity
import com.ejesusprimeiro.controleosv11.ui.theme.ControleOsTheme
import com.ejesusprimeiro.controleosv11.ui.telas.telacadastro.CadastroUsuarioCompose
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.viewModelFactory
import com.ejesusprimeiro.controleosv11.ui.telas.activitys.InicialActivity
import androidx.compose.material3.Icon
@Composable
fun telaLogin(
    name: String,
   // viewModel: LoginViewModel = androidx.lifecycle.viewmodel.compose.viewModel()
) { val context = LocalContext.current
    val viewModelFactory = remember { LoginViewModelFactory(context) }
    val viewModel: LoginViewModel = viewModel(factory = viewModelFactory)
    var senhaVisivel by remember { mutableStateOf(false) }


    LaunchedEffect(viewModel.loginSucesso) {
        if (viewModel.loginSucesso) {

            val intent = Intent(context, InicialActivity::class.java)
           // intent.putExtra("TOKEN", viewModel.token)
            intent.flags =
                Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            context.startActivity(intent)
            viewModel.onLoginConsumido()
        }}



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
        ) {

            Image(
                painter = painterResource(R.drawable.logocontroleos),
                contentDescription = "Logo ControleOS",
                modifier = Modifier.width(200.dp)
            )

           // Text(text = name, fontSize = 30.sp)

            Text(
                text = viewModel.loginStatus,
                color = if (viewModel.loginStatus.contains("Sucesso")) Color.Green else Color.Red,
                modifier = Modifier.padding(vertical = 8.dp)

            )
            /*Text(
                text = viewModel.token,
                color= Color.Red,
                modifier = Modifier.padding(vertical = 8.dp)

            )*/

       /*     TextField(
                value = viewModel.loginemail,
                onValueChange = { viewModel.setEmail(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email") }
            )*/

            TextField(
                value = viewModel.loginemail,
                onValueChange = { viewModel.setEmail(it) },
                modifier = Modifier.fillMaxWidth(),
                label = { Text("Email") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true
            )

            // CAMPO SENHA COM "OLHINHO"
            TextField(
                value = viewModel.senha,
                onValueChange = { viewModel.onSenhaChange(it) },
                modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                label = { Text("Senha") },
                singleLine = true,
                // Lógica de esconder/mostrar
                visualTransformation = if (senhaVisivel) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    val image = if (senhaVisivel) Icons.Filled.Visibility else Icons.Filled.VisibilityOff
                    val description = if (senhaVisivel) "Esconder senha" else "Mostrar senha"

                    IconButton(onClick = { senhaVisivel = !senhaVisivel }) {
                        Icon(
                            imageVector = image,
                            contentDescription = description
                        )
                    }
                }
            )

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                onClick = {
                    viewModel.botaoLogar()
                }
            ) {
                Text("Logar")
            }
            /*Button(
                onClick = {
                    // Abre a tela de cadastro diretamente
                    val intent = Intent(context, CadastroUsuarioActivity::class.java)

                    intent.putExtra("TOKEN",viewModel.token) // opcional, se você quiser passar o token

                    context.startActivity(intent)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            ) {
                Text("Ir para Cadastro")
            }// fim segundo botão*/





        }
    }
}
@Preview(showBackground = true)
@Composable
fun telaLoginPreview() {
    ControleOsTheme{
        telaLogin("")

    }
}

