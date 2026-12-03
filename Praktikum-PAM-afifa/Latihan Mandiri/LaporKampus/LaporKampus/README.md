# LaporKampus - Tugas Pengembangan Aplikasi Mobile (PAM)

- **Nama:** Afifa Aulia
- **NIM:** 123140073

---

## Penjelasan Tugas

### Minggu 1: Inisialisasi KMP & Mechanism `expect/actual`
- Mengubah teks salam bawaan Kotlin Multiplatform (KMP) menjadi format `"Halo, [Nama]!"`.
- Menampilkan **NIM** dan **Nama Platform** secara dinamis menggunakan mekanisme `expect` (di `commonMain`) dan `actual` (di masing-masing target platform `androidMain` dan `jvmMain`).

### Minggu 2: Model Data, Coroutines, dan Flow
- Membikin model data `Laporan` dan enum `StatusLaporan`.
- Menambahkan extension function `label()` untuk mengubah enum status menjadi teks yang mudah dibaca, serta `ringkas()` untuk membuat ringkasan laporan.

---

## Tangkapan Layar Aplikasi (Screenshots)

### 1. Target Android

![Tampilan Android](android.png)

### 2. Target Desktop (JVM)
![Tampilan Desktop](desktop.png)

---

## Struktur Proyek & Cara Menjalankan

- **Android App:** `./gradlew :androidApp:assembleDebug`
- **Desktop App:** `./gradlew :desktopApp:run` (atau `hotRun`)
- **Unit Tests:** `./gradlew :shared:allTests`
