package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static id.ac.upb.asetpinjam.TestSupport.laptop;
import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import static id.ac.upb.asetpinjam.model.StatusPeminjaman.DIBATALKAN;
import static id.ac.upb.asetpinjam.model.StatusPeminjaman.DISETUJUI;
import static id.ac.upb.asetpinjam.model.StatusPeminjaman.DITOLAK;

/**
 * Keputusan saya minggu 9:
 * 1. Peminjaman berstatus DIAJUKAN tidak dihitung dalam kuota laptop.
 * 2. Peminjaman DITOLAK atau DIBATALKAN tidak lagi menempati jadwal.
 */
@Tag("week9")
class KeputusanMinggu9Test {

    @Test
    void peminjamanDitolakTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        Peminjaman lama = pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11);
        lama.ubahStatus(DITOLAK);
        jadwal.tambah(lama);

        Peminjaman baru = pinjam("2", peminjam("P2"), ruang("R-1"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    @Test
    void peminjamanDibatalkanTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        Peminjaman lama = pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11);
        lama.ubahStatus(DISETUJUI);
        lama.ubahStatus(DIBATALKAN);
        jadwal.tambah(lama);

        Peminjaman baru = pinjam("2", peminjam("P2"), ruang("R-1"), 9, 11);
        assertThat(jadwal.bentrok(baru)).isFalse();
    }

    @Test
    void peminjamanDiajukanTidakDihitungDalamKuota() {
        int kuota = 2;
        JadwalPeminjaman jadwal = new JadwalPeminjaman(kuota);
        Peminjam budi = peminjam("P-BUDI");
        for (int i = 1; i <= kuota; i++) {
            jadwal.tambah(pinjam("k" + i, budi, laptop("L-" + i), 8, 9));
        }

        Peminjaman tambahan = pinjam("x", budi, laptop("L-9"), 8, 9);
        assertThatCode(() -> jadwal.ajukan(tambahan)).doesNotThrowAnyException();
    }
}