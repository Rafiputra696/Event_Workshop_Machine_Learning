/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.eventworkshopapp;

import com.formdev.flatlaf.FlatLightLaf;
import com.mycompany.eventworkshopapp.ui.FormUtama;
import com.mycompany.eventworkshopapp.ui.UiTheme;
import javax.swing.JFrame;

/**
 *
 * @author lenovo
 */
public class EventWorkshopApp {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        UiTheme.install();

        java.awt.EventQueue.invokeLater(() -> {
            FormUtama utama = new FormUtama();
            utama.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            utama.setLocationRelativeTo(null);
            utama.setVisible(true);
        });
    }
}