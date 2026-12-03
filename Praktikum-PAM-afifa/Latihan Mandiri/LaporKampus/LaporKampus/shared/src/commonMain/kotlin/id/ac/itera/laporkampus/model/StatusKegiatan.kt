package com.agendaukm.model

sealed class StatusKegiatan {
    data object Mendatang : StatusKegiatan()
    data class Berlangsung(val picLapangan: String) : StatusKegiatan()
    data class Selesai(val catatan: String) : StatusKegiatan()
    data class Dibatalkan(val alasan: String) : StatusKegiatan()
}