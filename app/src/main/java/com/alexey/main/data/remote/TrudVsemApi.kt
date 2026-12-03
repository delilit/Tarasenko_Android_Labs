package com.alexey.main.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface TrudVsemApi {
    @GET("vacancies")
    suspend fun getVacancies(
        @Query("limit") limit: Int,
        @Query("text") text: String?,
    ): VacanciesResponse
}
