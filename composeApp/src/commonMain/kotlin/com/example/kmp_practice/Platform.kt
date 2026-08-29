package com.example.kmp_practice

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform