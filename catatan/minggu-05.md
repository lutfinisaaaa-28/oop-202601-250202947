## Catatan Minggu 05 : Abstraction

 ## Yang Saya Kerjakan
 Minggu ini saya mengerjakan Abstraction pada proyek Aset-Pinjam. Saya mengisi bisaDipinjam() di Aset, menjadikan Aset abstract class dengan hitungDenda abstrak, serta mengimplementasikan interface AturanDenda di DendaFlat dan DendaProgresif. Rumus progresif (tujuh hari pertama sama seperti flat, mulai hari ke-8 dikali 1,5) saya catat di docs/asumsi.md, dan semua tes lulus.

 ## Keputusan Desain
 Keputusan desain saya adalah rumus denda progresif pada DendaProgresif: tujuh hari pertama dihitung sama seperti DendaFlat, lalu mulai hari ke-8 dendanya per hari dikali 1,5. Rumus ini saya pilih karena sederhana dan memenuhi syarat tes.

 ## Kendala
 Kendala saya minggu ini terjadi saat mengubah hitungDenda di Aset.java menjadi abstrak: ada kurung kurawal } sisa dari method lama sehingga muncul error merah, dan error hilang setelah kurung itu dihapus. Saya juga sempat salah membaca hasil tes karena yang terlihat pertama adalah modul api dengan Tests run: 0, padahal hasil yang benar ada di modul core.

 ## Penggunaan AI
 - Alat yang dipakai : Claude
 - Bagian yang dibantu AI : Saya menggunakan AI (Claude) untuk memahami soal, menyusun kode bisaDipinjam(), DendaFlat, dan DendaProgresif, serta membaca hasil tes, lalu saya tulis, jalankan, dan verifikasi sendiri sampai semua tes lulus.
 - Prompt utama : 
    a. Bantu aku paham soal minggu 5, beda abstract class sama interface, dan cara ngerjainnya.
    b. Bantu aku isi bisaDipinjam(), jadikan Aset abstract, dan isi DendaFlat serta DendaProgresif.
    c. Ini hasil tesnya, udah benar belum? Kok ada error merah di Aset.java.
- Yang saya ubah atau tolak dari saran AI : Tidak ada
- Satu hal yang saya pahami lebih baik sekarang: Satu hal yang saya pahami lebih baik sekarang adalah perbedaan abstract class dan interface. Abstract class seperti Aset dipakai kalau class turunannya punya kode yang sama tetapi ada method yang harus diisi sendiri-sendiri, sedangkan interface seperti AturanDenda dipakai sebagai aturan yang bisa diikuti oleh class mana saja.
