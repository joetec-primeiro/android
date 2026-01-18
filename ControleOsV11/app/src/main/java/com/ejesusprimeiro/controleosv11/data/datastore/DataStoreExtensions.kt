package com.ejesusprimeiro.controleosv11.data.datastore



import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
// ⚠️ TEM que ser fora de qualquer classe
val Context.dataStore by preferencesDataStore(name = "session")
