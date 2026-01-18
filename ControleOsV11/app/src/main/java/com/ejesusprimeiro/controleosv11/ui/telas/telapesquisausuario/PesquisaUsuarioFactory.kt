package com.ejesusprimeiro.controleosv11.ui.telas.telapesquisausuario

import com.ejesusprimeiro.controleosv11.ui.telas.telapesquisausuario.PesquisaUsuarioViewModel



import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ejesusprimeiro.controleosv11.data.datastore.SessionDataStore



class PesquisaUsuarioFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PesquisaUsuarioViewModel::class.java)) {
            val sessionDataStore = SessionDataStore(context)
            @Suppress("UNCHECKED_CAST")
            // PASSAR CONTEXT E SESSIONDATASTORE
            return PesquisaUsuarioViewModel(context, sessionDataStore) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}