package com.alexey.main.feature.profile.data.local

import android.content.Context
import com.alexey.main.feature.profile.domain.model.Profile
import com.alexey.main.feature.profile.domain.repository.ProfileRepository
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.withContext
import java.io.File
import java.net.URL

class ProfileRepositoryImpl(private val context: Context) : ProfileRepository {

    private val file = File(context.filesDir, "profile.json")

    override val profile = MutableStateFlow(load())

    private fun load(): Profile {
        if (!file.exists()) return Profile()
        return Gson().fromJson(file.readText(), Profile::class.java)
    }

    override suspend fun save(newProfile: Profile) = withContext(Dispatchers.IO) {
        file.writeText(Gson().toJson(newProfile))
        profile.value = newProfile
    }

    override suspend fun downloadResume(url: String): File = withContext(Dispatchers.IO) {
        val resume = File(context.cacheDir, "resume.pdf")
        resume.writeBytes(URL(url).readBytes())
        resume
    }
}
