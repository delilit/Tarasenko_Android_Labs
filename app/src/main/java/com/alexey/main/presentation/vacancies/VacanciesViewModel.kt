package com.alexey.main.presentation.vacancies

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alexey.main.domain.model.Vacancy
import com.alexey.main.domain.repository.FiltersRepository
import com.alexey.main.domain.usecase.GetVacanciesUseCase
import com.alexey.main.presentation.filters.FilterBadgeCache
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

sealed interface VacanciesState {
    data object Loading : VacanciesState
    data class Error(val message: String) : VacanciesState
    data class Content(val vacancies: List<Vacancy>) : VacanciesState
}

class VacanciesViewModel(
    private val getVacancies: GetVacanciesUseCase,
    filtersRepository: FiltersRepository,
    badgeCache: FilterBadgeCache,
) : ViewModel() {

    val state = MutableStateFlow<VacanciesState>(VacanciesState.Loading)
    val showBadge = badgeCache.showBadge

    init {
        viewModelScope.launch {
            filtersRepository.text.collectLatest { text ->
                badgeCache.showBadge.value = text.isNotEmpty()
                state.value = VacanciesState.Loading
                state.value = try {
                    VacanciesState.Content(getVacancies(text))
                } catch (e: Exception) {
                    VacanciesState.Error("Ошибка загрузки: ${e.message}")
                }
            }
        }
    }
}
