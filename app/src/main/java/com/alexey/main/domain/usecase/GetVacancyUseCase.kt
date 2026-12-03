package com.alexey.main.domain.usecase

import com.alexey.main.domain.model.Vacancy
import com.alexey.main.domain.repository.VacancyRepository

class GetVacancyUseCase(private val repository: VacancyRepository) {
    operator fun invoke(id: String): Vacancy? = repository.getVacancy(id)
}
