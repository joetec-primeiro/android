package com.ejesusprimeiro.controleosv11.ui.components

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.ejesusprimeiro.controleosv11.ui.telas.activitys.InicialActivity
import com.ejesusprimeiro.controleosv11.ui.telas.inicial.AzulEscuro

@Composable
fun AppTopBar(
    onMenuClick: () -> Unit   // abre o Drawer
) {
    val context = LocalContext.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Gray)
            .statusBarsPadding()
            .height(64.dp)
            .padding(horizontal = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        // ☰ MENU → abre Drawer
        IconButton(onClick = onMenuClick) {
            Icon(
                imageVector = Icons.Default.Menu,
                contentDescription = "Menu",
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // 🔷 LOGO (inalterado)
        LogoControleOs()

        Spacer(modifier = Modifier.weight(1f))

        // 🏠 HOME → vai para InicialActivity
        IconButton(
            onClick = {
                val intent = Intent(context, InicialActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                context.startActivity(intent)
            }
        ) {
            Icon(
                imageVector = Icons.Default.Home,
                contentDescription = "Tela Inicial",
                tint = Color.White
            )
        }
    }
}
