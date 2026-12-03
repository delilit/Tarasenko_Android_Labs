package com.alexey.main.presentation.vacancies

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.alexey.main.domain.model.Vacancy

@Composable
fun VacancyCard(vacancy: Vacancy, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth().padding(8.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(vacancy.jobName)
            Text(vacancy.companyName)
            Text("${vacancy.salary} ₽")
        }
    }
}
