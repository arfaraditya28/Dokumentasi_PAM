package com.example.laporkampus.platform

import platform.UserNotifications.UNMutableNotificationContent
import platform.UserNotifications.UNNotificationRequest
import platform.UserNotifications.UNUserNotificationCenter

class PemberitahuIos : Pemberitahu {
    override fun tampilkan(judul: String, isi: String) {
        val konten = UNMutableNotificationContent().apply {
            setTitle(judul)
            setBody(isi)
        }
        val permintaan = UNNotificationRequest.requestWithIdentifier(judul, konten, null)
        UNUserNotificationCenter.currentNotificationCenter()
            .addNotificationRequest(permintaan, withCompletionHandler = null)
    }
}
