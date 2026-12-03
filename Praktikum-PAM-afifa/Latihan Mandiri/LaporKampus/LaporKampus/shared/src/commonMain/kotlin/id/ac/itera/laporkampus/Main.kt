package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

// Fungsi simulasi ambilLaporan (delay 1000 ms)
suspend fun ambilLaporan(): List<Laporan> {
    delay(1000)
    return listOf(
        Laporan(id = 1, judul = "Lampu Mati", lokasi = "Gedung A", status = StatusLaporan.Baru),
    )
}

// Fungsi simulasi ambilRiwayat (delay 1500 ms - diubah dari 800 ms)
suspend fun ambilRiwayat(): List<Laporan> {
    delay(1500)
    return listOf(
        Laporan(id = 2, judul = "Pintu Rusak", lokasi = "Gedung C", status = StatusLaporan.Selesai),
    )
}

// Contoh launch: "kerjakan ini, aku tidak butuh hasilnya" (fire and forget)
suspend fun contohLaunch() = coroutineScope {
    launch {
        val data = ambilLaporan()
        println("Proses launch selesai: ${data.size} data")
    }
}

// Contoh async: "kerjakan ini, nanti aku ambil hasilnya dengan await"
suspend fun contohAsync(): List<Laporan> = coroutineScope {
    val laporanDeferred = async { ambilLaporan() }
    val riwayatDeferred = async { ambilRiwayat() }
    laporanDeferred.await() + riwayatDeferred.await()
}
