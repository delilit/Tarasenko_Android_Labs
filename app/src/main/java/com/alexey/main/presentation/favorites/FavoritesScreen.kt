package com.alexey.main.presentation.favorites

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import com.alexey.main.presentation.vacancies.VacancyCard
import org.koin.androidx.compose.koinViewModel

@Composable
fun FavoritesScreen(viewModel: FavoritesViewModel = koinViewModel()) {
    val favorites = viewModel.favorites.collectAsState(initial = emptyList()).value

    LazyColumn {
        items(favorites) { vacancy ->
            VacancyCard(vacancy, onClick = {})
        }
    }
}
