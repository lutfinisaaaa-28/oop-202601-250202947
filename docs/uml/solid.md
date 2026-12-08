# Prinsip SOLID pada Aset-Pinjam

## 1. Open/Closed Principle (OCP) pada AturanDenda

AturanDenda adalah interface dengan dua implementasi, yaitu DendaFlat dan DendaProgresif. Kalau nanti ada aturan denda baru, saya cukup membuat class baru yang mengimplementasikan AturanDenda. Class lama tidak perlu diubah sama sekali.

Alasannya: perilaku baru ditambahkan lewat class baru, bukan dengan mengedit kode yang sudah berjalan dan sudah dites. Jadi risiko merusak fitur lama kecil, dan pengembangan lebih mudah. Inilah arti terbuka untuk ditambah, tertutup untuk diubah.

## 2. Liskov Substitution Principle (LSP) pada Aset

Ruang, Laptop, dan AlatLab adalah turunan dari Aset. Masing-masing meng-override hitungDenda() dengan aturannya sendiri, tetapi kode yang memakai Aset tidak perlu tahu jenis aslinya.

Alasannya: subclass bisa menggantikan Aset di mana saja tanpa membuat program salah. Itu tanda pewarisan di sini dipakai dengan benar.