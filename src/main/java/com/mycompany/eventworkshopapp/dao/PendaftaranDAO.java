/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.dao;

/**
 *
 * @author ASUS
 */
import com.mycompany.eventworkshopapp.database.KoneksiDB;
import com.mycompany.eventworkshopapp.model.AuditLog;
import com.mycompany.eventworkshopapp.model.Mahasiswa;
import com.mycompany.eventworkshopapp.model.Pendaftaran;
import com.mycompany.eventworkshopapp.model.Peserta;
import com.mycompany.eventworkshopapp.model.RoleUser;
import com.mycompany.eventworkshopapp.model.StatusPendaftaran;
import com.mycompany.eventworkshopapp.model.TipePeserta;
import com.mycompany.eventworkshopapp.model.UserSession;
import com.mycompany.eventworkshopapp.model.Vip;
import com.mycompany.eventworkshopapp.service.AuthService;
import com.mycompany.eventworkshopapp.service.KuotaHabisException;
import com.mycompany.eventworkshopapp.service.LayananPendaftaran;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PendaftaranDAO {
    private static final int DURASI_BAYAR_JAM = 24;

    public void daftar(String peserta, String idSesi, int jumlah) throws SQLException, KuotaHabisException {
        int idPeserta;
        try (Connection c = KoneksiDB.getKoneksi()) {
            idPeserta = cariIdPeserta(c, peserta);
        }
        daftar(idPeserta, idSesi, jumlah, BigDecimal.ZERO);
    }

    public int daftar(int idPeserta, String idSesi, int jumlah, BigDecimal diskonPersen)
            throws SQLException, KuotaHabisException {
        new AuthService().wajibRole(RoleUser.ADMIN);
        if (jumlah < 1) throw new SQLException("Jumlah tiket minimal 1.");
        batalkanYangKadaluarsa();
        try (Connection c = KoneksiDB.getKoneksi()) {
            c.setAutoCommit(false);
            BigDecimal harga;
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT harga_dasar, sisa_kuota, status_sesi, TIMESTAMP(jadwal, jam_mulai) > NOW() AS belum_mulai "
                    + "FROM sesi_workshop WHERE id_sesi=? FOR UPDATE")) {
                ps.setString(1, idSesi);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Kode sesi tidak ditemukan.");
                    if (!"AKTIF".equals(rs.getString("status_sesi"))) {
                        throw new SQLException("Sesi sudah diarsipkan.");
                    }
                    if (!rs.getBoolean("belum_mulai")) {
                        throw new SQLException("Pendaftaran ditutup, acara sudah dimulai.");
                    }
                    if (rs.getInt("sisa_kuota") < jumlah) {
                        throw new KuotaHabisException("Sisa kuota hanya " + rs.getInt("sisa_kuota"));
                    }
                    harga = rs.getBigDecimal("harga_dasar");
                }
            }
            Peserta p = cariPeserta(c, idPeserta);
            BigDecimal total = new LayananPendaftaran().hitungTagihan(p, harga, jumlah, diskonPersen);
            String sql = "INSERT INTO pendaftaran (id_sesi, id_peserta, jumlah_tiket, total_tagihan, tanggal_daftar, "
                    + "batas_bayar, harga_dasar_saat_daftar, tipe_saat_daftar, diskon_persen, id_user) "
                    + "SELECT id_sesi, ?, ?, ?, NOW(), "
                    + "LEAST(NOW() + INTERVAL " + DURASI_BAYAR_JAM + " HOUR, TIMESTAMP(jadwal, jam_mulai)), "
                    + "?, ?, ?, ? FROM sesi_workshop WHERE id_sesi=?";
            int idBaru;
            try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                ps.setInt(1, idPeserta);
                ps.setInt(2, jumlah);
                ps.setBigDecimal(3, total);
                ps.setBigDecimal(4, harga);
                ps.setString(5, p.getTipePeserta());
                ps.setBigDecimal(6, diskonPersen);
                if (UserSession.sudahLogin()) {
                    ps.setInt(7, UserSession.user().idUser());
                } else {
                    ps.setNull(7, Types.INTEGER);
                }
                ps.setString(8, idSesi);
                ps.executeUpdate();
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    rs.next();
                    idBaru = rs.getInt(1);
                }
            }
            try (PreparedStatement ps = c.prepareStatement(
                    "UPDATE sesi_workshop SET sisa_kuota = sisa_kuota - ? WHERE id_sesi=?")) {
                ps.setInt(1, jumlah);
                ps.setString(2, idSesi);
                ps.executeUpdate();
            }
            c.commit();
            return idBaru;
        }
    }

    public int batalkanYangKadaluarsa() throws SQLException {
        try (Connection c = KoneksiDB.getKoneksi()) {
            c.setAutoCommit(false);
            List<Integer> kandidat = new ArrayList<>();
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT id_pendaftaran FROM pendaftaran WHERE status='MENUNGGU_BAYAR' AND NOW() > batas_bayar "
                    + "ORDER BY id_sesi, id_pendaftaran");
                 ResultSet rs = ps.executeQuery()) {
                while (rs.next()) kandidat.add(rs.getInt(1));
            }
            int jumlahBatal = 0;
            for (int id : kandidat) {
                if (batalkan(c, id, "KADALUARSA")) jumlahBatal++;
            }
            c.commit();
            return jumlahBatal;
        }
    }

    public void batal(int id) throws SQLException {
        new AuthService().wajibRole(RoleUser.ADMIN);
        try (Connection c = KoneksiDB.getKoneksi()) {
            c.setAutoCommit(false);
            if (!batalkan(c, id, "MANUAL")) {
                throw new SQLException("Hanya yang MENUNGGU_BAYAR bisa dibatalkan.");
            }
            c.commit();
        }
    }

    public Pendaftaran cari(int idPendaftaran) throws SQLException {
        batalkanYangKadaluarsa();
        try (Connection c = KoneksiDB.getKoneksi();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM pendaftaran WHERE id_pendaftaran=?")) {
            ps.setInt(1, idPendaftaran);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("ID pendaftaran tidak ditemukan.");
                String tipe = rs.getString("tipe_saat_daftar");
                return new Pendaftaran(rs.getInt("id_pendaftaran"), rs.getString("id_sesi"),
                        rs.getInt("id_peserta"), rs.getInt("jumlah_tiket"), rs.getBigDecimal("total_tagihan"),
                        StatusPendaftaran.valueOf(rs.getString("status")),
                        rs.getTimestamp("tanggal_daftar").toLocalDateTime(),
                        rs.getTimestamp("batas_bayar").toLocalDateTime(), rs.getString("alasan_batal"),
                        rs.getBigDecimal("harga_dasar_saat_daftar"),
                        tipe == null ? null : TipePeserta.dari(tipe), rs.getBigDecimal("diskon_persen"),
                        (Integer) rs.getObject("id_user"));
            }
        }
    }

    public List<Object[]> ambilSemua() throws SQLException {
        return ambilDaftar(null);
    }

    public List<Object[]> ambilByStatus(StatusPendaftaran status) throws SQLException {
        return ambilDaftar(status);
    }

    public List<Object[]> ambilPesertaPerSesi(String idSesi) throws SQLException {
        batalkanYangKadaluarsa();
        List<Object[]> daftar = new ArrayList<>();
        String sql = "SELECT d.id_pendaftaran, p.nama_peserta, p.kontak, p.tipe_peserta, d.jumlah_tiket, d.status "
                + "FROM pendaftaran d JOIN peserta p ON p.id_peserta = d.id_peserta "
                + "WHERE d.id_sesi=? AND d.status<>'BATAL' ORDER BY p.nama_peserta";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, idSesi);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3),
                        rs.getString(4), rs.getInt(5), rs.getString(6)});
                }
            }
        }
        return daftar;
    }

    private List<Object[]> ambilDaftar(StatusPendaftaran status) throws SQLException {
        batalkanYangKadaluarsa();
        List<Object[]> daftar = new ArrayList<>();
        String sql = "SELECT d.id_pendaftaran, p.nama_peserta, d.id_sesi, d.jumlah_tiket, d.total_tagihan, d.status "
                + "FROM pendaftaran d JOIN peserta p ON p.id_peserta = d.id_peserta "
                + (status == null ? "" : "WHERE d.status=? ")
                + "ORDER BY d.id_pendaftaran";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            if (status != null) ps.setString(1, status.name());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3),
                        rs.getInt(4), rs.getBigDecimal(5), rs.getString(6)});
                }
            }
        }
        return daftar;
    }

    private boolean batalkan(Connection c, int id, String alasan) throws SQLException {
        String idSesi;
        try (PreparedStatement ps = c.prepareStatement("SELECT id_sesi FROM pendaftaran WHERE id_pendaftaran=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return false;
                idSesi = rs.getString(1);
            }
        }
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT id_sesi FROM sesi_workshop WHERE id_sesi=? FOR UPDATE")) {
            ps.setString(1, idSesi);
            ps.executeQuery().close();
        }
        int jumlah;
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT status, jumlah_tiket FROM pendaftaran WHERE id_pendaftaran=? FOR UPDATE")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next() || !"MENUNGGU_BAYAR".equals(rs.getString("status"))) return false;
                jumlah = rs.getInt("jumlah_tiket");
            }
        }
        try (PreparedStatement ps = c.prepareStatement(
                "UPDATE pendaftaran SET status='BATAL', alasan_batal=? WHERE id_pendaftaran=?")) {
            ps.setString(1, alasan);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
        try (PreparedStatement ps = c.prepareStatement(
                "UPDATE sesi_workshop SET sisa_kuota = sisa_kuota + ? WHERE id_sesi=?")) {
            ps.setInt(1, jumlah);
            ps.setString(2, idSesi);
            ps.executeUpdate();
        }
        boolean otomatis = "KADALUARSA".equals(alasan);
        Integer idUser = !otomatis && UserSession.sudahLogin() ? UserSession.user().idUser() : null;
        new AuditLogDAO().catat(c, new AuditLog(0, idUser, otomatis ? "BATAL_OTOMATIS" : "BATAL_MANUAL",
                "pendaftaran", String.valueOf(id), otomatis ? "Lewat batas bayar" : "Dibatalkan petugas", null));
        return true;
    }

    private int cariIdPeserta(Connection c, String kunci) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT id_peserta FROM peserta WHERE nama_peserta=? OR CAST(id_peserta AS CHAR)=?")) {
            ps.setString(1, kunci);
            ps.setString(2, kunci);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("Peserta belum terdaftar.");
                int id = rs.getInt(1);
                if (rs.next()) throw new SQLException("Nama ini lebih dari satu, ketik ID pesertanya.");
                return id;
            }
        }
    }

    private Peserta cariPeserta(Connection c, int id) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement("SELECT * FROM peserta WHERE id_peserta=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("Peserta belum terdaftar.");
                String nama = rs.getString("nama_peserta");
                String kontak = rs.getString("kontak");
                String tipe = rs.getString("tipe_peserta");
                Peserta p = switch (tipe) {
                    case "Mahasiswa" -> new Mahasiswa(id, nama, kontak);
                    case "VIP" -> new Vip(id, nama, kontak);
                    default -> new Peserta(id, nama, kontak);
                };
                p.setTipePeserta(tipe);
                return p;
            }
        }
    }
}