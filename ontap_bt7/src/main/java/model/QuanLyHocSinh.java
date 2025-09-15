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
// Lop main
public class QuanLyHocSinh {
    public static void main(String[] args) {
        Scanner sc115 = new Scanner(System.in);
        ArrayList<HSHocSinh> ds115 = new ArrayList<>();

        System.out.print("Nhap so hoc sinh: ");
        int n = sc115.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thong tin hoc sinh thu " + (i + 1) + ":");
            HSHocSinh hs = new HSHocSinh();
            hs.nhap(sc115);
            ds115.add(hs);
        }

        // 1. Hien thi tat ca hoc sinh sinh nam 1985 va que Thai Nguyen
        System.out.println("\nHoc sinh sinh nam 1985 va que Thai Nguyen:");
        for (HSHocSinh hs : ds115) {
            if (hs.getNgaySinh().contains("1985") && hs.getQueQuan().equalsIgnoreCase("Thai Nguyen")) {
                hs.hienThi();
            }
        }

        // 2. Hien thi tat ca hoc sinh lop 10A1
        System.out.println("\nHoc sinh lop 10A1:");
        for (HSHocSinh hs : ds115) {
            if (hs.getLop().equalsIgnoreCase("10A1")) {
                hs.hienThi();
            }
        }

        sc115.close();
    }
}
