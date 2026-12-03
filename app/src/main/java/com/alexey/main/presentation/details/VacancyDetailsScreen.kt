package com.alexey.main.presentation.details

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.constraintlayout.compose.ConstraintLayout
import org.koin.androidx.compose.koinViewModel

@Composable
fun VacancyDetailsScreen(viewModel: VacancyDetailsViewModel = koinViewModel()) {
    val vacancy = viewModel.vacancy ?: return

    Column(modifier = Modifier.padding(16.dp)) {
        ConstraintLayout(modifier = Modifier.fillMaxWidth()) {
            val (title, company, salary, date, region) = createRefs()

            Text(
                text = vacancy.jobName,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.constrainAs(title) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                },
            )
            Text(
                text = vacancy.companyName,
                modifier = Modifier.constrainAs(company) {
                    top.linkTo(title.bottom, margin = 8.dp)
                    start.linkTo(parent.start)
                },
            )
            Text(
                text = "${vacancy.salary} ₽",
                modifier = Modifier.constrainAs(salary) {
                    top.linkTo(company.bottom, margin = 8.dp)
                    start.linkTo(parent.start)
                },
            )
            Text(
                text = vacancy.date,
                modifier = Modifier.constrainAs(date) {
                    top.linkTo(salary.top)
                    end.linkTo(parent.end)
                },
            )
            Text(
                text = vacancy.region,
                modifier = Modifier.constrainAs(region) {
                    top.linkTo(salary.bottom, margin = 8.dp)
                    start.linkTo(parent.start)
                },
            )
        }
        Button(onClick = { viewModel.addToFavorites(vacancy) }) {
            Text("В избранное")
        }
    }
}
