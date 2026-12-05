package com.example.dokumentasi2

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
