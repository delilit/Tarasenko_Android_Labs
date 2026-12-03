package com.alexey.main.feature.profile.presentation

import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import org.koin.androidx.compose.koinViewModel
import java.io.File

@Composable
fun ProfileScreen(onEditClick: () -> Unit, viewModel: ProfileViewModel = koinViewModel()) {
    val profile = viewModel.profile.collectAsState().value
    val context = LocalContext.current

    Column(modifier = Modifier.padding(16.dp)) {
        AsyncImage(
            model = profile.avatarUri,
            contentDescription = null,
            modifier = Modifier.size(120.dp),
        )
        Text(profile.name)
        Button(onClick = onEditClick) {
            Text("Редактировать")
        }
        Button(onClick = {
            viewModel.downloadResume { file ->
                if (file != null) {
                    openPdf(context, file)
                } else {
                    Toast.makeText(context, "Не удалось скачать резюме", Toast.LENGTH_SHORT).show()
                }
            }
        }) {
            Text("Резюме")
        }
    }
}

private fun openPdf(context: Context, file: File) {
    val uri = FileProvider.getUriForFile(context, "${context.packageName}.fileprovider", file)
    val intent = Intent(Intent.ACTION_VIEW)
        .setDataAndType(uri, "application/pdf")
        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    context.startActivity(Intent.createChooser(intent, "Открыть резюме"))
}
