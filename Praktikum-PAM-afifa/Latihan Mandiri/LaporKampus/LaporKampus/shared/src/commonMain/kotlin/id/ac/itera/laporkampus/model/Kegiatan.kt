package id.ac.itera.laporkampus.model

enum class StatusKegiatan {
    Mendatang,
    Berlangsung,
    Selesai,
    Dibatalkan
}

data class UKM(
    val id: String,
    val namaUKM: String,
    val logoUrl: String? = null, // Boleh kosong (nullable)
)

data class Kegiatan(
    val id: String,
    val namaKegiatan: String,
    val deskripsiKegiatan: String? = null, // Boleh kosong (nullable)
    val tanggalKegiatan: String,
    val waktuMulai: String,
    val waktuSelesai: String,
    val ruangan: String,
    val ukm: UKM,
    val status: StatusKegiatan = StatusKegiatan.Mendatang,
    val posterUrl: String? = null, // Boleh kosong (nullable)
)
