package com.alexey.main.domain.repository

import com.alexey.main.domain.model.Vacancy

interface VacancyRepository {
    suspend fun getVacancies(text: String): List<Vacancy>
    fun getVacancy(id: String): Vacancy?
}
