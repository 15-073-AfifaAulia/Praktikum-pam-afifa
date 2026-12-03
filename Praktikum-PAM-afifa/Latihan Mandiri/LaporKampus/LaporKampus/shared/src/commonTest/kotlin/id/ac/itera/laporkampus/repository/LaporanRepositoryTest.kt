package id.ac.itera.laporkampus.repository

import kotlinx.coroutines.runBlocking
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue
import kotlin.time.TimeSource

class LaporanRepositoryTest {

    @Test
    fun testPengukuranWaktuEksekusi() = runBlocking {
        val repo = LaporanRepository()

        // 1. Eksekusi Berurutan
        val markBerurutan = TimeSource.Monotonic.markNow()
        val hasilBerurutan = repo.ambilSemuaBerurutan()
        val waktuBerurutan = markBerurutan.elapsedNow().inWholeMilliseconds

        // 2. Eksekusi Bersamaan
        val markBersamaan = TimeSource.Monotonic.markNow()
        val hasilBersamaan = repo.ambilSemuaBersamaan()
        val waktuBersamaan = markBersamaan.elapsedNow().inWholeMilliseconds

        println("=== HASIL PENGUKURAN WAKTU ===")
        println("Eksekusi Berurutan : $waktuBerurutan ms")
        println("Eksekusi Bersamaan : $waktuBersamaan ms")

        assertEquals(3, hasilBerurutan.size)
        assertEquals(3, hasilBersamaan.size)

        // Verifikasi bahwa berurutan memakan waktu minimal ~2500ms
        assertTrue(waktuBerurutan >= 2400, "Waktu berurutan harus >= 2400ms")

        // Verifikasi bahwa bersamaan memakan waktu minimal ~1500ms (max delay)
        assertTrue(waktuBersamaan in 1400..2200, "Waktu bersamaan harus sekitar 1500ms")
    }

    @Test
    fun testMuatDetail() = runBlocking {
        val repo = LaporanRepository()
        val detail = repo.muatDetail(1)
        assertNotNull(detail)
        assertEquals("Lampu Mati", detail.judul)
    }
}
