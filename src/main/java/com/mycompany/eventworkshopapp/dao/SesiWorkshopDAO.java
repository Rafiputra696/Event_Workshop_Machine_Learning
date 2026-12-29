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
import com.mycompany.eventworkshopapp.model.SesiWorkshop;
import com.mycompany.eventworkshopapp.model.StatusSesi;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SesiWorkshopDAO {
    public void tambah(SesiWorkshop s) throws SQLException {
        String kode = "SELECT COALESCE(MAX(CAST(SUBSTRING(id_sesi, 3) AS UNSIGNED)), 0) + 1 FROM sesi_workshop";
        String sql = "INSERT INTO sesi_workshop (id_sesi, judul_sesi, sumber_sesi, jadwal, harga_dasar, kuota_total, sisa_kuota) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection c = KoneksiDB.getKoneksi();
             PreparedStatement pk = c.prepareStatement(kode);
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
            ps.executeUpdate();
        }
    }

    public List<SesiWorkshop> ambilSemua() throws SQLException {
        List<SesiWorkshop> daftar = new ArrayList<>();
        try (Connection c = KoneksiDB.getKoneksi();
             PreparedStatement ps = c.prepareStatement("SELECT * FROM sesi_workshop ORDER BY id_sesi");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(new SesiWorkshop(rs.getString("id_sesi"), rs.getString("judul_sesi"),
                        rs.getString("sumber_sesi"), rs.getDate("jadwal"), rs.getDouble("harga_dasar"),
                        rs.getInt("kuota_total"), rs.getInt("sisa_kuota"),
                        rs.getTime("jam_mulai").toLocalTime(), rs.getTime("jam_selesai").toLocalTime(),
                        StatusSesi.valueOf(rs.getString("status_sesi"))));
            }
        }
        return daftar;
    }

    public boolean ubah(SesiWorkshop s) throws SQLException {
        String sql = "UPDATE sesi_workshop SET judul_sesi=?, sumber_sesi=?, jadwal=?, harga_dasar=?, "
                + "sisa_kuota = sisa_kuota + (? - kuota_total), kuota_total=? "
                + "WHERE id_sesi=? AND sisa_kuota + (? - kuota_total) >= 0";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.judul());
            ps.setString(2, s.sumber());
            ps.setDate(3, s.jadwal());
            ps.setDouble(4, s.hargaDasar());
            ps.setInt(5, s.kuotaTotal());
            ps.setInt(6, s.kuotaTotal());
            ps.setString(7, s.idSesi());
            ps.setInt(8, s.kuotaTotal());
            return ps.executeUpdate() > 0;
        }
    }
    
    public void hapus(String idSesi) throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 2)");
    }

    public void arsipkan(String idSesi) throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 2)");
    }

    public List<SesiWorkshop> ambilBisaDidaftar() throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 2)");
    }

    public List<SesiWorkshop> cari(String kataKunci) throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 3)");
    }

    public boolean adaBentrok(SesiWorkshop s) throws SQLException {
        throw new UnsupportedOperationException("Belum diimplementasi (Tahap 2)");
    }
}
