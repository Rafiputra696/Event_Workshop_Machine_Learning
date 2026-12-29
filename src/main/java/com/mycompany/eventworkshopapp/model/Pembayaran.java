/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.model;

/**
 *
 * @author ASUS
 */
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Pembayaran(int idPembayaran, int idPendaftaran, MetodeBayar metode,
        BigDecimal nominalBayar, BigDecimal kembalian, LocalDateTime tanggalBayar,
        Integer diterimaOleh) {
    
}
