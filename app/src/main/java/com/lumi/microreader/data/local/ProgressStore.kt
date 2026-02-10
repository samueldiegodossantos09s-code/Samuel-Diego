package com.lumi.microreader.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "reader_progress")

class ProgressStore(private val context: Context) {
    private val currentIndexKey = intPreferencesKey("current_index")

    val currentIndexFlow: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[currentIndexKey] ?: 0
    }

    suspend fun saveCurrentIndex(index: Int) {
        context.dataStore.edit { preferences ->
            preferences[currentIndexKey] = index
        }
    }
}
