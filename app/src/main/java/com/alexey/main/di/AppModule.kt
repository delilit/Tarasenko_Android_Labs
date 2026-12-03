package com.alexey.main.di

import com.alexey.main.data.VacancyRepositoryImpl
import com.alexey.main.data.remote.TrudVsemApi
import com.alexey.main.domain.repository.VacancyRepository
import com.alexey.main.domain.usecase.GetVacanciesUseCase
import com.alexey.main.domain.usecase.GetVacancyUseCase
import com.alexey.main.presentation.details.VacancyDetailsViewModel
import com.alexey.main.presentation.vacancies.VacanciesViewModel
import okhttp3.OkHttpClient
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

val appModule = module {
    single<TrudVsemApi> {
        val client = OkHttpClient.Builder()
            .readTimeout(60, TimeUnit.SECONDS)
            .build()
        Retrofit.Builder()
            .baseUrl("https://opendata.trudvsem.ru/api/v1/")
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TrudVsemApi::class.java)
    }
    single<VacancyRepository> { VacancyRepositoryImpl(get()) }

    factory { GetVacanciesUseCase(get()) }
    factory { GetVacancyUseCase(get()) }

    viewModel { VacanciesViewModel(get()) }
    viewModel { VacancyDetailsViewModel(get(), get()) }
}
