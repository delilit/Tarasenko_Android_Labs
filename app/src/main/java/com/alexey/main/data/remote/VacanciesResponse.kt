package com.alexey.main.data.remote

import com.google.gson.annotations.SerializedName

data class VacanciesResponse(val results: Results?)

data class Results(val vacancies: List<VacancyItem>?)

data class VacancyItem(val vacancy: VacancyDto)

data class VacancyDto(
    val id: String,
    @SerializedName("job-name") val jobName: String?,
    val company: CompanyDto?,
    val region: RegionDto?,
    @SerializedName("salary_min") val salaryMin: Double?,
    @SerializedName("creation-date") val creationDate: String?,
)

data class CompanyDto(val name: String?)

data class RegionDto(val name: String?)
