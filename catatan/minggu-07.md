## Catatan Minggu 07 : Koleksi

## Yang saya kerjakan
Pada minggu 7 saya mengerjakan empat method di JadwalPeminjaman: bentrok, semuaUrutMulai, perAset, dan hapus. Untuk batas waktu, saya memutuskan peminjaman yang selesai tepat saat peminjaman lain mulai tidak dianggap bentrok, dan keputusan ini saya buktikan lewat BatasBentrokTest serta saya catat di asumsi.md. Data disimpan dalam satu List, dan Map hanya dibuat sementara saat perAset dipanggil. Semua tes lulus (47 tes, 0 gagal).

## Keputusan Desain
Ada dua keputusan desain di minggu 7. Pertama, peminjaman yang selesai tepat saat peminjaman lain mulai pada aset yang sama tidak dianggap bentrok, karena peminjaman berurutan itu wajar, sehingga bentrok memakai isBefore dan keputusan ini dibuktikan lewat BatasBentrokTest. Kedua, peminjaman disimpan dalam satu List dan Map hanya dibuat sementara saat perAset dipanggil, karena datanya masih sedikit dan urutan masuk perlu dipertahankan.

## Kendala
Kendala saya adalah bingung baris throw mana yang harus diganti, dan lupa menambahkan import Comparator dan HashMap sehingga kodenya bergaris merah. Setelah diperbaiki dan disimpan, semua tes lulus.

## Penggunaan AI
- Alat yang dipakai : Claude
- Bagian yang dibantu AI : Saya gunakan untuk membantu memahami soal minggu 7 dan langkah pengerjaannya. AI juga membantu menuliskan kode keempat method dan BatasBentrokTest. Kode tersebut saya tempel, jalankan, dan uji sendiri sampai semua tes lulus.
- Prompt utama : 
    a. Bantu aku mengerjakan week7, step pertama apa yang harus dikerjakan
    b. Bagian mana yang diganti di JadwalPeminjaman.java (bentrok, semuaUrutMulai, perAset, hapus)
    c. Bantu aku membuat BatasBentrokTest dan mencatat keputusan batas waktu di asumsi.md.
- Yang saya ubah atau tolak dari saran AI : Saya mengikuti sebagian besar saran AI, lalu menyesuaikannya dengan kode dan struktur proyek saya, misalnya letak baris yang diganti dan import yang perlu ditambahkan. Keputusan batas waktu saya cocokkan dengan tes buatan saya sendiri.
- Satu hal yang saya pahami lebih baik sekarang: Saya lebih paham cara mengecek bentrok: dua rentang waktu bentrok kalau mulai baru lebih awal dari selesai lama dan mulai lama lebih awal dari selesai baru, sehingga yang selesai tepat saat yang lain mulai tidak dianggap bentrok.
