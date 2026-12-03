package com.alexey.main.presentation.vacancies

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import org.koin.androidx.compose.koinViewModel

@Composable
fun VacanciesScreen(
    onVacancyClick: (String) -> Unit,
    viewModel: VacanciesViewModel = koinViewModel(),
) {
    val state = viewModel.state.collectAsState().value

    when (state) {
        is VacanciesState.Loading -> CircularProgressIndicator()
        is VacanciesState.Error -> Text(state.message)
        is VacanciesState.Content -> LazyColumn {
            items(state.vacancies) { vacancy ->
                VacancyCard(vacancy, onClick = { onVacancyClick(vacancy.id) })
            }
        }
    }
}
