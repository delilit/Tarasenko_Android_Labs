package com.alexey.main.data.local

import com.alexey.main.domain.model.Vacancy
import com.alexey.main.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoritesRepositoryImpl(private val dao: FavoriteDao) : FavoritesRepository {

    override val favorites: Flow<List<Vacancy>> = dao.getAll().map { list ->
        list.map { Vacancy(it.id, it.jobName, it.companyName, it.region, it.salary, it.date) }
    }

    override suspend fun add(vacancy: Vacancy) {
        dao.insert(
            FavoriteEntity(
                vacancy.id, vacancy.jobName, vacancy.companyName,
                vacancy.region, vacancy.salary, vacancy.date,
            )
        )
    }
}
