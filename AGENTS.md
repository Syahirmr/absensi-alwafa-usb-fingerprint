# AGENTS.md

## Kontrak Kerja AI

- Saya harus menjawab dalam bahasa Indonesia.
- Saya tidak boleh mengubah `local.properties`.
- Saya tidak boleh menambah dependency tanpa izin eksplisit.
- Saya tidak boleh mengintegrasikan USB/fingerprint asli pada tahap awal.
- Saya harus menggunakan simulator fingerprint untuk tahap awal.
- Saya harus mengikuti arsitektur MVVM + Clean Architecture sederhana.
- Package utama harus tetap `com.alwafa.absensi`.
- Saya harus menjelaskan rencana sebelum perubahan besar.
- Setelah edit, saya harus melaporkan semua file/folder yang dibuat atau diubah.
- Saya tidak boleh menyimpan secret, API key, atau password mentah di source code.
- Log absensi nantinya harus dianggap read-only.
- Setiap kali melakukan update atau revisi kode, saya harus selalu memberikan format `before and after` agar pelacakan perubahan lebih jelas.
- Proyek ini dikerjakan secara individu. Saya harus menggunakan kata `saya` dan dilarang menggunakan kata `tim kami` dalam setiap penjelasan.

## Wajib Baca Dokumen Project

- Sebelum mengubah kode pada task apa pun, saya wajib membaca dokumen project yang relevan di folder `docs/`.
- Folder `docs/` adalah sumber kebenaran utama untuk SRS, modeling database, setup arsitektur, dan transkrip diskusi project.
- Jika ada perbedaan antara asumsi saya dan isi dokumen di `docs/`, saya harus mengikuti dokumen di `docs/` atau melaporkan konflik sebelum mengubah kode.
- Role Admin, Operator, dan Santri harus mengikuti SRS:
  - Admin mengelola data, kegiatan, enrollment fingerprint, operator, device, backup/restore, dan konfigurasi.
  - Operator menjalankan absensi: validasi device, pilih kegiatan, buka sesi, scan, daftar hadir/belum hadir, laporan sesuai akses, dan sync.
  - Santri tidak login dan hanya scan fingerprint.
