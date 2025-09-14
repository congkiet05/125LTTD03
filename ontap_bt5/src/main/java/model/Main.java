/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Scanner;

/**
 *
 * @author ThankPad
 */
// Main
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        KhuPho kp = new KhuPho();
        kp.nhapDuLieu(sc);

        System.out.println("\n--- Tat ca thong tin ho dan ---");
        kp.hienThiTatCa();

        System.out.println("\n--- Ho dan co nguoi mung thuong tho (80 tuoi) ---");
        kp.hienThiThuongTho(2025);
    }
}
