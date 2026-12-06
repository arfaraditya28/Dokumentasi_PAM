package com.example.laporkampus

import androidx.compose.ui.window.ComposeUIViewController
import com.example.laporkampus.data.DriverFactory
import com.example.laporkampus.platform.PemberitahuIos

fun MainViewController() = ComposeUIViewController {
    App(DriverFactory(), pemberitahu = PemberitahuIos())
}
