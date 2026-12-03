package com.alexey.main.domain.usecase

import com.alexey.main.domain.model.Vacancy
import com.alexey.main.domain.repository.VacancyRepository

class GetVacanciesUseCase(private val repository: VacancyRepository) {
    suspend operator fun invoke(text: String): List<Vacancy> = repository.getVacancies(text)
}
