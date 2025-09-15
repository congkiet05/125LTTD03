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
public class QuanLyCBGV {
    public static void main(String[] args) {
        Scanner sc115 = new Scanner(System.in);
        ArrayList<CBGV> ds115 = new ArrayList<>();

        System.out.print("Nhap so luong can bo giao vien: ");
        int n = sc115.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thong tin CBGV thu " + (i + 1) + ":");
            CBGV gv = new CBGV();
            gv.nhap(sc115);
            ds115.add(gv);
        }

        System.out.println("\n=== Danh sach CBGV ===");
        for (CBGV gv : ds115) {
            gv.hienThi();
        }

        System.out.println("\n=== Danh sach CBGV co luong thuc linh >= 8,000,000 ===");
        for (CBGV gv : ds115) {
            if (gv.tinhLuongThucLinh() >= 8000000) {
                gv.hienThi();
            }
        }

        sc115.close();
    }
}
