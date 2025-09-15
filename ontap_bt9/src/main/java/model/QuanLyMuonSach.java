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
public class QuanLyMuonSach {

    public static void main(String[] args) {
        Scanner sc115 = new Scanner(System.in);
        ArrayList<TheMuon> ds115 = new ArrayList<>();

        System.out.print("Nhap so the muon: ");
        int n = sc115.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thong tin the muon thu " + (i + 1) + ":");
            TheMuon tm = new TheMuon();
            tm.nhap(sc115);
            ds115.add(tm);
        }

        System.out.println("\n=== Danh sach the muon ===");
        for (TheMuon tm : ds115) {
            tm.hienThi();
        }

        System.out.println("\n=== Sinh vien can tra sach dung ngay cuoi thang ===");
        for (TheMuon tm : ds115) {
            if (tm.hanTraCuoiThang()) {
                System.out.println("Sinh vien: " + tm.getSinhVien().getHoTen()
                        + " | Sach: " + tm.getSoHieuSach());
            }
        }

        sc115.close();
    }
}
