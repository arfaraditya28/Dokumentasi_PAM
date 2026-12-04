package com.example.dokumentasip3

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
