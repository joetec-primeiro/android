package com.ejesusprimeiro.controleosv11.ui.telas.inicial

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ejesusprimeiro.controleosv11.data.datastore.SessionDataStore

// Esta classe é a "fábrica" que sabe como construir um TelaInicialViewModel.
class TelaInicialViewModelFactory(private val context: Context) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Verifica se a classe que o Android está tentando criar é a TelaInicialViewModel
        if (modelClass.isAssignableFrom(TelaInicialViewModel::class.java)) {
            // Se for, nós a construímos manualmente, fornecendo a dependência SessionDataStore.
            @Suppress("UNCHECKED_CAST")
            return TelaInicialViewModel(SessionDataStore(context.applicationContext)) as T
        }
        // Se não for a classe que esperamos, lança um erro.
        throw IllegalArgumentException("Classe de ViewModel desconhecida")
    }
}
