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
import com.mycompany.eventworkshopapp.model.Mahasiswa;
import com.mycompany.eventworkshopapp.model.Pendaftaran;
import com.mycompany.eventworkshopapp.model.Peserta;
import com.mycompany.eventworkshopapp.model.StatusPendaftaran;
import com.mycompany.eventworkshopapp.model.Vip;
import com.mycompany.eventworkshopapp.service.KuotaHabisException;
import com.mycompany.eventworkshopapp.service.LayananPendaftaran;
import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PendaftaranDAO {
    public void daftar(String peserta, String idSesi, int jumlah) throws SQLException, KuotaHabisException {
        try (Connection c = KoneksiDB.getKoneksi()) {
            c.setAutoCommit(false); 
            Peserta p = cariPeserta(c, peserta);
            double harga;
            try (PreparedStatement ps = c.prepareStatement(
                    "SELECT harga_dasar, sisa_kuota FROM sesi_workshop WHERE id_sesi=? FOR UPDATE")) {
                ps.setString(1, idSesi);
                try (ResultSet rs = ps.executeQuery()) {
                    if (!rs.next()) throw new SQLException("Kode sesi tidak ditemukan.");
                    if (rs.getInt("sisa_kuota") < jumlah) {
                        throw new KuotaHabisException("Sisa kuota hanya " + rs.getInt("sisa_kuota"));
                    }
                    harga = rs.getDouble("harga_dasar");
                }
            }
            try (PreparedStatement ps = c.prepareStatement(
                    "INSERT INTO pendaftaran (id_sesi, id_peserta, jumlah_tiket, total_tagihan) VALUES (?, ?, ?, ?)")) {
                ps.setString(1, idSesi);
                ps.setInt(2, p.getIdPeserta());
                ps.setInt(3, jumlah);
                ps.setDouble(4, new LayananPendaftaran().hitungTagihan(p, harga, jumlah));
                ps.executeUpdate();
            }
            try (PreparedStatement ps = c.prepareStatement(
                    "UPDATE sesi_workshop SET sisa_kuota = sisa_kuota - ? WHERE id_sesi=?")) {
                ps.setInt(1, jumlah);
                ps.setString(2, idSesi);
                ps.executeUpdate();
            }
            c.commit();
        }
    }

        private Peserta cariPeserta(Connection c, String kunci) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(
                "SELECT * FROM peserta WHERE nama_peserta=? OR CAST(id_peserta AS CHAR)=?")) {
            ps.setString(1, kunci);
            ps.setString(2, kunci);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new SQLException("Peserta belum terdaftar.");
                int id = rs.getInt("id_peserta");
                String nama = rs.getString("nama_peserta");
                String kontak = rs.getString("kontak");
                Peserta p = switch (rs.getString("tipe_peserta")) {
                    case "Mahasiswa" -> new Mahasiswa(id, nama, kontak);
                    case "VIP" -> new Vip(id, nama, kontak);
                    default -> new Peserta(id, nama, kontak);
                };
                if (rs.next()) throw new SQLException("Nama ini lebih dari satu, ketik ID pesertanya.");
                return p;
            }
        }
    }

    public void batal(int id) throws SQLException {
        String sql = "UPDATE pendaftaran d JOIN sesi_workshop s ON s.id_sesi = d.id_sesi "
                + "SET d.status='BATAL', s.sisa_kuota = s.sisa_kuota + d.jumlah_tiket "
                + "WHERE d.id_pendaftaran=? AND d.status='MENUNGGU_BAYAR'";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) throw new SQLException("Hanya yang MENUNGGU_BAYAR bisa dibatalkan.");
        }
    }

    public List<Object[]> ambilSemua() throws SQLException {
        List<Object[]> daftar = new ArrayList<>();
        String sql = "SELECT d.id_pendaftaran, p.nama_peserta, d.id_sesi, d.jumlah_tiket, d.total_tagihan, d.status "
                + "FROM pendaftaran d JOIN peserta p ON p.id_peserta = d.id_peserta ORDER BY d.id_pendaftaran";
        try (Connection c = KoneksiDB.getKoneksi();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3),
                    rs.getInt(4), rs.getBigDecimal(5), rs.getString(6)});
            }
        }
        return daftar;
    }

    public int batalkanYangKadaluarsa() throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 2)");
    }

    public int daftar(int idPeserta, String idSesi, int jumlah, BigDecimal diskonPersen)
            throws SQLException, KuotaHabisException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 2)");
    }

    public Pendaftaran cari(int idPendaftaran) throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 2)");
    }

    public List<Object[]> ambilByStatus(StatusPendaftaran status) throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 3)");
    }

    public List<Object[]> ambilPesertaPerSesi(String idSesi) throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 3)");
    }
}