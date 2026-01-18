package com.ejesusprimeiro.compose.componentes

import android.R
import android.R.attr.onClick
import android.widget.Button
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Botao(
    texto: String,
    onClick:()-> Unit
){
    Button(onClick = onClick) {
Text(text = "+")
    Text(text = texto)
    Text(text = "+")}
}
@Composable
fun PerfilUsuario(
    texto: String,

){ Column( modifier = Modifier
    .clip(CircleShape)
    .width(200.dp)
    .height(200.dp)
    .background(Color.Blue),
    horizontalAlignment = Alignment.CenterHorizontally,
    verticalArrangement = Arrangement.Center
    // .padding(start = 40.dp,top = 40.dp, end = 20.dp, bottom = 20.dp)

) {
    Text(
       text = texto,
        fontSize = 32.sp,
        color = Color.Black,


        )

}}

/*
@Preview
@Composable
fun BotaoPreview() {
    Botao(texto = "Emerson") {
        println("Botão clicado!")
    }


}*/
