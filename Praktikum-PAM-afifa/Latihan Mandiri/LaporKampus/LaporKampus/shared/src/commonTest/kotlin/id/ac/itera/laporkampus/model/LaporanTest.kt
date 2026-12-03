package id.ac.itera.laporkampus.model

import kotlin.test.Test
import kotlin.test.assertEquals

class LaporanTest {

    @Test
    fun testStatusLaporanLabel() {
        assertEquals("Baru", StatusLaporan.BARU.label())
        assertEquals("Proses", StatusLaporan.PROSES.label())
        assertEquals("Selesai", StatusLaporan.SELESAI.label())
        assertEquals("Ditolak", StatusLaporan.DITOLAK.label())
    }

    @Test
    fun testLaporanRingkas() {
        val laporan = Laporan(
            id = 1,
            judul = "Jalan Berlubang",
            lokasi = "Gedung C",
            status = StatusLaporan.PROSES,
        )
        assertEquals("Jalan Berlubang (Gedung C) - Proses", laporan.ringkas())
    }
}
