package com.example.laporkampus.platform

import androidx.compose.runtime.Composable

// Tombol ambil foto bukti. Hasilnya ByteArray (JPEG) karena tipe ini ada di semua platform,
// sedangkan Bitmap hanya ada di Android. null = izin ditolak atau dibatalkan.
@Composable
expect fun FotoBukti(onFoto: (ByteArray?) -> Unit)
