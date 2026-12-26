/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.model;

/**
 *
 * @author ASUS
 */
public class Vip extends Peserta {
    public Vip(int id, String nama, String kontak) {
        super(id, nama, kontak);
        setTipePeserta("VIP");
    }

    @Override
    public double hitungBiaya(double hargaDasar) {
        return hargaDasar * 1.5;
    }
}
