package com.alexey.main.di

import androidx.room.Room
import com.alexey.main.data.VacancyRepositoryImpl
import com.alexey.main.data.local.AppDatabase
import com.alexey.main.data.local.FavoritesRepositoryImpl
import com.alexey.main.data.local.FiltersRepositoryImpl
import com.alexey.main.data.local.ProfileRepositoryImpl
import com.alexey.main.data.reminder.AlarmReminderScheduler
import com.alexey.main.data.remote.TrudVsemApi
import com.alexey.main.domain.repository.FavoritesRepository
import com.alexey.main.domain.repository.FiltersRepository
import com.alexey.main.domain.repository.ProfileRepository
import com.alexey.main.domain.repository.ReminderScheduler
import com.alexey.main.domain.repository.VacancyRepository
import com.alexey.main.domain.usecase.GetVacanciesUseCase
import com.alexey.main.domain.usecase.GetVacancyUseCase
import com.alexey.main.presentation.details.VacancyDetailsViewModel
import com.alexey.main.presentation.favorites.FavoritesViewModel
import com.alexey.main.presentation.filters.FilterBadgeCache
import com.alexey.main.presentation.filters.FiltersViewModel
import com.alexey.main.presentation.profile.EditProfileViewModel
import com.alexey.main.presentation.profile.ProfileViewModel
import com.alexey.main.presentation.vacancies.VacanciesViewModel
import okhttp3.OkHttpClient
import org.koin.android.ext.koin.androidContext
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
    single {
        Room.databaseBuilder(androidContext(), AppDatabase::class.java, "app.db").build()
    }
    single<VacancyRepository> { VacancyRepositoryImpl(get()) }
    single<FiltersRepository> { FiltersRepositoryImpl(androidContext()) }
    single<FavoritesRepository> { FavoritesRepositoryImpl(get<AppDatabase>().favoriteDao()) }
    single<ProfileRepository> { ProfileRepositoryImpl(androidContext()) }
    single<ReminderScheduler> { AlarmReminderScheduler(androidContext()) }
    single { FilterBadgeCache() }

    factory { GetVacanciesUseCase(get()) }
    factory { GetVacancyUseCase(get()) }

    viewModel { VacanciesViewModel(get(), get(), get()) }
    viewModel { VacancyDetailsViewModel(get(), get(), get()) }
    viewModel { FiltersViewModel(get(), get()) }
    viewModel { FavoritesViewModel(get()) }
    viewModel { ProfileViewModel(get()) }
    viewModel { EditProfileViewModel(get(), get()) }
}
