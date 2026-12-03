package id.ac.itera.laporkampus.model

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class KegiatanTest {

    @Test
    fun testKegiatanCreation() {
        val ukm = UKM(id = "ukm-1", namaUKM = "UKM Musik")
        val kegiatan = Kegiatan(
            id = "k-1",
            namaKegiatan = "Latihan Rutin Musik",
            deskripsiKegiatan = null,
            tanggalKegiatan = "2025-03-20",
            waktuMulai = "16:00",
            waktuSelesai = "18:00",
            ruangan = "Gedung E201",
            ukm = ukm,
            status = StatusKegiatan.MENDATANG,
        )

        assertEquals("Latihan Rutin Musik", kegiatan.namaKegiatan)
        assertNull(kegiatan.deskripsiKegiatan)
        assertEquals("UKM Musik", kegiatan.ukm.namaUKM)
    }
}
