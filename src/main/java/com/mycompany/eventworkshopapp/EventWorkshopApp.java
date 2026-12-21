/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eventworkshopapp;

import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.eventworkshopapp.ui.FormUtama;

/**
 *
 * @author lenovo
 */
public class EventWorkshopApp {

    public static void main(String[] args) {
        FlatLightLaf.setup();

        java.awt.EventQueue.invokeLater(() -> {
            FormUtama utama = new FormUtama();
            utama.setLocationRelativeTo(null);
            utama.setVisible(true);
        });
    }
}