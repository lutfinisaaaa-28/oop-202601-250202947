package id.ac.upb.asetpinjam.mahasiswa;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static id.ac.upb.asetpinjam.TestSupport.peminjam;
import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static id.ac.upb.asetpinjam.TestSupport.ruang;
import id.ac.upb.asetpinjam.denda.DendaFlat;
import id.ac.upb.asetpinjam.denda.LayananDenda;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.TingkatRisiko;

/** Tes buatan saya untuk Factory, Strategy, dan batas bentrok (minggu 10). */
@Tag("week10")
class PatternMinggu10Test {

    @Test
    void factoryLaptopMenyimpanSpesifikasi() {
        Aset a = AsetFactory.buat(JenisAset.LAPTOP, "L-1", "Laptop", "i5/16GB", "INV-1");
        assertThat(((Laptop) a).getSpesifikasi()).isEqualTo("i5/16GB");
    }

    @Test
    void factoryAlatLabMenyimpanLaboratorium() {
        Aset a = AsetFactory.buat(JenisAset.ALAT_LAB, "T-1", "Alat", "Lab Kimia", "SEDANG");
        assertThat(((AlatLab) a).getLaboratorium()).isEqualTo("Lab Kimia");
    }

    @Test
    void factoryMenerimaTingkatRisikoHurufKecil() {
        Aset a = AsetFactory.buat(JenisAset.ALAT_LAB, "T-2", "Alat", "Lab Fisika", "tinggi");
        assertThat(((AlatLab) a).getTingkatRisiko()).isEqualTo(TingkatRisiko.TINGGI);
    }

    @Test
    void factoryMenolakTingkatRisikoTidakDikenal() {
        assertThatThrownBy(() -> AsetFactory.buat(JenisAset.ALAT_LAB, "T-3", "Alat", "Lab", "SANGAT"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void layananDendaFlatSamaDenganDendaAset() {
        Aset a = ruang("R-1");
        assertThat(new LayananDenda(new DendaFlat()).hitung(a, 2)).isEqualTo(a.hitungDenda(2));
    }

    @Test
    void bentrokTidakTerjadiPadaAsetBerbedaMeskiWaktuSama() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(2);
        jadwal.tambah(pinjam("1", peminjam("P1"), ruang("R-1"), 9, 11));
        assertThat(jadwal.bentrok(pinjam("2", peminjam("P2"), ruang("R-2"), 9, 11))).isFalse();
    }
}