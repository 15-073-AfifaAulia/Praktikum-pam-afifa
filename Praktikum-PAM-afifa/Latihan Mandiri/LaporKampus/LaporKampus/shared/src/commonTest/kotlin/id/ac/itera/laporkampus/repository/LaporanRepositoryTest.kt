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
        val repo = LaporanExt()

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
        val repo = LaporanExt()
        val detail = repo.muatDetail(1)
        assertNotNull(detail)
        assertEquals("Lampu Mati", detail.judul)
    }

    @Test
    fun testAliranCollectDuaKali() = runBlocking {
        val repo = LaporanExt()
        val list1 = mutableListOf<Int>()
        val list2 = mutableListOf<Int>()

        val mark1 = TimeSource.Monotonic.markNow()
        repo.aliran.collect { list1.add(it) }
        val durasi1 = mark1.elapsedNow().inWholeMilliseconds

        val mark2 = TimeSource.Monotonic.markNow()
        repo.aliran.collect { list2.add(it) }
        val durasi2 = mark2.elapsedNow().inWholeMilliseconds

        println("=== HASIL COLLECT FLOW 2 KALI ===")
        println("Collect Pertama : $list1 (Durasi: $durasi1 ms)")
        println("Collect Kedua   : $list2 (Durasi: $durasi2 ms)")

        assertEquals(listOf(1, 2, 3), list1)
        assertEquals(listOf(1, 2, 3), list2)
        assertTrue(durasi1 in 900..1500)
        assertTrue(durasi2 in 900..1500)
    }
}
