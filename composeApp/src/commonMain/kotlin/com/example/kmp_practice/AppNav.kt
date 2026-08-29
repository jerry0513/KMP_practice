package com.example.kmp_practice

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.example.kmp_practice.detail.DetailScreen
import com.example.kmp_practice.detail.DetailScreenNavigator
import com.example.kmp_practice.detail.detailViewModelFactory
import com.example.kmp_practice.main.MainScreen
import kotlinx.serialization.Serializable
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic

@Serializable
private data object Main : NavKey

@Serializable
private data object Detail : NavKey

private val config = SavedStateConfiguration {
    serializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(Main::class, Main.serializer())
            subclass(Detail::class, Detail.serializer())
        }
    }
}

@Composable
fun AppNav() {
    val backstack = rememberNavBackStack(config, Main)

    NavDisplay(
        backStack = backstack,
        onBack = { backstack.removeLastOrNull() },
        entryProvider = { key ->
            when (key) {
                is Main -> NavEntry(key) {
                    MainScreen(
                        onOpenDetailClick = { backstack.add(Detail) }
                    )
                }

                is Detail -> NavEntry(key) {
                    DetailScreen(
                        viewModel = viewModel(factory = detailViewModelFactory),
                        navigator = object : DetailScreenNavigator {
                            override fun back() {
                                backstack.removeLastOrNull()
                            }
                        }
                    )
                }

                else -> NavEntry(key) { Text("Unknown route") }
            }
        }
    )
}
