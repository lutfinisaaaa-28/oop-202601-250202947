package id.ac.upb.asetpinjam.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

import id.ac.upb.asetpinjam.exception.DataAksesException;
import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.AlatLab;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import id.ac.upb.asetpinjam.model.Kondisi;
import id.ac.upb.asetpinjam.model.Laptop;
import id.ac.upb.asetpinjam.model.Ruang;
import id.ac.upb.asetpinjam.model.StatusAset;

/** Akses data aset dengan JDBC. */
public class JdbcAsetDAO implements AsetDAO {

    private final Supplier<Connection> sumberKoneksi;

    public JdbcAsetDAO(Supplier<Connection> sumberKoneksi) {
        this.sumberKoneksi = sumberKoneksi;
    }

    @Override
    public void simpan(Aset aset) {
        String sql = "INSERT INTO aset (kode, nama, jenis, status, kondisi, kapasitas, "
                + "spesifikasi, nomor_inventaris, laboratorium, tingkat_risiko) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        Integer kapasitas = null;
        String spesifikasi = null;
        String nomor = null;
        String lab = null;
        String risiko = null;
        if (aset instanceof Ruang ruang) {
            kapasitas = ruang.getKapasitas();
        } else if (aset instanceof Laptop laptop) {
            spesifikasi = laptop.getSpesifikasi();
            nomor = laptop.getNomorInventaris();
        } else if (aset instanceof AlatLab alat) {
            lab = alat.getLaboratorium();
            risiko = alat.getTingkatRisiko().name();
        }
        try (Connection c = sumberKoneksi.get();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, aset.getKode());
            ps.setString(2, aset.getNama());
            ps.setString(3, aset.getJenis().name());
            ps.setString(4, aset.getStatus().name());
            ps.setString(5, aset.getKondisi().name());
            ps.setObject(6, kapasitas, Types.INTEGER);
            ps.setString(7, spesifikasi);
            ps.setString(8, nomor);
            ps.setString(9, lab);
            ps.setString(10, risiko);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menyimpan aset " + aset.getKode(), e);
        }
    }

    @Override
    public Optional<Aset> cariByKode(String kode) {
        String sql = "SELECT * FROM aset WHERE kode = ?";
        try (Connection c = sumberKoneksi.get();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? Optional.of(bacaAset(rs)) : Optional.empty();
            }
        } catch (SQLException e) {
            throw new DataAksesException("Gagal mencari aset " + kode, e);
        }
    }

    @Override
    public List<Aset> semua() {
        String sql = "SELECT * FROM aset ORDER BY kode";
        try (Connection c = sumberKoneksi.get();
                PreparedStatement ps = c.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            List<Aset> hasil = new ArrayList<>();
            while (rs.next()) {
                hasil.add(bacaAset(rs));
            }
            return hasil;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal membaca daftar aset", e);
        }
    }

    @Override
    public void perbarui(Aset aset) {
        String sql = "UPDATE aset SET nama = ?, status = ?, kondisi = ? WHERE kode = ?";
        try (Connection c = sumberKoneksi.get();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, aset.getNama());
            ps.setString(2, aset.getStatus().name());
            ps.setString(3, aset.getKondisi().name());
            ps.setString(4, aset.getKode());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Gagal memperbarui aset " + aset.getKode(), e);
        }
    }

    @Override
    public boolean hapus(String kode) {
        String sql = "DELETE FROM aset WHERE kode = ?";
        try (Connection c = sumberKoneksi.get();
                PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new DataAksesException("Gagal menghapus aset " + kode, e);
        }
    }

    private Aset bacaAset(ResultSet rs) throws SQLException {
        JenisAset jenis = JenisAset.valueOf(rs.getString("jenis"));
        String[] atribut = switch (jenis) {
            case RUANG -> new String[] {rs.getString("kapasitas")};
            case LAPTOP -> new String[] {
                rs.getString("spesifikasi"), rs.getString("nomor_inventaris")};
            case ALAT_LAB -> new String[] {
                rs.getString("laboratorium"), rs.getString("tingkat_risiko")};
        };
        Aset aset = AsetFactory.buat(jenis, rs.getString("kode"), rs.getString("nama"), atribut);
        aset.setStatus(StatusAset.valueOf(rs.getString("status")));
        aset.setKondisi(Kondisi.valueOf(rs.getString("kondisi")));
        return aset;
    }
}
