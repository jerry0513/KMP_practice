package com.example.kmp_practice.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.kmp_practice.repository.DataRepository
import com.example.kmp_practice.repository.getDataRepository

class MainViewModel(
    private val repository: DataRepository,
) : ViewModel() {
}

val mainViewModelFactory = viewModelFactory {
    initializer {
        MainViewModel(repository = getDataRepository())
    }
}
