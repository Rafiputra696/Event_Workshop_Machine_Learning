/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.model;

/**
 *
 * @author ASUS
 */
import java.sql.Date;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record SesiWorkshop(String idSesi, String judul, String sumber, Date jadwal,
        double hargaDasar, int kuotaTotal, int sisaKuota,
        LocalTime jamMulai, LocalTime jamSelesai, StatusSesi statusSesi) {

    public SesiWorkshop(String idSesi, String judul, String sumber, Date jadwal,
            double hargaDasar, int kuotaTotal, int sisaKuota) {
        this(idSesi, judul, sumber, jadwal, hargaDasar, kuotaTotal, sisaKuota,
                null, null, StatusSesi.AKTIF);
    }

    public boolean isKadaluarsa() {
        return isKadaluarsa(LocalDateTime.now());
    }

    public boolean isKadaluarsa(LocalDateTime sekarang) {
        LocalTime selesai = jamSelesai != null ? jamSelesai : LocalTime.MAX;
        return sekarang.isAfter(jadwal.toLocalDate().atTime(selesai));
    }

    public boolean isBisaDidaftar() {
        return statusSesi == StatusSesi.AKTIF && sisaKuota > 0 && !isKadaluarsa();
    }
}
