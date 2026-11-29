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
- Keputusan: (isi)
- Alasan: (isi)
- Dampak ke kode: (isi)
- Tes yang membuktikan: (isi)

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.

## Rumus denda progresif (minggu 5)
- Keputusan: Denda progresif saya buat sederhana. Tujuh hari pertama dihitung sama seperti DendaFlat, lalu mulai hari ke-8 dendanya per hari dikali 1,5.
- Alasan: Kalau terlambatnya sebentar, dendanya sama seperti biasa. Kalau terlambatnya sudah lama, dendanya menjadi lebih berat supaya peminjam tidak terlambat berlama-lama. Rumus ini juga mudah saya pahami dan tetap memenuhi syarat tes: 0 hari menghasilkan 0, tidak pernah lebih murah dari flat, dan tidak pernah turun saat hari bertambah.
