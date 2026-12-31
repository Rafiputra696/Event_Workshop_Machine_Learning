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
import com.mycompany.eventworkshopapp.model.RoleUser;
import com.mycompany.eventworkshopapp.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {
        public User cariByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM users WHERE username=?";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                return new User(rs.getInt("id_user"), rs.getString("username"),
                        rs.getString("password_hash"), rs.getString("nama_lengkap"),
                        RoleUser.valueOf(rs.getString("role")), rs.getBoolean("aktif"));
            }
        }
    }

    public void tambah(User u) throws SQLException {
        String sql = "INSERT INTO users (username, password_hash, nama_lengkap, role, aktif) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = KoneksiDB.getKoneksi(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.username());
            ps.setString(2, u.passwordHash());
            ps.setString(3, u.namaLengkap());
            ps.setString(4, u.role().name());
            ps.setBoolean(5, u.aktif());
            ps.executeUpdate();
        }
    }
}
