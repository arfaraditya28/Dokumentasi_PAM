package com.example.laporkampus

import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.example.laporkampus.database.AppDatabase
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class DatabaseTest {
    private fun dbBaru(): AppDatabase {
        val driver = JdbcSqliteDriver(JdbcSqliteDriver.IN_MEMORY)
        AppDatabase.Schema.create(driver)
        return AppDatabase(driver)
    }

    @Test
    fun simpanDuaKaliLaluExecuteAsList() {
        val q = dbBaru().laporanQueries

        q.simpan(7, "AC mati", "GKU 1 R201", null, "Diproses", "Pak Joko", null)
        q.simpan(8, "Kursi patah", "GKU 2 R305", null, "Baru", null, null)

        val semua = q.semua().executeAsList()
        semua.forEach { println(it) }

        assertEquals(2, semua.size)
        assertEquals("Kursi patah", semua.first().judul)
        assertEquals("Pak Joko", q.byId(7).executeAsOneOrNull()?.petugas)
    }

    @Test
    fun simpanDenganIdSamaMenimpa() {
        val q = dbBaru().laporanQueries
        q.simpan(7, "AC mati", "GKU 1 R201", null, "Baru", null, null)
        q.simpan(7, "AC mati", "GKU 1 R201", null, "Selesai", null, "Freon diisi")

        val semua = q.semua().executeAsList()
        assertEquals(1, semua.size)
        assertEquals("Selesai", semua.first().status)
    }

    @Test
    fun drafTersimpanLaluDihapus() {
        val q = dbBaru().laporanQueries
        q.simpanDraf("Pintu macet", "GKU 2 R305", 2)
        q.simpanDraf("Pintu macet parah", "GKU 2 R305", 3)

        val draf = q.ambilDraf().executeAsOneOrNull()
        assertEquals("Pintu macet parah", draf?.judul)
        assertEquals(3L, draf?.prioritas)

        q.hapusDraf()
        assertNull(q.ambilDraf().executeAsOneOrNull())
    }
}
