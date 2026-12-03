package id.ac.itera.laporkampus.model

sealed interface StatusLaporan {
    data object Baru : StatusLaporan
    data object Proses : StatusLaporan
    data object Selesai : StatusLaporan
    data class Ditolak(val alasan: String) : StatusLaporan
}

fun StatusLaporan.label(): String = when (this) {
    StatusLaporan.Baru -> "Baru"
    StatusLaporan.Proses -> "Proses"
    StatusLaporan.Selesai -> "Selesai"
    is StatusLaporan.Ditolak -> "Ditolak (${this.alasan})"
}

data class Laporan(
    val id: Int,
    val judul: String,
    val lokasi: String,
    val fotoUrl: String? = null,
    val status: StatusLaporan = StatusLaporan.Baru,
)

fun Laporan.ringkas(): String = "$judul ($lokasi) - ${status.label()}"

fun Laporan.adaFoto(): Boolean = fotoUrl != null
