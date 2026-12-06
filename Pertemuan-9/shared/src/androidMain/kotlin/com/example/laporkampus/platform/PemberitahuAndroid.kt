package com.example.laporkampus.platform

import android.annotation.SuppressLint
import android.content.Context
import androidx.core.app.NotificationChannelCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat

class PemberitahuAndroid(private val context: Context) : Pemberitahu {

    init {
        // Notifikasi Android harus masuk ke sebuah channel, dibuat sekali saat aplikasi mulai
        val kanal = NotificationChannelCompat.Builder(
            "status", NotificationManagerCompat.IMPORTANCE_DEFAULT
        ).setName("Status laporan").build()
        NotificationManagerCompat.from(context).createNotificationChannel(kanal)
    }

    // Izin sudah dicek lewat areNotificationsEnabled(), jadi peringatan MissingPermission aman diabaikan
    @SuppressLint("MissingPermission")
    override fun tampilkan(judul: String, isi: String) {
        val nm = NotificationManagerCompat.from(context)
        if (!nm.areNotificationsEnabled()) return
        val notif = NotificationCompat.Builder(context, "status")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle(judul)
            .setContentText(isi)
            .build()
        nm.notify(judul.hashCode(), notif)
    }
}
