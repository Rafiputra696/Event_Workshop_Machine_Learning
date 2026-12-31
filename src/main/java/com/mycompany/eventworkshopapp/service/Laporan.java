/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.service;

/**
 *
 * @author ASUS
 */
import com.mycompany.eventworkshopapp.database.KoneksiDB;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public class Laporan {
    public static void tampil(String namaFile, Map<String, Object> parameter) throws Exception {
        try (InputStream file = Laporan.class.getResourceAsStream("/laporan/" + namaFile);
             Connection conn = KoneksiDB.getKoneksi()) {
            if (file == null) {
                throw new Exception("File laporan tidak ditemukan: " + namaFile);
            }
            JasperPrint hasil = JasperFillManager.fillReport(file, parameter, conn);
            JasperViewer.viewReport(hasil, false);
        }
    }

    public static void main(String[] args) throws Exception {
        tampil("laporan_pemasukan.jasper", new HashMap<>());
    }
}
