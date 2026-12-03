package com.alexey.main.presentation.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alexey.main.domain.model.Vacancy
import com.alexey.main.domain.repository.FavoritesRepository
import com.alexey.main.domain.usecase.GetVacancyUseCase
import kotlinx.coroutines.launch

class VacancyDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    getVacancy: GetVacancyUseCase,
    private val favoritesRepository: FavoritesRepository,
) : ViewModel() {
    private val id: String = savedStateHandle["id"] ?: ""
    val vacancy: Vacancy? = getVacancy(id)

    fun addToFavorites(vacancy: Vacancy) {
        viewModelScope.launch {
            favoritesRepository.add(vacancy)
        }
    }
}
