package com.example.laporkampus.ai

import kotlinx.serialization.Serializable

@Serializable
data class Skema(
    val type: String,
    val properties: Map<String, Skema>? = null,
    val enum: List<String>? = null,
    val required: List<String>? = null,
)

// enum membatasi jawaban AI hanya ke pilihan yang ada di form
val SKEMA_SARAN = Skema(
    "OBJECT",
    properties = mapOf(
        "kategori" to Skema("STRING", enum = KATEGORI),
        "gedung" to Skema("STRING", enum = GEDUNG),
        "urgensi" to Skema("STRING", enum = URGENSI),
        "alasan" to Skema("STRING"),
    ),
    required = listOf("kategori", "gedung", "urgensi"),
)
