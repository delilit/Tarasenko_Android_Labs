package com.alexey.main.domain.model

data class Vacancy(
    val id: String,
    val jobName: String,
    val companyName: String,
    val region: String,
    val salary: Int,
    val date: String,
)
