# ✨🎓 D13 — Smart Scholarship Selection System (`s-LidikiEdu`)

Halo! Selamat datang di *repository* proyek **UAS Pemrograman Berorientasi Objek (PBO)** — Semester Ganjil 2026/2027 🌷💻  
Di sini kami mengembangkan sistem seleksi beasiswa cerdas untuk tema **D13: Smart Scholarship Selection System** ✨

- 🌐 **Live Demo (GitHub Pages):** https://kireihan.github.io/s-LidikiEdu/ *(tampilan web demo / preview antarmuka)*
- 🎬 **Video Demonstrasi:** `[Masukkan Link YouTube / Google Drive di sini]`
- 🏫 **Kelas / Kelompok:** `Kelas C` — `[Nama Kelompok]`

---

## 💡 Tentang Aplikasi

**s'LidikiEdu** dibuat untuk membantu proses seleksi beasiswa jadi lebih terstruktur, adil, dan anti-ribet! 📝✨  
Sistem ini menangani alur seleksi mulai dari pengaturan persyaratan, verifikasi kelayakan pendaftar, pembobotan kriteria, perhitungan skor akhir, pemeringkatan otomatis, sampai rekomendasi penerima sesuai kuota yang tersedia 🎯🏆

---

## 🌸 Fitur Utama

- 📋 **Manajemen Kriteria & Persyaratan:** Mengatur syarat kelayakan beserta bobot penilaian tiap kriteria.
- ✅ **Verifikasi Kelayakan Otomatis:** Menyaring pendaftar berdasarkan syarat dasar sebelum masuk tahap penilaian.
- 🧮 **Perhitungan Skor & Pemeringkatan:** Menghitung nilai akhir sesuai bobot kriteria dan mengurutkan peringkat kandidat.
- 🎖️ **Rekomendasi Penerima Sesuai Kuota:** Menentukan daftar kandidat terpilih berdasarkan kuota beasiswa.
- 💾 **Pengelolaan Data Terstruktur:** Menyimpan dan memuat data pendaftar, kriteria, serta hasil seleksi.

---

## 🧩 Penerapan Konsep PBO

Proyek ini dibangun lewat tahapan **OOA**, **OOD**, dan **OOP** menggunakan bahasa **Java** ☕✨:

- 🧱 **Class, Object & Constructor:** Pemodelan entitas domain seleksi beasiswa secara rapi dan terstruktur.
- 🔒 **Encapsulation:** Perlindungan atribut dengan *access modifier* serta *getter/setter* tervalidasi.
- 🌿 **Inheritance & Polymorphism:** Pewarisan kelas dan perilaku polimorfik untuk variasi kriteria/aturan seleksi.
- 🎭 **Abstraction:** Penggunaan *abstract class* / *interface* untuk memisahkan kontrak proses verifikasi dan penilaian.
- 🔗 **Relasi Antar-Kelas:** Penerapan *Association*, *Aggregation*, atau *Composition* sesuai kebutuhan domain.
- 🗂️ **Collection & Exception Handling:** Pengelolaan kumpulan data kandidat serta penanganan kesalahan input agar aplikasi tetap aman.

---

## 📁 Struktur Repository

```text
s-LidikiEdu/
├── 📂 src/beasiswa/   # Kode sumber utama Java (model, logika seleksi, dll.)
├── 📂 data/           # Data sampel / penyimpanan data aplikasi
├── 🌐 index.html      # Halaman web demo untuk GitHub Pages
├── 🐳 Dockerfile      # Konfigurasi container aplikasi
├── ⚡ run.bat         # Skrip cepat menjalankan aplikasi di Windows
└── 📖 README.md       # Dokumentasi proyek

---

## 🔐 Login Pelamar & Admin

Halaman demo sekarang punya dua portal dengan login terpisah:

- **Pelamar:** buat akun (ID/NIM + password), lalu isi formulir pendaftaran dan pantau status/peringkat sendiri.
- **Admin:** login dengan akun `admin` (password demo: `admin123`) untuk memuat data, verifikasi, hitung peringkat, hapus pelamar, dan ubah kuota.

> ⚠️ Demo ini berjalan penuh di browser (GitHub Pages), jadi login hanya membatasi tampilan dan data disimpan di `localStorage`. Untuk keamanan sungguhan, autentikasi perlu dipindah ke server (misalnya `WebMain.java`).
