package com.example.kmp_practice.detail

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitViewController
import kotlinx.cinterop.ExperimentalForeignApi
import platform.UIKit.UIViewController

var detailSwiftUIFactory: ((
    viewModel: DetailViewModel,
    navigator: DetailScreenNavigator
) -> UIViewController)? = null

@OptIn(ExperimentalForeignApi::class)
@Composable
actual fun DetailScreen(
    viewModel: DetailViewModel,
    navigator: DetailScreenNavigator
) {
    UIKitViewController(
        factory = {
            detailSwiftUIFactory!!(viewModel, navigator)
        },
        modifier = Modifier.fillMaxSize(),
    )
}
