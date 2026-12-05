package com.example.laporkampus.nav

import kotlinx.serialization.Serializable

// Rute tanpa data cukup object, rute yang membawa data pakai data class
@Serializable object RuteBeranda
@Serializable data class RuteDetail(val id: Int)
@Serializable object RuteForm
@Serializable object RuteAsisten
@Serializable object RuteProfil
