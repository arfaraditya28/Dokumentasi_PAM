package com.example.laporkampus

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.laporkampus.ai.AsistenPalsu
import com.example.laporkampus.ai.buatAsistenGemini
import com.example.laporkampus.data.DriverFactory
import com.example.laporkampus.platform.AndroidAppContext
import com.example.laporkampus.platform.PemberitahuAndroid

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        // Dipakai actual fun vibrate() di androidMain
        AndroidAppContext.context = applicationContext

        val driverFactory = DriverFactory(applicationContext)

        // Kunci dari local.properties lewat BuildConfig; tanpa kunci pakai AsistenPalsu
        val kunci = BuildConfig.GEMINI_API_KEY
        val asisten = if (kunci.isNotBlank()) buatAsistenGemini(kunci) else AsistenPalsu()

        setContent {
            // Titik masuk Android: implementasi platform dibuat di sini lalu diberikan ke App
            App(
                driverFactory,
                pemberitahu = PemberitahuAndroid(applicationContext),
                asisten = asisten,
            )
        }
    }
}
