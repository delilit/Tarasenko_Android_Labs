package com.alexey.main.feature.profile.domain.repository

import com.alexey.main.feature.profile.domain.model.Profile
import kotlinx.coroutines.flow.StateFlow
import java.io.File

interface ProfileRepository {
    val profile: StateFlow<Profile>
    suspend fun save(newProfile: Profile)
    suspend fun downloadResume(url: String): File
}
