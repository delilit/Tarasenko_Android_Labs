package com.alexey.main.feature.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alexey.main.feature.profile.domain.model.Profile
import com.alexey.main.feature.profile.domain.repository.ProfileRepository
import com.alexey.main.feature.profile.domain.repository.ReminderScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class EditProfileViewModel(
    private val repository: ProfileRepository,
    private val reminderScheduler: ReminderScheduler,
) : ViewModel() {

    val name = MutableStateFlow(repository.profile.value.name)
    val avatarUri = MutableStateFlow(repository.profile.value.avatarUri)
    val resumeUrl = MutableStateFlow(repository.profile.value.resumeUrl)
    val lessonTime = MutableStateFlow(repository.profile.value.lessonTime)

    fun isTimeValid(time: String): Boolean = Regex("([01][0-9]|2[0-3]):[0-5][0-9]").matches(time)

    fun save(onDone: () -> Unit) {
        viewModelScope.launch {
            repository.save(Profile(name.value, avatarUri.value, resumeUrl.value, lessonTime.value))
            reminderScheduler.schedule(lessonTime.value, name.value)
            onDone()
        }
    }
}
