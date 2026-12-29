/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.model;

/**
 *
 * @author ASUS
 */
import java.time.LocalDateTime;

public record AuditLog(int idLog, Integer idUser, String aksi, String entitas,
        String idReferensi, String keterangan, LocalDateTime waktu) {
    
}
