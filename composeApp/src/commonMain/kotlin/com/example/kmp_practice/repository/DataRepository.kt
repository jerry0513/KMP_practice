package com.example.kmp_practice.repository

class DataRepository {
    fun getText(): String = "from data repository"
}

fun getDataRepository(): DataRepository = DataRepository()
