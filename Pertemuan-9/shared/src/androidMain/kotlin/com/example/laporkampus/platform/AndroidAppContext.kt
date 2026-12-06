package com.example.laporkampus.platform

import android.content.Context

// Penyederhanaan untuk vibrate(): diisi oleh MainActivity.
// Untuk fitur yang lebih besar, Context diberikan lewat constructor (lihat PemberitahuAndroid).
object AndroidAppContext {
    var context: Context? = null
}
