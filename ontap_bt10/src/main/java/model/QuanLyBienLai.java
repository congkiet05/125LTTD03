/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ThankPad
 */
// Lop Main
public class QuanLyBienLai {
    public static void main(String[] args) {
        Scanner sc115 = new Scanner(System.in);
        ArrayList<BienLai> ds115 = new ArrayList<>();

        System.out.print("Nhap so ho su dung dien: ");
        int n = sc115.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thong tin ho thu " + (i + 1) + ":");
            BienLai bl = new BienLai();
            bl.nhap(sc115);
            ds115.add(bl);
        }

        System.out.println("\n=== Danh sach bien lai da nhap ===");
        for (BienLai bl : ds115) {
            bl.hienThi();
        }

        sc115.close();
    }
}
