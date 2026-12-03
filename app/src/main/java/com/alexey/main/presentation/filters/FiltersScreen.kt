package com.alexey.main.presentation.filters

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel

@Composable
fun FiltersScreen(onDone: () -> Unit, viewModel: FiltersViewModel = koinViewModel()) {
    val text = viewModel.text.collectAsState().value

    Column(modifier = Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = text,
            onValueChange = { viewModel.text.value = it },
            label = { Text("Должность") },
        )
        Button(onClick = { viewModel.save(onDone) }) {
            Text("Готово")
        }
    }
}
