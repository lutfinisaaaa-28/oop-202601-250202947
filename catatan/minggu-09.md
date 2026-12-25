## Catatan Minggu 09 : Exception Handling

## Yang saya kerjakan 
Minggu ini saya mengerjakan Exception Handling pada proyek Aset-Pinjam. Saya mengubah konstruktor StatusTidakSahException, PeminjamanBentrokException, dan KuotaHabisException agar pesannya jelas (menyebut status asal dan tujuan, kode aset, serta id peminjam dan kuota). Saya mengisi ubahStatus di Peminjaman supaya hanya perpindahan status yang sah yang diterima, dan ajukan di JadwalPeminjaman yang memeriksa bentrok dan kuota laptop sebelum menambahkan peminjaman. Semua 59 tes lulus.

## Keputusan Desain
Saya memutuskan bahwa peminjaman berstatus DIAJUKAN tidak dihitung dalam kuota laptop karena belum tentu disetujui. Peminjaman DITOLAK atau DIBATALKAN juga tidak lagi menempati jadwal, sehingga bentrok melewatinya. Keduanya saya buktikan lewat KeputusanMinggu9Test dan saya catat di docs/asumsi.md.

## Kendala
Kendala saya terjadi saat membuat berkas tes baru. Berkas sempat berada di luar folder mahasiswa sehingga paketnya tidak cocok, jadi saya hapus dan buat ulang langsung di folder yang benar. Saya juga sempat salah membaca hasil tes karena yang terlihat pertama adalah modul api dengan Tests run: 0, padahal hasil yang benar ada di modul core.

## Penggunaan AI
- Alat yang dipakai : Claude
- Bagian yang dibantu AI : Saya menggunakan AI (Claude) untuk memahami soal, menyusun kode exception, ubahStatus, dan ajukan, serta menulis KeputusanMinggu9Test, lalu saya tempel, jalankan, dan uji sendiri sampai semua tes lulus.
- Prompt utama : 
    a. Bantu aku memahami soal minggu 9 (Exception Handling) dan cara mengerjakannya.
    b. Bantu aku mengisi tiga exception, ubahStatus, dan ajukan di JadwalPeminjaman.
    c. Bantu aku membuat tes untuk dua keputusan minggu 9.
- Yang saya ubah atau tolak dari saran AI : Saya mengikuti sebagian besar saran AI, lalu menyesuaikannya dengan kode proyek saya, termasuk dua keputusan desain yang saya cocokkan dengan tes sendiri.
- Satu hal yang saya pahami lebih baik sekarang: Saya lebih paham bahwa perpindahan status harus dicek sebelum dilakukan, sehingga kalau exception dilempar, status objek tetap seperti semula.
