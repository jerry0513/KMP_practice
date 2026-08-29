package com.example.kmp_practice.detail

import androidx.compose.runtime.Composable

interface DetailScreenNavigator {
    fun back()
}

@Composable
expect fun DetailScreen(
    viewModel: DetailViewModel,
    navigator: DetailScreenNavigator
)
