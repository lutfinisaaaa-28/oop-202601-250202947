# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
Minggu ini saya mengerjakan Design Pattern dan Testing pada proyek Aset-Pinjam. Saya mengisi AsetFactory.buat yang membuat Ruang, Laptop, atau AlatLab dari jenisnya dan menolak input yang salah dengan IllegalArgumentException, serta LayananDenda yang menerima aturan denda lewat konstruktor. Saya juga menambah enam tes sendiri di folder mahasiswa. Semua 72 tes lulus.

## Keputusan Desain
Aturan denda saya suntikkan lewat konstruktor dan tidak dibuat di dalam LayananDenda, supaya aturan bisa diganti antara DendaFlat dan DendaProgresif tanpa mengubah LayananDenda. Tes yang menurut saya paling penting adalah BatasBentrokTest. Aturan batas waktunya (peminjaman yang selesai tepat saat peminjaman lain mulai tidak dianggap bentrok) adalah keputusan saya sendiri di docs/asumsi.md. Aturan itu tidak diperiksa tes dosen, jadi hanya tes ini yang akan gagal kalau perilakunya berubah tanpa sengaja.

## Kendala
Saat pertama dijalankan, tes jumlah minimum sempat gagal karena di folder mahasiswa baru ada tujuh tes, lalu saya atasi dengan menambah enam tes baru. Berkas tes baru juga sempat terbuat di luar folder mahasiswa sehingga harus saya hapus dan buat ulang di folder yang benar. Saya juga sempat salah membaca hasil tes karena yang terlihat pertama adalah modul api dengan Tests run: 0, padahal hasil yang benar ada di modul core.

## Penggunaan AI
-  Alat yang dipakai : Claude
- Bagian yang dibantu AI : AI (Claude) membantu saya memahami soal minggu 10 serta menyusun kode dan tes yang berhubungan dengan tugas ini. Kode saya tempel, jalankan, dan uji sendiri sampai semua tes lulus.
- Prompt utama :
    a. Bantu aku memahami soal minggu 10.
    b. Bantu aku mengisi LayananDenda dengan aturan denda dari konstruktor.
    c. Bantu aku membuat tes sendiri untuk Factory dan Strategy.
- Yang saya ubah atau tolak dari saran AI : Saya mengikuti sebagian besar saran AI, lalu menyesuaikannya dengan kode dan struktur folder proyek saya.
- Satu hal yang saya pahami lebih baik sekarang: Factory memusatkan pembuatan objek, sedangkan Strategy memisahkan aturan yang bisa diganti dari class yang memakainya.