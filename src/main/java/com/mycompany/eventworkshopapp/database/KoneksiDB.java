/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.database;


/**
 *
 * @author ASUS
 */
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class KoneksiDB {
    private static final String URL_BAWAAN =
            "jdbc:mysql://localhost:3306/db_event_workshop?serverTimezone=Asia/Jakarta";

    public static Connection getKoneksi() throws SQLException {
        Properties p = new Properties();
        Path file = Path.of("db.properties");
        if (Files.exists(file)) {
            try (InputStream in = Files.newInputStream(file)) {
                p.load(in);
            } catch (IOException e) {
                throw new SQLException("Gagal membaca db.properties: " + e.getMessage(), e);
            }
        }
        return DriverManager.getConnection(p.getProperty("db.url", URL_BAWAAN),
                p.getProperty("db.user", "root"), p.getProperty("db.password", ""));
    }
}
