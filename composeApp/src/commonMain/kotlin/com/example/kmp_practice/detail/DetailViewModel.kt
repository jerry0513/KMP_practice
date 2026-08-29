package com.example.kmp_practice.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.kmp_practice.repository.DataRepository

class DetailViewModel(
    private val dataRepository: DataRepository
) : ViewModel() {
    val text = dataRepository.getText()
}

val detailViewModelFactory = viewModelFactory {
    initializer {
        DetailViewModel(dataRepository = DataRepository())
    }
}
