package id.ac.itera.laporkampus.model

enum class StatusLaporan {
    Baru,
    Proses,
    Selesai,
    Ditolak
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    StatusLaporan.Proses -> "Proses"
    StatusLaporan.Selesai    -> "Selesai"
    StatusLaporan.Ditolak -> "Ditolak"
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String? = null,
    val status: StatusLaporan = StatusLaporan.Baru
)

fun Laporan.ringkas(): String = "$judul ($lokasi) - ${status.label()}"
