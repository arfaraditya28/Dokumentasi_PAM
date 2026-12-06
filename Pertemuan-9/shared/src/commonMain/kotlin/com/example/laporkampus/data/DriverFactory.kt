package com.example.laporkampus.data

import app.cash.sqldelight.db.SqlDriver
import com.example.laporkampus.database.AppDatabase

// Tiap platform punya driver SQLite sendiri (actual di androidMain dan iosMain)
expect class DriverFactory {
    fun createDriver(): SqlDriver
}

fun buatDatabase(factory: DriverFactory): AppDatabase = AppDatabase(factory.createDriver())
