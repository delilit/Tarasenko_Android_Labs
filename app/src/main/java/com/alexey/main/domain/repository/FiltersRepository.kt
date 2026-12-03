package com.alexey.main.domain.repository

import kotlinx.coroutines.flow.Flow

interface FiltersRepository {
    val text: Flow<String>
    suspend fun saveText(text: String)
}
