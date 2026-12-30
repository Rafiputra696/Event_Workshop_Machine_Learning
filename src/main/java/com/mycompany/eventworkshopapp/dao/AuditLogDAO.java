/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.dao;

/**
 *
 * @author ASUS
 */
import com.mycompany.eventworkshopapp.model.AuditLog;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;

public class AuditLogDAO {
    public void catat(Connection c, AuditLog log) throws SQLException {
        String sql = "INSERT INTO audit_log (id_user, aksi, entitas, id_referensi, keterangan) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            if (log.idUser() == null) {
                ps.setNull(1, Types.INTEGER);
            } else {
                ps.setInt(1, log.idUser());
            }
            ps.setString(2, log.aksi());
            ps.setString(3, log.entitas());
            ps.setString(4, log.idReferensi());
            ps.setString(5, log.keterangan());
            ps.executeUpdate();
        }
    }
}
