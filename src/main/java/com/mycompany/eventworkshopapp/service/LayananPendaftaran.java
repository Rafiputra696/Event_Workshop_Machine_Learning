/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.service;

import com.mycompany.eventworkshopapp.model.Peserta;
import java.math.BigDecimal;
import java.math.RoundingMode;


/**
 *
 * @author ASUS
 */
public class LayananPendaftaran { 
    public double hitungTagihan(Peserta p, double hargaDasar) {
        return hitungTagihan(p, hargaDasar, 1);
    }

    public double hitungTagihan(Peserta p, double hargaDasar, int jumlahTiket) {
        return hitungTagihan(p, hargaDasar, jumlahTiket, 0);
    }

    public double hitungTagihan(Peserta p, double hargaDasar, int jumlahTiket, double diskonVoucher) {
        if (p == null) {
            throw new IllegalArgumentException("peserta tidak boleh kosong");
        }
        if (hargaDasar < 0) {
            throw new IllegalArgumentException("harga dasar tidak boleh negatif");
        }
        if (jumlahTiket < 1) {
            throw new IllegalArgumentException("jumlah tiket minimal 1");
        }
        if (diskonVoucher < 0 || diskonVoucher > 100) {
            throw new IllegalArgumentException("diskon voucher harus 0 sampai 100 persen");
        }
        double total = p.hitungBiaya(hargaDasar) * jumlahTiket;
        return total - (total * diskonVoucher / 100);
    }

    public BigDecimal hitungTagihan(Peserta p, BigDecimal hargaDasar, int jumlahTiket, BigDecimal diskonPersen) {
        if (p == null) {
            throw new IllegalArgumentException("peserta tidak boleh kosong");
        }
        if (hargaDasar == null || hargaDasar.signum() < 0) {
            throw new IllegalArgumentException("harga dasar tidak valid");
        }
        if (jumlahTiket < 1) {
            throw new IllegalArgumentException("jumlah tiket minimal 1");
        }
        BigDecimal seratus = BigDecimal.valueOf(100);
        if (diskonPersen == null || diskonPersen.signum() < 0 || diskonPersen.compareTo(seratus) > 0) {
            throw new IllegalArgumentException("diskon voucher harus 0 sampai 100 persen");
        }
        BigDecimal pengali = BigDecimal.valueOf(p.hitungBiaya(1.0));
        BigDecimal total = hargaDasar.multiply(pengali).multiply(BigDecimal.valueOf(jumlahTiket));
        return total.multiply(seratus.subtract(diskonPersen)).divide(seratus, 2, RoundingMode.HALF_UP);
    }
}
