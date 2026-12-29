/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.eventworkshopapp.model;

/**
 *
 * @author ASUS
 */
public final class UserSession {
     private static User user;

    private UserSession() { }

    public static void mulai(User u) { user = u; }

    public static void akhiri() { user = null; }

    public static User user() { return user; }

    public static boolean sudahLogin() { return user != null; }
}
