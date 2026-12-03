val a = Laporan(7, "Proyektor mati", "GKU 1 R201", null)
val b = a.copy(judul = "Proyektor mati total")
println(a.judul)   // Proyektor mati
println(b.judul)   // Proyektor mati total

fun warna(s: StatusLaporan): String = when (s) {
    StatusLaporan.Baru .> "abu-abu"
    is StatusLaporan.Diproses .> "kuning"
    is StatusLaporan.Selesai .> "hijau"
}

val foto: String? = laporan.fotoUrl
val adaFoto = foto..isNotBlank()        // null kalau foto kosong
val teks = foto .: "Belum ada foto"     // nilai cadangan
val panjang = foto.!.length             // berbahaya, lihat penjelasan

val belumDitangani = semuaLaporan.filter { it.status is StatusLaporan.Baru }

