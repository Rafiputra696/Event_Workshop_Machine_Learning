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
import com.mycompany.eventworkshopapp.model.UserSession;
import java.math.BigDecimal;
import java.sql.*;
import java.util.List;

public class PembayaranDAO {
    public Object[] cari(int id) throws SQLException {
        new PendaftaranDAO().batalkanYangKadaluarsa();
        try (Connection c = KoneksiDB.getKoneksi()) {
            return ambil(c, id, "");
        }
    }

    public BigDecimal bayar(int id, String metode, BigDecimal nominal) throws SQLException {
        new PendaftaranDAO().batalkanYangKadaluarsa();
        try (Connection c = KoneksiDB.getKoneksi()) {
            c.setAutoCommit(false);
            kunciSesi(c, id);
            Object[] data = ambil(c, id, " FOR UPDATE");
            BigDecimal total = (BigDecimal) data[0];
            if (!"MENUNGGU_BAYAR".equals(data[1])) {
                throw new SQLException("Tidak bisa dibayar, status: " + data[1]);
            }
            if (!(Boolean) data[2]) {
                throw new SQLException("Batas waktu pembayaran sudah lewat.");
            }
            if (nominal.compareTo(total) < 0) {
                throw new SQLException("Nominal kurang dari tagihan.");
            }
            if (!"Tunai".equals(metode) && nominal.compareTo(total) != 0) {
                throw new SQLException(metode + " harus pas sesuai tagihan.");
            }
            BigDecimal kembalian = nominal.subtract(total);
            Integer idUser = UserSession.sudahLogin() ? UserSession.user().idUser() : null;
            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO pembayaran (id_pendaftaran, metode_bayar, nominal_bayar, kembalian, diterima_oleh) "
                    + "VALUES (?, ?, ?, ?, ?)")) {
                ps.setInt(1, id);
                ps.setString(2, metode);
                ps.setBigDecimal(3, nominal);
                ps.setBigDecimal(4, kembalian);
                if (idUser == null) {
                    ps.setNull(5, Types.INTEGER);
                } else {
                    ps.setInt(5, idUser);
                }
                ps.executeUpdate();
            }
            try (PreparedStatement ps = c.prepareStatement(
                    "UPDATE pendaftaran SET status='LUNAS' WHERE id_pendaftaran=?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
            new AuditLogDAO().catat(c, new AuditLog(0, idUser, "BAYAR_LUNAS", "pendaftaran",
                    String.valueOf(id), "Dibayar " + metode, null));
            c.commit();
            return kembalian;
        }
    }

    public List<Object[]> ambilRiwayat() throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 3)");
    }

    private void kunciSesi(Connection c, int id) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT id_sesi FROM pendaftaran WHERE id_pendaftaran=?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("ID pendaftaran tidak ditemukan.");
                try (PreparedStatement kunci = c.prepareStatement(
                        "SELECT id_sesi FROM sesi_workshop WHERE id_sesi=? FOR UPDATE")) {
                    kunci.setString(1, rs.getString(1));
                    kunci.executeQuery().close();
                }
            }
        }
    }

    private Object[] ambil(Connection c, int id, String kunci) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT total_tagihan, status, NOW() <= batas_bayar FROM pendaftaran WHERE id_pendaftaran=?" + kunci)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("ID pendaftaran tidak ditemukan.");
                return new Object[]{rs.getBigDecimal(1), rs.getString(2), rs.getBoolean(3)};
            }
        }
    }
}
