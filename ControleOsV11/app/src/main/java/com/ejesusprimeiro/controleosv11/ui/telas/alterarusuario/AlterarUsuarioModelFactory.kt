package com.ejesusprimeiro.controleosv11.ui.telas.alterarusuario

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ejesusprimeiro.controleosv11.data.remote.RetrofitClient

class AlterarUsuarioModelFactory(
    private val context: Context
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AlterarUsuarioViewModel::class.java)) {

            val apiService = RetrofitClient.getApiService(context)

            @Suppress("UNCHECKED_CAST")
            return AlterarUsuarioViewModel(apiService) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}