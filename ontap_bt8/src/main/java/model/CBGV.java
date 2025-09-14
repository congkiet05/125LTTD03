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
// Lop CBGV ke thua tu Nguoi
class CBGV extends Nguoi {
    private double luongCung;
    private double thuong;
    private double phat;

    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap luong cung: ");
        luongCung = sc.nextDouble();
        System.out.print("Nhap thuong: ");
        thuong = sc.nextDouble();
        System.out.print("Nhap phat: ");
        phat = sc.nextDouble();
    }

    public double tinhLuongThucLinh() {
        return luongCung + thuong - phat;
    }

    public void hienThi() {
        super.hienThi();
        System.out.println("Luong cung: " + luongCung);
        System.out.println("Thuong: " + thuong);
        System.out.println("Phat: " + phat);
        System.out.println("Luong thuc linh: " + tinhLuongThucLinh());
        System.out.println("--------------------------");
    }
}

