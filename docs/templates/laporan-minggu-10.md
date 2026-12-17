# Laporan Singkat (minggu 10)

## 1. Tujuan dan ruang lingkup
Minggu ini saya menerapkan pola Factory dan Strategy pada proyek Aset-Pinjam serta menulis unit test sendiri. AsetFactory.buat membuat aset (Ruang, Laptop, atau AlatLab) dari jenisnya, dan LayananDenda menerima aturan denda lewat konstruktor. Saya juga menambah enam tes buatan sendiri di folder mahasiswa.

## 2. Desain
AsetFactory menjadi satu pintu untuk membuat aset, sehingga pemanggil cukup memberi jenis dan atribut tanpa perlu tahu class konkretnya. LayananDenda tidak membuat aturan denda sendiri, tetapi menerimanya dari luar (DendaFlat atau DendaProgresif), sehingga aturan bisa diganti tanpa mengubah LayananDenda.

## 3. Hasil
Semua tes lulus, yaitu 72 tes dengan 0 gagal dan 0 error, saat dijalankan dengan .\scripts\uji.ps1 -Minggu 10. Tautan commit: (isi setelah push).

## 4. Keputusan dan asumsi
Keputusan batas waktu bentrok (peminjaman yang selesai tepat saat peminjaman lain mulai tidak dianggap bentrok) saya catat di docs/asumsi.md dan saya jaga lewat BatasBentrokTest. Tes ini menurut saya paling penting karena aturannya adalah keputusan saya sendiri dan tidak diperiksa tes dosen, jadi hanya tes ini yang akan gagal kalau perilakunya berubah tanpa sengaja.

## 5. Kendala dan solusi
Tes jumlah minimum sempat gagal karena di folder mahasiswa baru ada tujuh tes, lalu saya atasi dengan menambah enam tes baru. Berkas tes baru juga sempat terbuat di luar folder mahasiswa, sehingga saya hapus dan buat ulang di folder yang benar.

## 6. Refleksi
Testing membantu saya cepat tahu bagian mana yang belum benar, misalnya saat LayananDenda belum diisi, tes langsung menunjukkan letak masalahnya. Kalau mengulang, saya akan menulis tes sendiri lebih awal, sebelum kodenya selesai, supaya menjadi panduan pengerjaan.