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
import com.mycompany.eventworkshopapp.model.RoleUser;
import com.mycompany.eventworkshopapp.model.SesiWorkshop;
import com.mycompany.eventworkshopapp.model.StatusSesi;
import com.mycompany.eventworkshopapp.model.UserSession;
import com.mycompany.eventworkshopapp.service.AuthService;
import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class SesiWorkshopDAO {
    private static final LocalTime MULAI_BAWAAN = LocalTime.of(8, 0);
    private static final LocalTime SELESAI_BAWAAN = LocalTime.of(17, 0);

    public void tambah(SesiWorkshop s) throws SQLException {
        new AuthService().wajibRole(RoleUser.ADMIN);
        LocalTime mulai = s.jamMulai() != null ? s.jamMulai() : MULAI_BAWAAN;
        LocalTime selesai = s.jamSelesai() != null ? s.jamSelesai() : SELESAI_BAWAAN;
        validasiJam(mulai, selesai);
        String kode = "SELECT COALESCE(MAX(CAST(SUBSTRING(id_sesi, 3) AS UNSIGNED)), 0) + 1 FROM sesi_workshop";
        String sql = "INSERT INTO sesi_workshop (id_sesi, judul_sesi, sumber_sesi, jadwal, harga_dasar, "
                + "kuota_total, sisa_kuota, jam_mulai, jam_selesai) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = KoneksiDB.getKoneksi()) {
            if (bentrok(c, "", s.sumber(), s.jadwal(), mulai, selesai)) {
                throw new SQLException("Jadwal bentrok dengan sesi lain dari pemateri yang sama.");
            }
            try (PreparedStatement pk = c.prepareStatement(kode);
                 ResultSet rs = pk.executeQuery();
                 PreparedStatement ps = c.prepareStatement(sql)) {
                rs.next();
                ps.setString(1, String.format("SW%03d", rs.getInt(1)));
                ps.setString(2, s.judul());
                ps.setString(3, s.sumber());
                ps.setDate(4, s.jadwal());
                ps.setDouble(5, s.hargaDasar());
                ps.setInt(6, s.kuotaTotal());
                ps.setInt(7, s.kuotaTotal());
                ps.setTime(8, Time.valueOf(mulai));
                ps.setTime(9, Time.valueOf(selesai));
                ps.executeUpdate();
            }
        }
    }

    public List<SesiWorkshop> ambilSemua() throws SQLException {
        return ambil("SELECT * FROM sesi_workshop ORDER BY id_sesi");
    }

    public List<SesiWorkshop> ambilBisaDidaftar() throws SQLException {
        return ambil("SELECT * FROM sesi_workshop WHERE status_sesi='AKTIF' AND sisa_kuota > 0 "
                + "AND TIMESTAMP(jadwal, jam_mulai) > NOW() ORDER BY jadwal, jam_mulai");
    }

    public boolean ubah(SesiWorkshop s) throws SQLException {
        new AuthService().wajibRole(RoleUser.ADMIN);
        try (Connection c = KoneksiDB.getKoneksi()) {
            c.setAutoCommit(false);
            LocalTime mulai;
            LocalTime selesai;
            int kuotaLama;
            int sisaLama;
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT jam_mulai, jam_selesai, kuota_total, sisa_kuota FROM sesi_workshop WHERE id_sesi=? FOR UPDATE")) {
                ps.setString(1, s.idSesi());
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) return false;
                    mulai = s.jamMulai() != null ? s.jamMulai() : rs.getTime("jam_mulai").toLocalTime();
                    selesai = s.jamSelesai() != null ? s.jamSelesai() : rs.getTime("jam_selesai").toLocalTime();
                    kuotaLama = rs.getInt("kuota_total");
                    sisaLama = rs.getInt("sisa_kuota");
                }
            }
            validasiJam(mulai, selesai);
            int sisaBaru = sisaLama + (s.kuotaTotal() - kuotaLama);
            if (sisaBaru < 0) return false;
            if (bentrok(c, s.idSesi(), s.sumber(), s.jadwal(), mulai, selesai)) {
                throw new SQLException("Jadwal bentrok dengan sesi lain dari pemateri yang sama.");
            }
            String sql = "UPDATE sesi_workshop SET judul_sesi=?, sumber_sesi=?, jadwal=?, harga_dasar=?, "
                    + "kuota_total=?, sisa_kuota=?, jam_mulai=?, jam_selesai=? WHERE id_sesi=?";
            try (PreparedStatement ps = c.prepareStatement(sql)) {
                ps.setString(1, s.judul());
                ps.setString(2, s.sumber());
                ps.setDate(3, s.jadwal());
                ps.setDouble(4, s.hargaDasar());
                ps.setInt(5, s.kuotaTotal());
                ps.setInt(6, sisaBaru);
                ps.setTime(7, Time.valueOf(mulai));
                ps.setTime(8, Time.valueOf(selesai));
                ps.setString(9, s.idSesi());
                ps.executeUpdate();
            }
            if (s.kuotaTotal() != kuotaLama) {
                catat(c, "UBAH_KUOTA", s.idSesi(), "Kuota " + kuotaLama + " menjadi " + s.kuotaTotal());
            }
            c.commit();
            return true;
        }
    }

    public void hapus(String idSesi) throws SQLException {
        new AuthService().wajibRole(RoleUser.ADMIN);
        try (Connection c = KoneksiDB.getKoneksi()) {
            c.setAutoCommit(false);
            kunci(c, idSesi);
            try (PreparedStatement ps = c.prepareStatement("SELECT COUNT(*) FROM pendaftaran WHERE id_sesi=?")) {
                ps.setString(1, idSesi);
                try (ResultSet rs = ps.executeQuery()) {
                    rs.next();
                    if (rs.getInt(1) > 0) {
                        throw new SQLException("Sesi sudah punya pendaftaran, tidak bisa dihapus. Arsipkan saja.");
                    }
                }
            }
            try (PreparedStatement ps = c.prepareStatement("DELETE FROM sesi_workshop WHERE id_sesi=?")) {
                ps.setString(1, idSesi);
                ps.executeUpdate();
            }
            c.commit();
        }
    }

    public void arsipkan(String idSesi) throws SQLException {
        new AuthService().wajibRole(RoleUser.ADMIN);
        try (Connection c = KoneksiDB.getKoneksi()) {
            c.setAutoCommit(false);
            kunci(c, idSesi);
            try (PreparedStatement ps = c.prepareStatement(
                    "UPDATE sesi_workshop SET status_sesi='ARSIP' WHERE id_sesi=?")) {
                ps.setString(1, idSesi);
                ps.executeUpdate();
            }
            catat(c, "ARSIP_SESI", idSesi, "Sesi diarsipkan");
            c.commit();
        }
    }

    public boolean adaBentrok(SesiWorkshop s) throws SQLException {
        LocalTime mulai = s.jamMulai() != null ? s.jamMulai() : MULAI_BAWAAN;
        LocalTime selesai = s.jamSelesai() != null ? s.jamSelesai() : SELESAI_BAWAAN;
        try (Connection c = KoneksiDB.getKoneksi()) {
            return bentrok(c, s.idSesi() != null ? s.idSesi() : "", s.sumber(), s.jadwal(), mulai, selesai);
        }
    }

    public List<SesiWorkshop> cari(String kataKunci) throws SQLException {
        String pola = "%" + (kataKunci == null ? "" : kataKunci.trim()) + "%";
        return ambil("SELECT * FROM sesi_workshop WHERE id_sesi LIKE ? OR judul_sesi LIKE ? "
                + "OR sumber_sesi LIKE ? OR CAST(jadwal AS CHAR) LIKE ? ORDER BY id_sesi", pola, pola, pola, pola);
    }

    private List<SesiWorkshop> ambil(String sql, String... parameter) throws SQLException {
        List<SesiWorkshop> daftar = new ArrayList<>();
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < parameter.length; i++) {
                ps.setString(i + 1, parameter[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new SesiWorkshop(rs.getString("id_sesi"), rs.getString("judul_sesi"),
                            rs.getString("sumber_sesi"), rs.getDate("jadwal"), rs.getDouble("harga_dasar"),
                            rs.getInt("kuota_total"), rs.getInt("sisa_kuota"),
                            rs.getTime("jam_mulai").toLocalTime(), rs.getTime("jam_selesai").toLocalTime(),
                            StatusSesi.valueOf(rs.getString("status_sesi"))));
                }
            }
        }
        return daftar;
    }

    private void validasiJam(LocalTime mulai, LocalTime selesai) throws SQLException {
        if (!selesai.isAfter(mulai)) {
            throw new SQLException("Jam selesai harus setelah jam mulai.");
        }
    }

    private boolean bentrok(Connection c, String kecualiId, String sumber, Date jadwal,
            LocalTime mulai, LocalTime selesai) throws SQLException {
        if (sumber == null || sumber.isBlank()) return false;
        String sql = "SELECT 1 FROM sesi_workshop WHERE status_sesi='AKTIF' AND id_sesi<>? AND sumber_sesi=? "
                + "AND jadwal=? AND jam_mulai < ? AND jam_selesai > ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kecualiId);
            ps.setString(2, sumber);
            ps.setDate(3, jadwal);
            ps.setTime(4, Time.valueOf(selesai));
            ps.setTime(5, Time.valueOf(mulai));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    private void kunci(Connection c, String idSesi) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT id_sesi FROM sesi_workshop WHERE id_sesi=? FOR UPDATE")) {
            ps.setString(1, idSesi);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("Kode sesi tidak ditemukan.");
            }
        }
    }

    private void catat(Connection c, String aksi, String idSesi, String keterangan) throws SQLException {
        Integer idUser = UserSession.sudahLogin() ? UserSession.user().idUser() : null;
        new AuditLogDAO().catat(c, new AuditLog(0, idUser, aksi, "sesi_workshop", idSesi, keterangan, null));
    }
}
