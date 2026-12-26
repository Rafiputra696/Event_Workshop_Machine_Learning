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
public record SesiWorkshop(String idSesi, String judul, String sumber, Date jadwal,
        double hargaDasar, int kuotaTotal, int sisaKuota) {
}
