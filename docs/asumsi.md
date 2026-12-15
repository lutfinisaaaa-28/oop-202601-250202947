# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok. Peminjaman yang selesai tepat saat peminjaman lain mulai pada aset yang sama masih boleh.
- Alasan: Peminjaman yang berurutan itu wajar, misalnya satu kelompok selesai jam 11 lalu kelompok berikutnya langsung memakai ruangan jam 11. Kalau dianggap bentrok, jam tersebut terbuang sia-sia.
- Dampak ke kode: JadwalPeminjaman.bentrok memakai perbandingan isBefore (kurang dari), bukan kurang dari atau sama dengan.
- Tes yang membuktikan: BatasBentrokTest (selesaiSamaDenganMulaiTidakBentrok dan tumpangTindihSatuMenitMasihBentrok)

## Asumsi lain

## Struktur data minggu-07
- Keputusan: Peminjaman disimpan dalam satu List. Map hanya dibuat sementara saat perAset dipanggil.
- Alasan: Datanya masih sedikit dan urutan masuk perlu dipertahankan, jadi List cukup sederhana. Kalau disimpan langsung dalam Map per aset, kodenya jadi lebih rumit padahal bentrok, hapus, dan urut mulai tetap perlu melihat semua peminjaman.

## Rumus denda progresif (minggu 5)
- Keputusan: Denda progresif saya buat sederhana. Tujuh hari pertama dihitung sama seperti DendaFlat, lalu mulai hari ke-8 dendanya per hari dikali 1,5.
- Alasan: Kalau terlambatnya sebentar, dendanya sama seperti biasa. Kalau terlambatnya sudah lama, dendanya menjadi lebih berat supaya peminjam tidak terlambat berlama-lama. Rumus ini juga mudah saya pahami dan tetap memenuhi syarat tes: 0 hari menghasilkan 0, tidak pernah lebih murah dari flat, dan tidak pernah turun saat hari bertambah.

## Kuota laptop dan status DIAJUKAN (minggu 9)
- Keputusan: Peminjaman berstatus DIAJUKAN tidak dihitung dalam kuota laptop. Kuota hanya dihitung dari peminjaman berstatus DISETUJUI atau DIPINJAM.
- Alasan: Peminjaman yang baru diajukan belum tentu disetujui, jadi belum pantas mengurangi jatah peminjam. Aturan ini juga sesuai dengan soal.
- Tes yang membuktikan: KeputusanMinggu9Test (peminjamanDiajukanTidakDihitungDalamKuota).

## Peminjaman ditolak atau dibatalkan dan jadwal (minggu 9)
- Keputusan: Peminjaman berstatus DITOLAK atau DIBATALKAN tidak lagi menempati jadwal, sehingga tidak dianggap bentrok.
- Alasan: Peminjaman yang ditolak atau dibatalkan tidak jadi dipakai, jadi waktunya masih bisa diajukan oleh peminjam lain.
- Dampak ke kode: JadwalPeminjaman.bentrok (kode minggu 7) melewati peminjaman berstatus DITOLAK atau DIBATALKAN.
- Tes yang membuktikan: KeputusanMinggu9Test (peminjamanDitolakTidakMenempatiJadwal dan peminjamanDibatalkanTidakMenempatiJadwal).
