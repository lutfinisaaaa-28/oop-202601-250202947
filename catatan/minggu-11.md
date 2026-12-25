## Catatan Minggu 11 : Persistensi Data: DAO dan JDBC

## Yang saya kerjakan
Saya menghubungkan program Aset-Pinjam ke database PostgreSQL dengan Docker, lalu mengisi JdbcAsetDAO dan JdbcPeminjamanDAO untuk menyimpan, membaca, dan memperbarui data. SQL hanya ditulis di kelas DAO dengan PreparedStatement agar aman dari input berbahaya. Hasil tesnya 82 tes, 0 gagal, dan 0 dilewati.

## Keputusan Desain
Saya menjalankan database PostgreSQL dengan Docker memakai perintah `docker compose up -d`, lalu mengatur DB_URL, DB_USER, dan DB_PASSWORD agar program bisa tersambung. Setelah itu saya mengisi JdbcAsetDAO dan JdbcPeminjamanDAO untuk menyimpan, membaca, dan memperbarui data aset serta peminjaman. Hasil tesnya 82 tes, 0 gagal, dan 0 dilewati.

## Kendala
Kendala saya ada pada persiapan database. Saat pertama kali menjalankan Docker, pengunduhan PostgreSQL memakan waktu beberapa menit dan Windows meminta izin jaringan, sehingga saya pilih Allow. Saya juga sempat bingung mengatur variabel database di terminal dan menentukan berkas mana yang harus diisi kode. Setelah diikuti satu per satu, database berjalan dan semua tes lulus.

## Penggunaan AI
- Alat yang dipakai : Claude
- Bagian yang dibantu AI : Saya dibantu AI (Claude) untuk menulis kode JdbcAsetDAO dan JdbcPeminjamanDAO, memandu langkah menjalankan database dengan Docker, dan menyusun kalimat catatan ini. Saya sendiri yang menjalankan perintah di terminal, menyalin kode ke berkas, dan menjalankan tes sampai lulus.
- Prompt utama :
    a. Bantu aku mengerjakan week 11.
    b. Kenapa pakai PreparedStatement, apa fungsi try-with-resources, dan bagaimana data jadi objek aset?
- Yang saya ubah atau tolak dari saran AI : Kode JdbcAsetDAO dan JdbcPeminjamanDAO saya pakai tanpa diubah, karena semua tes lulus. Yang saya ubah hanya catatan: saya meminta kalimatnya dipersingkat atau diperjelas sesuai kebutuhan saya.
- Satu hal yang saya pahami lebih baik sekarang: kegunaan Docker. Saya bisa menjalankan PostgreSQL lewat satu perintah tanpa memasangnya langsung di laptop.
