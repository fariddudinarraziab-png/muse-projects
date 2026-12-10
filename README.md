# muse-projects

Repository khusus menyimpan project-project Fariddudin & Muse.

## Multi Agent Hub (aplikasi Android)

Aplikasi Android ringan, tempat berkumpul dan berkoordinasinya agen-agen AI
untuk project-project di repository ini.

Teknologi: Kotlin, Gradle (Kotlin DSL), Jetpack Compose, Material 3.

Layar:

- **Beranda** — ringkasan agen, tugas, project, dan aturan main.
- **Agen** — daftar agen, peran, dan status (Muse Utama koordinator/QC,
  agen riset/naskah, agen visual, agen suara/subtitle/editing).
- **Tugas** — daftar tugas project dan penanggung jawabnya.
- **Project** — Project A Edukasi Anak, Project B Pengetahuan & Kehidupan,
  Production Studio Bridge, Multi-Mailbox Manager.

Catatan jujur: aplikasi ini pusat koordinasi dan tampilan dengan data lokal.
Aplikasi ini tidak menjalankan agen AI sungguhan di HP, tidak memakai backend
atau API key, dan biayanya Rp0. Struktur siap dikembangkan, misalnya membaca
antrean tugas bridge atau data dari repository ini.

## Cara mengambil APK

1. Buka tab **Actions** di repository ini.
2. Klik run **Build APK** yang paling baru dan berwarna hijau.
3. Di bagian **Artifacts**, unduh `multi-agent-hub-debug-apk`.
4. Ekstrak zip-nya, dapat file `app-debug.apk`.
5. Pindahkan ke HP, ketuk file-nya, izinkan instal dari sumber ini bila diminta.

APK ini versi debug untuk pemakaian sendiri, bukan untuk Play Store.

## Build sendiri

Butuh JDK 17 dan Gradle 8.7:

```bash
gradle assembleDebug
```

Hasilnya di `app/build/outputs/apk/debug/app-debug.apk`.
