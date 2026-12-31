/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.service;

/**
 *
 * @author ASUS
 */
import com.mycompany.eventworkshopapp.dao.UserDAO;
import com.mycompany.eventworkshopapp.model.RoleUser;
import com.mycompany.eventworkshopapp.model.User;
import com.mycompany.eventworkshopapp.model.UserSession;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.Properties;
import org.mindrot.jbcrypt.BCrypt;

public class AuthService {
    public User login(String username, char[] password) throws SQLException {
        User user = new UserDAO().cariByUsername(username);
        if (user == null || !BCrypt.checkpw(new String(password), user.passwordHash())) {
            throw new SQLException("Username atau password salah.");
        }
        if (!user.aktif()) {
            throw new SQLException("Akun sudah tidak aktif.");
        }
        UserSession.mulai(user);
        return user;
    }

    public void logout() {
        UserSession.akhiri();
    }

    public void wajibRole(RoleUser... diizinkan) throws SQLException {
        if (!keamananAktif()) {
            return;
        }
        if (!UserSession.sudahLogin()) {
            throw new SQLException("Silakan login terlebih dahulu.");
        }
        for (RoleUser role : diizinkan) {
            if (UserSession.user().role() == role) {
                return;
            }
        }
        throw new SQLException("Anda tidak punya hak akses untuk aksi ini.");
    }

    private boolean keamananAktif() throws SQLException {
        Path file = Path.of("db.properties");
        if (!Files.exists(file)) {
            return false;
        }
        Properties p = new Properties();
        try (InputStream in = Files.newInputStream(file)) {
            p.load(in);
        } catch (IOException e) {
            throw new SQLException("Gagal membaca db.properties: " + e.getMessage());
        }
        return p.getProperty("keamanan.aktif", "false").equalsIgnoreCase("true");
    }
}
