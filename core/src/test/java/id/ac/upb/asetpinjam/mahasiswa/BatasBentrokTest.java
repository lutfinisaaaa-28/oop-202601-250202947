package id.ac.upb.asetpinjam.mahasiswa;

import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.Ruang;

/**
 * Keputusan saya: peminjaman yang selesai tepat saat peminjaman lain mulai
 * pada aset yang sama TIDAK dianggap bentrok (batas waktu dianggap bebas).
 */
@Tag("week7")
class BatasBentrokTest {

    private static final LocalDateTime HARI = LocalDateTime.of(2026, 1, 5, 0, 0);

    private final Peminjam peminjam = new Peminjam("P1", "Budi");
    private final Aset ruang = new Ruang("R-1", "Ruang Rapat", 10);
    private JadwalPeminjaman jadwal;

    @BeforeEach
    void siapkan() {
        jadwal = new JadwalPeminjaman(2);
    }

    private Peminjaman pinjam(String id, int dariJam, int sampaiJam) {
        return new Peminjaman(id, peminjam, ruang, HARI.plusHours(dariJam), HARI.plusHours(sampaiJam));
    }

    @Test
    void selesaiSamaDenganMulaiTidakBentrok() {
        jadwal.tambah(pinjam("1", 9, 11));
        assertThat(jadwal.bentrok(pinjam("2", 11, 13))).isFalse();
    }

    @Test
    void mulaiSamaDenganSelesaiTidakBentrok() {
        jadwal.tambah(pinjam("1", 11, 13));
        assertThat(jadwal.bentrok(pinjam("2", 9, 11))).isFalse();
    }

    @Test
    void tumpangTindihSatuMenitMasihBentrok() {
        jadwal.tambah(pinjam("1", 9, 11));
        Peminjaman baru = new Peminjaman("2", peminjam, ruang,
                HARI.plusHours(11).minusMinutes(1), HARI.plusHours(13));
        assertThat(jadwal.bentrok(baru)).isTrue();
    }

    @Test
    void rentangYangSamaPersisBentrok() {
        jadwal.tambah(pinjam("1", 9, 11));
        assertThat(jadwal.bentrok(pinjam("2", 9, 11))).isTrue();
    }
}
