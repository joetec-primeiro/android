package com.ejesusprimeiro.controleosv11.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.AzulEscuro
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.Turquesa

@Composable
fun LogoControleOs() {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text(
            text = "Controle",
            fontSize = 42.sp,
            fontWeight = FontWeight.ExtraBold,
            color = AzulEscuro
        )
        // O Ícone "O" estilizado
        Box(
            modifier = Modifier.size(45.dp),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                progress = 0.8f,
                modifier = Modifier.fillMaxSize(),
                color = Turquesa,
                strokeWidth = 6.dp,
                trackColor = Color.Transparent
            )
            // Pequeno ponto ou ponteiro interno
            Box(
                modifier = Modifier
                    .size(4.dp)
                    .padding(top = 2.dp)
            ) {
                // Simbolizando o detalhe interno
            }
        }
        Text(
            text = "s",
            fontSize = 42.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Turquesa
        )
    }
}