package com.ejesusprimeiro.controleosv11.ui.telas.telalogin


import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ejesusprimeiro.controleosv11.data.datastore.SessionDataStore
class LoginViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            // Criamos o DataStore
            val sessionDataStore = SessionDataStore(context.applicationContext)

            // AGORA PASSAMOS OS DOIS: o context e o sessionDataStore
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(context, sessionDataStore) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}