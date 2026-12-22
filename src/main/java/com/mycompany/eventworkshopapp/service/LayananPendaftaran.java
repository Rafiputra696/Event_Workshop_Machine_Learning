/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.service;
import com.mycompany.eventworkshopapp.model.Peserta;

/**
 *
 * @author ASUS
 */
public class LayananPendaftaran {
    
//    tiket standar
    public double hitungTagihan(Peserta p, double hargaDasar){
        return hitungTagihan(p, hargaDasar, 1);
    }
    
//    pemesanan kolektif
    public double hitungTagihan(Peserta p, double hargaDasar, int jumlahTiket){
        return hitungTagihan(p, hargaDasar, jumlahTiket, 0);
    }
    
//    dengan voucer (diskonVoucer dalam persen, 0 sampai 100)
    public double hitungTagihan(Peserta p, double hargaDasar, int jumlahTiket, double diskonVoucher){
        if(p == null){
            throw new IllegalArgumentException("peserta tidak boleh kosong");
        }
        if (hargaDasar < 0 ){
            throw new IllegalArgumentException("harga dasar tidak boleh negatif");
        }
        if(jumlahTiket < 1){
            throw new IllegalArgumentException("jumlah tiket minimal 1");
        }
        if(diskonVoucher < 0 || diskonVoucher > 100){
            throw new IllegalArgumentException("diskon voucher harus 0 sampai 100 persen");
        }
        
//        dynamic binding: hitung biaya() mengikuti tipe asli umum, mahasiswa, VIP
        double total = p.hitungBiaya(hargaDasar)*jumlahTiket;
        return total - (total*diskonVoucher / 100);
    }
}
