package com.example.laporkampus.latihan

fun ulangi(kali: Int, aksi: (Int) -> Unit) {
    for (i in 1..kali) aksi(i)
}

fun main() {
    ulangi(3) { println("Laporan ke-$it") }
}
