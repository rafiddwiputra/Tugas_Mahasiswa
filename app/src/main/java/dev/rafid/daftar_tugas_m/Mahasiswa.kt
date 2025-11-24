package dev.rafid.daftar_tugas_m

data class Mahasiswa (
    val fullName: String,
    val nim: String,
    val statusPengumpulan: StatusPengumpulan,
    val nilai: Int,
)

enum class StatusPengumpulan {
    BELUM_MENGUMPULKAN,
    SUDAH_MENGUMPULKAN,
    DIPERIKSA,
    SUDAH_DINILAI,
}