package com.alexey.main.presentation.vacancies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alexey.main.domain.model.Vacancy
import com.alexey.main.domain.usecase.GetVacanciesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

sealed interface VacanciesState {
    data object Loading : VacanciesState
    data class Error(val message: String) : VacanciesState
    data class Content(val vacancies: List<Vacancy>) : VacanciesState
}

class VacanciesViewModel(private val getVacancies: GetVacanciesUseCase) : ViewModel() {

    val state = MutableStateFlow<VacanciesState>(VacanciesState.Loading)

    init {
        viewModelScope.launch {
            state.value = try {
                VacanciesState.Content(getVacancies())
            } catch (e: Exception) {
                VacanciesState.Error("Ошибка загрузки: ${e.message}")
            }
        }
    }
}
