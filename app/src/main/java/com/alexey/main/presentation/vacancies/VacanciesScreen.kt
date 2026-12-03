package com.alexey.main.presentation.vacancies

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun VacanciesScreen(
    onVacancyClick: (String) -> Unit,
    viewModel: VacanciesViewModel = viewModel(),
) {
    LazyColumn {
        items(viewModel.vacancies) { vacancy ->
            VacancyCard(vacancy, onClick = { onVacancyClick(vacancy.id) })
        }
    }
}
