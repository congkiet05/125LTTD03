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
        TuyenSinh ql115 = new TuyenSinh();
        Scanner sc115 = new Scanner(System.in);
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap thi sinh moi");
            System.out.println("2. Hien thi tat ca thi sinh");
            System.out.println("3. Tim kiem theo so bao danh");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");
            int chon = Integer.parseInt(sc115.nextLine());

            switch (chon) {
                case 1:
                    ql115.nhapThiSinh();
                    break;
                case 2:
                    ql115.hienThiTatCa();
                    break;
                case 3:
                    System.out.print("Nhap so bao danh can tim: ");
                    String sbd = sc115.nextLine();
                    ql115.timKiemTheoSBD(sbd);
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
