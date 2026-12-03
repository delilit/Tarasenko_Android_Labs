package com.alexey.main.presentation.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.alexey.main.domain.model.Vacancy
import com.alexey.main.domain.usecase.GetVacancyUseCase

class VacancyDetailsViewModel(
    savedStateHandle: SavedStateHandle,
    getVacancy: GetVacancyUseCase,
) : ViewModel() {
    private val id: String = savedStateHandle["id"] ?: ""
    val vacancy: Vacancy? = getVacancy(id)
}
