package com.alexey.main.domain.repository

interface ReminderScheduler {
    fun schedule(time: String, name: String)
}
