package com.alexey.main.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alexey.main.domain.model.Profile
import com.alexey.main.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch

class EditProfileViewModel(private val repository: ProfileRepository) : ViewModel() {

    val name = MutableStateFlow(repository.profile.value.name)
    val avatarUri = MutableStateFlow(repository.profile.value.avatarUri)
    val resumeUrl = MutableStateFlow(repository.profile.value.resumeUrl)

    fun save(onDone: () -> Unit) {
        viewModelScope.launch {
            repository.save(Profile(name.value, avatarUri.value, resumeUrl.value))
            onDone()
        }
    }
}
