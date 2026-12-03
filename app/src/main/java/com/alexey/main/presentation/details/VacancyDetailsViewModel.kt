package com.alexey.main.presentation.details

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.alexey.main.data.testVacancies
import com.alexey.main.domain.model.Vacancy

class VacancyDetailsViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {
    private val id: String? = savedStateHandle["id"]
    val vacancy: Vacancy = testVacancies.first { it.id == id }
}
