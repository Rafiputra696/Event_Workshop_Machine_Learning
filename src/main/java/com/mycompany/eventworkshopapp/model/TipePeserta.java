/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.model;

/**
 *
 * @author ASUS
 */
public enum TipePeserta {
    UMUM("Umum"), MAHASISWA("Mahasiswa"), VIP("VIP");

    private final String label; 

    TipePeserta(String label) { this.label = label; }

    public String label() { return label; }

    public static TipePeserta dari(String nilai) {
        for (TipePeserta x : values()) {
            if (x.label.equalsIgnoreCase(nilai)) return x;
        }
        throw new IllegalArgumentException("Nilai TipePeserta tidak dikenal: " + nilai);
    }

}
