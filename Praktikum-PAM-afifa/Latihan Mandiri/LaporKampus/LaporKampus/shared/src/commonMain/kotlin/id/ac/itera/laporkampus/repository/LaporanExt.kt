package id.ac.itera.laporkampus.repository

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withContext

class LaporanExt {

    val aliran: Flow<Int> = flow {
        emit(1)
        delay(500)
        emit(2)
        delay(500)
        emit(3)
    }

    suspend fun ambilLaporan(): List<Laporan> {
        delay(1000)
        return listOf(
            Laporan(id = 1, judul = "Lampu Mati", lokasi = "Gedung A", status = StatusLaporan.Baru),
            Laporan(id = 2, judul = "AC Rusak", lokasi = "Gedung B", status = StatusLaporan.Proses),
        )
    }

    suspend fun ambilRiwayat(): List<Laporan> {
        delay(1500) // diubah dari 800 ms menjadi 1500 ms
        return listOf(
            Laporan(id = 3, judul = "Pintu Rusak", lokasi = "Gedung C", status = StatusLaporan.Selesai),
        )
    }

    // Jalankan berurutan (Sequential)
    suspend fun ambilSemuaBerurutan(): List<Laporan> {
        val laporan = ambilLaporan()
        val riwayat = ambilRiwayat()
        return laporan + riwayat
    }

    // Jalankan bersamaan (Concurrent)
    suspend fun ambilSemuaBersamaan(): List<Laporan> = coroutineScope {
        val laporanDeferred = async { ambilLaporan() }
        val riwayatDeferred = async { ambilRiwayat() }
        laporanDeferred.await() + riwayatDeferred.await()
    }

    // Memuat detail laporan menggunakan Dispatchers.IO
    suspend fun muatDetail(id: Int): Laporan? = withContext(Dispatchers.IO) {
        delay(500) // Simulasi operasi I/O (misal pembacaan database / jaringan)
        val semua = ambilLaporan() + ambilRiwayat()
        semua.find { it.id == id }
    }
}
