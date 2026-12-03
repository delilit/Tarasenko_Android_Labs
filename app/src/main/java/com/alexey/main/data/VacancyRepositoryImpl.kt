package com.alexey.main.data

import com.alexey.main.data.remote.TrudVsemApi
import com.alexey.main.data.remote.VacancyDto
import com.alexey.main.domain.model.Vacancy
import com.alexey.main.domain.repository.VacancyRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class VacancyRepositoryImpl(private val api: TrudVsemApi) : VacancyRepository {

    private var loaded: List<Vacancy> = emptyList()

    override suspend fun getVacancies(text: String): List<Vacancy> = withContext(Dispatchers.IO) {
        val response = api.getVacancies(limit = 30, text = text.ifEmpty { null })
        loaded = response.results?.vacancies.orEmpty().map { toVacancy(it.vacancy) }
        loaded
    }

    override fun getVacancy(id: String): Vacancy? = loaded.find { it.id == id }

    private fun toVacancy(dto: VacancyDto) = Vacancy(
        id = dto.id,
        jobName = dto.jobName ?: "",
        companyName = dto.company?.name ?: "",
        region = dto.region?.name ?: "",
        salary = dto.salaryMin?.toInt() ?: 0,
        date = dto.creationDate ?: "",
    )
}
