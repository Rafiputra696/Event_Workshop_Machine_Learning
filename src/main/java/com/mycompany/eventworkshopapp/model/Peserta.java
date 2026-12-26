/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.model;

/**
 *
 * @author ASUS
 */
public class Peserta {
    private int idPeserta;
    private String namaPeserta;
    private String kontak;
    private String tipePeserta = "Umum";
    

    public Peserta(){
    }
    
    public Peserta(int idPeserta, String namaPeserta, String kontak){
        this.idPeserta = idPeserta;
        this.namaPeserta = namaPeserta;
        this.kontak = kontak;
    }
    public int getIdPeserta(){return idPeserta;}
    public void setIdPeserta(int idPeserta) {this.idPeserta = idPeserta; }
    
    public String getNamaPeserta() { return namaPeserta; }
    public void setNamaPeserta(String namaPeserta) { this.namaPeserta = namaPeserta; }

    public String getKontak() { return kontak; }
    public void setKontak(String kontak) { this.kontak = kontak; }

    public String getTipePeserta() { return tipePeserta; }
    public void setTipePeserta(String tipePeserta) { this.tipePeserta = tipePeserta; }

    public double hitungBiaya(double hargaDasar) { return hargaDasar; }

}
