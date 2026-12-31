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
import com.mycompany.eventworkshopapp.model.Peserta;
import com.mycompany.eventworkshopapp.model.RoleUser;
import com.mycompany.eventworkshopapp.service.AuthService;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PesertaDAO {
    public void tambah(Peserta p) throws SQLException {
        new AuthService().wajibRole(RoleUser.ADMIN);
        String sql = "INSERT INTO peserta (nama_peserta, kontak, tipe_peserta) VALUES (?, ?, ?)";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNamaPeserta());
            ps.setString(2, p.getKontak());
            ps.setString(3, p.getTipePeserta());
            ps.executeUpdate();
        }
    }

    public List<Peserta> ambilSemua() throws SQLException {
        return cari("");
    }

    public void ubah(Peserta p) throws SQLException {
        new AuthService().wajibRole(RoleUser.ADMIN);
        String sql = "UPDATE peserta SET nama_peserta=?, kontak=?, tipe_peserta=? WHERE id_peserta=?";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, p.getNamaPeserta());
            ps.setString(2, p.getKontak());
            ps.setString(3, p.getTipePeserta());
            ps.setInt(4, p.getIdPeserta());
            ps.executeUpdate();
        }
    }

    public void hapus(int id) throws SQLException {
        new AuthService().wajibRole(RoleUser.ADMIN);
        String sql = "DELETE FROM peserta WHERE id_peserta=?";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Peserta> cari(String kataKunci) throws SQLException {
        List<Peserta> daftar = new ArrayList<>();
        String sql = "SELECT * FROM peserta WHERE nama_peserta LIKE ? OR kontak LIKE ? OR tipe_peserta LIKE ? "
                + "ORDER BY id_peserta";
        String pola = "%" + (kataKunci == null ? "" : kataKunci.trim()) + "%";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, pola);
            ps.setString(2, pola);
            ps.setString(3, pola);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Peserta p = new Peserta(rs.getInt("id_peserta"),
                            rs.getString("nama_peserta"), rs.getString("kontak"));
                    p.setTipePeserta(rs.getString("tipe_peserta"));
                    daftar.add(p);
                }
            }
        }
        return daftar;
    }
}
