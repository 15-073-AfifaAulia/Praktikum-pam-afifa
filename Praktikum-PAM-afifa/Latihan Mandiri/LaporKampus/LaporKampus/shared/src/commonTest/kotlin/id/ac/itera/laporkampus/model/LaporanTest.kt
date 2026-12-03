package id.ac.itera.laporkampus.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LaporanTest {

    @Test
    fun testStatusLaporanLabel() {
        assertEquals("Baru", StatusLaporan.Baru.label())
        assertEquals("Proses", StatusLaporan.Proses.label())
        assertEquals("Selesai", StatusLaporan.Selesai.label())
        assertEquals("Ditolak (Foto kurang jelas)", StatusLaporan.Ditolak("Foto kurang jelas").label())
    }

    @Test
    fun testLaporanRingkas() {
        val laporan = Laporan(
            id = 1,
            judul = "Jalan Berlubang",
            lokasi = "Gedung C",
            status = StatusLaporan.Proses,
        )
        assertEquals("Jalan Berlubang (Gedung C) - Proses", laporan.ringkas())

        val laporanDitolak = Laporan(
            id = 2,
            judul = "Lampu Mati",
            lokasi = "Gedung D",
            status = StatusLaporan.Ditolak("Bukan area kampus"),
        )
        assertEquals("Lampu Mati (Gedung D) - Ditolak (Bukan area kampus)", laporanDitolak.ringkas())
    }

    @Test
    fun testAdaFoto() {
        val denganFoto = Laporan(id = 1, judul = "Fasilitas Rusak", lokasi = "Lab", fotoUrl = "https://example.com/foto.jpg")
        val tanpaFoto = Laporan(id = 2, judul = "Fasilitas Rusak", lokasi = "Lab", fotoUrl = null)

        assertTrue(denganFoto.adaFoto())
        assertFalse(tanpaFoto.adaFoto())
    }
}
