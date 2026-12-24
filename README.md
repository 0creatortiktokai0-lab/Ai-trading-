# AI Market Guardian — Android starter

Proyek awal Android native (Kotlin). Target awal adalah panel mengambang yang dapat digeser dan diubah ukuran secara manual, plus uji Text-to-Speech Bahasa Indonesia.

## Build APK lewat GitHub Actions dari HP
1. Buat repository GitHub baru bernama `ai-market-guardian`.
2. Upload seluruh isi ZIP ini ke repository (bukan folder ZIP-nya).
3. Buka tab **Actions** dan aktifkan Actions jika diminta.
4. Jalankan workflow **Build Android APK** melalui **Run workflow**.
5. Setelah selesai, buka hasil run dan unduh artifact `AI-Market-Guardian-debug`.
6. Ekstrak ZIP artifact, lalu pasang `app-debug.apk` di Android. Izinkan instalasi dari sumber tersebut bila Android meminta.

## Izin di Android
Buka aplikasi, pilih **Izinkan tampil di atas aplikasi lain**, aktifkan izinnya, kembali ke aplikasi, lalu pilih **Tampilkan panel AI**.

## Batasan versi awal
Ini hanya kerangka UI/overlay dan uji suara. Belum membaca layar broker, belum mengambil data harga live, belum terhubung ke berita, dan belum menghasilkan sinyal trading. Fitur tersebut perlu modul screen capture dengan persetujuan Android, sumber data market/news, serta pengujian dan validasi sebelum sinyal dipakai.
