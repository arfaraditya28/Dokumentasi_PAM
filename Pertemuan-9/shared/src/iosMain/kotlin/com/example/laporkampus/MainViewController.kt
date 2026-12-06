package com.example.laporkampus

import androidx.compose.ui.window.ComposeUIViewController
import com.example.laporkampus.ai.AsistenPalsu
import com.example.laporkampus.data.DriverFactory
import com.example.laporkampus.platform.PemberitahuIos

fun MainViewController() = ComposeUIViewController {
    // iOS belum punya cara membaca kunci dari local.properties, jadi memakai versi palsu
    App(DriverFactory(), pemberitahu = PemberitahuIos(), asisten = AsistenPalsu())
}
