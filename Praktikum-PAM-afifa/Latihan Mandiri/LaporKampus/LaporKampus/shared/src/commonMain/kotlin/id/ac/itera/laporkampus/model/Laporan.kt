package id.ac.itera.laporkampus.model

enum class StatusLaporan {
    BARU,
    PROSES,
    SELESAI,
    DITOLAK
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.BARU -> "Baru"
    StatusLaporan.PROSES -> "Proses"
    StatusLaporan.SELESAI -> "Selesai"
    StatusLaporan.DITOLAK -> "Ditolak"
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String? = null,
    val status: StatusLaporan = StatusLaporan.BARU
)

fun Laporan.ringkas(): String = "$judul ($lokasi) - ${status.label()}"
