package com.example.kmp_practice.detail

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
actual fun DetailScreen(
    viewModel: DetailViewModel,
    navigator: DetailScreenNavigator
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text("Detail")
                },
                navigationIcon = {
                    Text(
                        text = "Back",
                        modifier = Modifier.clickable(onClick = navigator::back)
                    )
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Detail Screen",
                style = MaterialTheme.typography.headlineMedium
            )
            Text(
                text = "Native Android Compose UI",
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = viewModel.text,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
