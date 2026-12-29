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
import java.math.BigDecimal;
import java.sql.*;
import java.util.List;

public class PembayaranDAO {
    public Object[] cari(int id) throws SQLException {
        try (Connection c = KoneksiDB.getKoneksi()) {
            return ambil(c, id, "");
        }
    }

    public BigDecimal bayar(int id, String metode, BigDecimal nominal) throws SQLException {
        try (Connection c = KoneksiDB.getKoneksi()) {
            c.setAutoCommit(false);
            Object[] data = ambil(c, id, " FOR UPDATE");
            BigDecimal total = (BigDecimal) data[0];
            if (!"MENUNGGU_BAYAR".equals(data[1])) {
                throw new SQLException("Tidak bisa dibayar, status: " + data[1]);
            }
            if (nominal.compareTo(total) < 0) {
                throw new SQLException("Nominal kurang dari tagihan.");
            }
            if (!"Tunai".equals(metode) && nominal.compareTo(total) != 0) {
                throw new SQLException(metode + " harus pas sesuai tagihan.");
            }
            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO pembayaran (id_pendaftaran, metode_bayar, nominal_bayar) VALUES (?, ?, ?)")) {
                ps.setInt(1, id);
                ps.setString(2, metode);
                ps.setBigDecimal(3, nominal);
                ps.executeUpdate();
            }
            try (PreparedStatement ps = c.prepareStatement(
                    "UPDATE pendaftaran SET status='LUNAS' WHERE id_pendaftaran=?")) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
            c.commit();
            return nominal.subtract(total);
        }
    }
    
    private Object[] ambil(Connection c, int id, String kunci) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT total_tagihan, status FROM pendaftaran WHERE id_pendaftaran=?" + kunci)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("ID pendaftaran tidak ditemukan.");
                return new Object[]{rs.getBigDecimal(1), rs.getString(2)};
            }
        }
    }

    public List<Object[]> ambilRiwayat() throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 3)");
    }
}
