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

// Lop SinhVien
class SinhVien {
    private String hoTen;
    private String msv;
    private String ngaySinh;
    private String lop;

    public void nhap(Scanner sc) {
        sc.nextLine(); // bo \n
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap ma sinh vien: ");
        msv = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/mm/yyyy): ");
        ngaySinh = sc.nextLine();
        System.out.print("Nhap lop: ");
        lop = sc.nextLine();
    }

    public void hienThi() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Ma SV: " + msv);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("Lop: " + lop);
    }

    public String getHoTen() {
        return hoTen;
    }
}

// Lop TheMuon
