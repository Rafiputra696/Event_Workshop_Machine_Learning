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

public record Pendaftaran(int idPendaftaran, String idSesi, int idPeserta, int jumlahTiket,
        BigDecimal totalTagihan, StatusPendaftaran status, LocalDateTime tanggalDaftar,
        LocalDateTime batasBayar, String alasanBatal, BigDecimal hargaDasarSaatDaftar,
        TipePeserta tipeSaatDaftar, BigDecimal diskonPersen, Integer idUser) {
}