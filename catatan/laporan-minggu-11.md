## Laporan Singkat Minggu 11

## 1. Tujuan dan ruang lingkup
Tujuan tugas minggu 11 adalah menghubungkan program Aset-Pinjam ke database PostgreSQL menggunakan JDBC dan pola DAO. Ruang lingkupnya meliputi pembuatan kelas JdbcAsetDAO dan JdbcPeminjamanDAO untuk menyimpan, membaca, dan memperbarui data, serta menjalankan database dengan Docker. Menghapus data tersedia untuk aset. Tampilan program dan API tidak dikerjakan pada minggu ini.

## 2. Desain
Database PostgreSQL dijalankan dengan Docker lewat berkas `docker-compose.yml`, menggunakan perintah `docker compose up -d`. Program tersambung ke database memakai variabel DB_URL, DB_USER, dan DB_PASSWORD yang dibaca oleh kelas Koneksi.Program memakai pola DAO, jadi semua SQL ditaruh di JdbcAsetDAO dan JdbcPeminjamanDAO. Semua jenis aset disimpan di satu tabel `aset` yang dibedakan lewat kolom `jenis`, dan objeknya dibuat lewat AsetFactory saat dibaca.

## 3. Hasil
Database berhasil dijalankan dengan Docker dan program dapat tersambung. Aset dan peminjaman dapat disimpan lalu dibaca kembali, dan statusnya dapat diperbarui. Tes dijalankan dengan `.\scripts\uji.ps1 -Minggu 11`, hasilnya 82 tes dengan 0 gagal, 0 error, dan 0 dilewati, termasuk 10 tes DAO minggu 11.
![Hasil tes minggu 11](asset/minggu-11-tes.jpeg)

## 4. Keputusan dan asumsi
Saya memakai skema database bawaan tanpa perubahan. Semua jenis aset disimpan di satu tabel `aset`, dan kolom yang tidak dipakai suatu jenis dibiarkan kosong. Saya menganggap peminjam dan aset sudah ada di database sebelum peminjaman disimpan. Method `perbarui` hanya mengubah nama, status, dan kondisi, karena atribut khusus seperti kapasitas atau spesifikasi tidak berubah pada model. Data peminjam dibaca dengan JOIN, sedangkan aset dibaca lewat AsetDAO.

## 5. Kendala dan solusi
Kendala saya ada pada persiapan dan pengisian kode. Pengunduhan PostgreSQL lewat Docker butuh beberapa menit dan Windows meminta izin jaringan, sehingga saya memilih Allow dan menunggu sampai container berstatus Started. Saya juga sempat bingung mengatur variabel database di terminal dan menentukan berkas yang harus diisi. Solusinya, saya mengisi DB_URL, DB_USER, dan DB_PASSWORD di terminal yang sama dengan tempat menjalankan tes, lalu memeriksa nama tab dan tulisan TODO sebelum menempelkan kode.

## 6. Refleksi
Dari tugas ini saya belajar bahwa pola DAO membuat kode lebih rapi karena semua SQL berada di satu tempat. Saya juga jadi mengerti bahwa PreparedStatement penting agar input tidak dijalankan sebagai perintah SQL, dan Docker memudahkan menjalankan database tanpa memasang PostgreSQL di laptop. Karena kode DAO masih banyak dibantu AI, saya perlu mempelajarinya lagi supaya bisa menulisnya sendiri.