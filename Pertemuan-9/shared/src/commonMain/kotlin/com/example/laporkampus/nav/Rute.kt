package com.example.laporkampus.nav

import kotlinx.serialization.Serializable

@Serializable object RuteBeranda
@Serializable data class RuteDetail(val id: Int)
// Isian dari kartu Saran AI (opsional), dibawa ke form lewat rute
@Serializable data class RuteForm(
    val kategori: String? = null,
    val gedung: String? = null,
    val urgensi: String? = null,
)
@Serializable object RuteAsisten
@Serializable object RuteProfil
