package com.example.dokumentasip4

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
