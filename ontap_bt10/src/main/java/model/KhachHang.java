/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ThankPad
 */
import java.util.ArrayList;
import java.util.Scanner;

// Lop KhachHang
class KhachHang {
    private String hoTenChuHo;
    private String soNha;
    private String maCongTo;

    public void nhap(Scanner sc) {
        sc.nextLine(); // bo \n
        System.out.print("Nhap ho ten chu ho: ");
        hoTenChuHo = sc.nextLine();
        System.out.print("Nhap so nha: ");
        soNha = sc.nextLine();
        System.out.print("Nhap ma cong to: ");
        maCongTo = sc.nextLine();
    }

    public void hienThi() {
        System.out.println("Ho ten chu ho: " + hoTenChuHo);
        System.out.println("So nha: " + soNha);
        System.out.println("Ma cong to: " + maCongTo);
    }
}

