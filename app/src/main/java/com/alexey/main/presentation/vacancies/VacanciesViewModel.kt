package com.alexey.main.presentation.vacancies

import androidx.lifecycle.ViewModel
import com.alexey.main.data.testVacancies
import com.alexey.main.domain.model.Vacancy

class VacanciesViewModel : ViewModel() {
    val vacancies: List<Vacancy> = testVacancies
}
