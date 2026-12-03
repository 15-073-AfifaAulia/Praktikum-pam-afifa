package id.ac.itera.laporkampus

import id.ac.itera.laporkampus.model.Laporan
import id.ac.itera.laporkampus.model.StatusLaporan

fun warna(s: StatusLaporan): String = when (s) {
    StatusLaporan.Baru -> "abu-abu"
    is StatusLaporan.Diproses -> "kuning"
    is StatusLaporan.Selesai -> "hijau"
    is StatusLaporan.Ditolak -> "merah"
}

fun contohModul2() {
    val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
    val b = a.copy(judul = "Proyektor mati total")
    println(a.judul) // Proyektor mati
    println(b.judul) // Proyektor mati total

    val foto: String? = a.fotoUrl
    val adaFoto = foto?.isNotBlank()        // null kalau foto kosong
    val teks = foto ?: "Belum ada foto"     // nilai cadangan
    val panjang = foto?.length ?: 0         // aman dari null

    val semuaLaporan = listOf(a, b)
    val belumDitangani = semuaLaporan.filter { it.status is StatusLaporan.Baru }
}