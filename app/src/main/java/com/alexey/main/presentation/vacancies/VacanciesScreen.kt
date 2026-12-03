package com.alexey.main.presentation.vacancies

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import org.koin.androidx.compose.koinViewModel

@Composable
fun VacanciesScreen(
    onVacancyClick: (String) -> Unit,
    onFiltersClick: () -> Unit,
    viewModel: VacanciesViewModel = koinViewModel(),
) {
    val state = viewModel.state.collectAsState().value
    val showBadge = viewModel.showBadge.collectAsState().value

    Column {
        Button(onClick = onFiltersClick) {
            BadgedBox(badge = { if (showBadge) Badge() }) {
                Text("Фильтры")
            }
        }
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
}
