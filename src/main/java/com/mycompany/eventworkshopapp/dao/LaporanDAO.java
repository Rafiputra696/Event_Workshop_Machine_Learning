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
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LaporanDAO {
    public List<Object[]> rekapPemasukanPerMetode() throws SQLException {
        return ambil("SELECT b.metode_bayar, COUNT(*), SUM(d.total_tagihan) FROM pembayaran b "
                + "JOIN pendaftaran d ON d.id_pendaftaran = b.id_pendaftaran "
                + "GROUP BY b.metode_bayar ORDER BY b.metode_bayar");
    }

    public List<Object[]> rekapOkupansiSesi() throws SQLException {
        new PendaftaranDAO().batalkanYangKadaluarsa();
        return ambil("SELECT id_sesi, judul_sesi, kuota_total, kuota_total - sisa_kuota, sisa_kuota, "
                + "ROUND((kuota_total - sisa_kuota) * 100 / NULLIF(kuota_total, 0), 1) "
                + "FROM sesi_workshop ORDER BY id_sesi");
    }

    public List<Object[]> rekapPembatalan() throws SQLException {
        new PendaftaranDAO().batalkanYangKadaluarsa();
        return ambil("SELECT COALESCE(alasan_batal, 'TIDAK TERCATAT') AS alasan, COUNT(*), SUM(jumlah_tiket) "
                + "FROM pendaftaran WHERE status='BATAL' GROUP BY alasan ORDER BY alasan");
    }

    private List<Object[]> ambil(String sql) throws SQLException {
        List<Object[]> daftar = new ArrayList<>();
        try (Connection c = KoneksiDB.getKoneksi();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            int kolom = rs.getMetaData().getColumnCount();
            while (rs.next()) {
                Object[] baris = new Object[kolom];
                for (int i = 0; i < kolom; i++) baris[i] = rs.getObject(i + 1);
                daftar.add(baris);
            }
        }
        return daftar;
    }
}
