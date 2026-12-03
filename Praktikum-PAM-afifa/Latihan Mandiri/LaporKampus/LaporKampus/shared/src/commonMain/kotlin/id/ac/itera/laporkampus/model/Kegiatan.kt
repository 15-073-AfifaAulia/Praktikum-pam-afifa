package com.agendaukm.model

data class Kegiatan(
    val id: String,
    val namaKegiatan: String,
    val deskripsiKegiatan: String? = null,                       // Boleh kosong: Rincian acara opsional
    val tanggalKegiatan: String,
    val waktuMulai: String,
    val waktuSelesai: String,
    val ruangan: String,
    val ukm: UKM,
    val status: StatusKegiatan = StatusKegiatan.Mendatang
)