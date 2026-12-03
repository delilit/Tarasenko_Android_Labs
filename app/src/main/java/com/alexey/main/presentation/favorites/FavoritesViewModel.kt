package com.alexey.main.presentation.favorites

import androidx.lifecycle.ViewModel
import com.alexey.main.domain.model.Vacancy
import com.alexey.main.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow

class FavoritesViewModel(repository: FavoritesRepository) : ViewModel() {
    val favorites: Flow<List<Vacancy>> = repository.favorites
}
