/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.model;

/**
 *
 * @author ASUS
 */
public enum MetodeBayar {
    TUNAI("Tunai"), TRANSFER("Transfer"), QRIS("QRIS");

    private final String label; 

    MetodeBayar(String label) { this.label = label; }

    public String label() { return label; }

    public static MetodeBayar dari(String nilai) {
        for (MetodeBayar x : values()) {
            if (x.label.equalsIgnoreCase(nilai)) return x;
        }
        throw new IllegalArgumentException("Nilai MetodeBayar tidak dikenal: " + nilai);
    }
}
