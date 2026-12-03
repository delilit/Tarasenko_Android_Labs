package com.alexey.main.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.alexey.main.domain.repository.FiltersRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "filters")
private val TEXT_KEY = stringPreferencesKey("text")

class FiltersRepositoryImpl(private val context: Context) : FiltersRepository {

    override val text: Flow<String> = context.dataStore.data.map { prefs -> prefs[TEXT_KEY] ?: "" }

    override suspend fun saveText(text: String) {
        context.dataStore.edit { prefs -> prefs[TEXT_KEY] = text }
    }
}
