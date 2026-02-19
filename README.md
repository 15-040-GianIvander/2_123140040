# News Feed Simulator - KMP

**Oleh:** Gian Ivander (123140040)
**Mata Kuliah:** Pengembangan Aplikasi Mobile (Pertemuan 2)

## Deskripsi Tugas
Aplikasi konsol sederhana ini merupakan "News Feed Simulator" yang dibangun menggunakan **Kotlin Coroutines** dan **Kotlin Flow** untuk mensimulasikan pemrosesan data secara *asynchronous* dan *reactive*.

## Fitur & Implementasi (Sesuai Rubrik)
1. **Flow Builder (`flow { ... }`)**: Mensimulasikan aliran data berita baru yang masuk setiap 2 detik secara *non-blocking*.
2. **Flow Operators**:
    - `.filter { }`: Menyaring aliran data agar hanya menampilkan berita dengan kategori "Tech".
    - `.map { }`: Mentransformasi objek data menjadi string dengan format `HEADLINE: [Judul]`.
3. **StateFlow (`MutableStateFlow`)**: Digunakan sebagai *state management* yang reaktif untuk menyimpan dan memantau jumlah total berita yang sudah dibaca secara *real-time*.
4. **Coroutines (`async/await`)**: Digunakan untuk melakukan simulasi *network call* saat mengambil "Detail Berita" secara paralel sehingga tidak memblokir aliran *feed* utama.
5. **CoroutineScope (`coroutineScope { }`)**: Memastikan *structured concurrency* berjalan aman saat mengeksekusi proses *async* di dalam blok terminal operator.

## Cara Menjalankan Program
Karena proyek ini menggunakan struktur Kotlin Multiplatform (KMP), jalankan file ini sebagai Kotlin Script / JVM Console App:
1. Buka proyek di Android Studio / IntelliJ IDEA.
2. Navigasikan ke file `src/jvmMain/kotlin/NewsFeedTask.kt` (atau letak file tugas Anda).
3. Klik ikon *Run* (Segitiga Hijau) di sebelah fungsi `fun main()`.
4. Pilih **Run 'NewsFeedTaskKt'**.
5. Hasil simulasi akan berjalan dan ditampilkan melalui panel *Run/Terminal* di bagian bawah IDE.