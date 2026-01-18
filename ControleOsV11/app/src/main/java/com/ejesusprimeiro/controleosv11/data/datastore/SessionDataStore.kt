package com.ejesusprimeiro.controleosv11.data.datastore

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Extensão do DataStore
//private val Context.dataStore by preferencesDataStore(name = "session")

class SessionDataStore(private val context: Context) {

    companion object {
        val TOKEN = stringPreferencesKey("token")

        val ID = stringPreferencesKey("id")
        val NOME = stringPreferencesKey("nome")
        val TIPO = stringPreferencesKey("tipo")
    }

    // FLOWS =========================
    val tokenFlow: Flow<String> =
        context.dataStore.data.map { prefs ->
            prefs[TOKEN] ?: ""
        }

    val idFlow: Flow<String> =
        context.dataStore.data.map { prefs ->
            prefs[ID] ?: ""
        }

    val nomeFlow: Flow<String> =
        context.dataStore.data.map { prefs ->
            prefs[NOME] ?: ""
        }
    val tipoFlow: Flow<String> =
        context.dataStore.data.map { prefs ->
            prefs[TIPO] ?: ""
        }


    // SALVAR ========================
    suspend fun salvarSessao(
        token: String,id: String,
        nome: String,
        tipo: String
    ) {
        context.dataStore.edit { prefs ->
            prefs[TOKEN] = token
            prefs[ID]=id.toString()
            prefs[NOME] = nome
            prefs[TIPO] = tipo
        }
    }

    // LIMPAR ========================
    suspend fun limparSessao() {
        context.dataStore.edit { it.clear() }
    }
}
