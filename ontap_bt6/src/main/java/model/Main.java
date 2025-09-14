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
        KhachSan ks = new KhachSan();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap khach tro moi");
            System.out.println("2. Hien thi tat ca khach tro");
            System.out.println("3. Xoa khach tro theo CMND");
            System.out.println("4. Tinh tien tra phong theo CMND");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    ks.nhapKhachTro();
                    break;
                case 2:
                    ks.hienThiTatCa();
                    break;
                case 3:
                    System.out.print("Nhap CMND khach muon xoa: ");
                    String cmndXoa = sc.nextLine();
                    ks.xoaKhachTro(cmndXoa);
                    break;
                case 4:
                    System.out.print("Nhap CMND khach muon tinh tien: ");
                    String cmndTinh = sc.nextLine();
                    ks.tinhTien(cmndTinh);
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
