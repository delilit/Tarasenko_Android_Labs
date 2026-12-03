package com.alexey.main.feature.profile.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alexey.main.feature.profile.domain.repository.ProfileRepository
import kotlinx.coroutines.launch
import java.io.File

class ProfileViewModel(private val repository: ProfileRepository) : ViewModel() {

    val profile = repository.profile

    fun downloadResume(onResult: (File?) -> Unit) {
        viewModelScope.launch {
            val file = try {
                repository.downloadResume(profile.value.resumeUrl)
            } catch (e: Exception) {
                null
            }
            onResult(file)
        }
    }
}
