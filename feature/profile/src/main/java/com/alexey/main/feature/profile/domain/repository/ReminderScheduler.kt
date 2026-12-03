package com.alexey.main.feature.profile.domain.repository

interface ReminderScheduler {
    fun schedule(time: String, name: String)
}
