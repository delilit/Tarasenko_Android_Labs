package com.alexey.main.domain.repository

import com.alexey.main.domain.model.Vacancy
import kotlinx.coroutines.flow.Flow

interface FavoritesRepository {
    val favorites: Flow<List<Vacancy>>
    suspend fun add(vacancy: Vacancy)
}
