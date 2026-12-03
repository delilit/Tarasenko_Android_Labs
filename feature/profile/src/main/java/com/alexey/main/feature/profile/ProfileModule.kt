package com.alexey.main.feature.profile

import com.alexey.main.feature.profile.data.local.ProfileRepositoryImpl
import com.alexey.main.feature.profile.data.reminder.AlarmReminderScheduler
import com.alexey.main.feature.profile.domain.repository.ProfileRepository
import com.alexey.main.feature.profile.domain.repository.ReminderScheduler
import com.alexey.main.feature.profile.presentation.EditProfileViewModel
import com.alexey.main.feature.profile.presentation.ProfileViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val profileModule = module {
    single<ProfileRepository> { ProfileRepositoryImpl(androidContext()) }
    single<ReminderScheduler> { AlarmReminderScheduler(androidContext()) }

    viewModel { ProfileViewModel(get()) }
    viewModel { EditProfileViewModel(get(), get()) }
}
