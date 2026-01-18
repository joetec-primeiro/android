package com.ejesusprimeiro.controleosv11.ui.telas.telacadastro

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ejesusprimeiro.controleosv11.data.datastore.SessionDataStore

class CadastroUsuarioModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(CadastroUsuarioViewModel::class.java)) {
            // 1. Criamos a instância do SessionDataStore usando o context
            val sessionDataStore = SessionDataStore(context)

            // 2. Passamos PRIMEIRO o context e DEPOIS o sessionDataStore
            // conforme definimos no construtor da ViewModel
            @Suppress("UNCHECKED_CAST")
            return CadastroUsuarioViewModel(context, sessionDataStore) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}