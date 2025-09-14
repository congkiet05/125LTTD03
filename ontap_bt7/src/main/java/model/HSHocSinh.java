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
// Lop Ho so hoc sinh ke thua tu Nguoi
class HSHocSinh extends Nguoi {
    private String lop;
    private String khoaHoc;
    private String kyHoc;

    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap lop: ");
        lop = sc.nextLine();
        System.out.print("Nhap khoa hoc: ");
        khoaHoc = sc.nextLine();
        System.out.print("Nhap ky hoc: ");
        kyHoc = sc.nextLine();
    }

    public void hienThi() {
        super.hienThi();
        System.out.println("Lop: " + lop);
        System.out.println("Khoa hoc: " + khoaHoc);
        System.out.println("Ky hoc: " + kyHoc);
        System.out.println("-----------------------");
    }

    public String getLop() {
        return lop;
    }
}

