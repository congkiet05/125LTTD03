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
        KhachSan ks115 = new KhachSan();
        Scanner sc115 = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap khach tro moi");
            System.out.println("2. Hien thi tat ca khach tro");
            System.out.println("3. Xoa khach tro theo CMND");
            System.out.println("4. Tinh tien tra phong theo CMND");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc115.nextLine());

            switch (chon) {
                case 1:
                    ks115.nhapKhachTro();
                    break;
                case 2:
                    ks115.hienThiTatCa();
                    break;
                case 3:
                    System.out.print("Nhap CMND khach muon xoa: ");
                    String cmndXoa = sc115.nextLine();
                    ks115.xoaKhachTro(cmndXoa);
                    break;
                case 4:
                    System.out.print("Nhap CMND khach muon tinh tien: ");
                    String cmndTinh = sc115.nextLine();
                    ks115.tinhTien(cmndTinh);
                    break;
                case 0:
                    System.out.println("Tam biet!");
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
