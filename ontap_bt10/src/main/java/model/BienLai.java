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
// Lop BienLai
class BienLai {
    private KhachHang khachHang;
    private int chiSoCu;
    private int chiSoMoi;

    public void nhap(Scanner sc) {
        khachHang = new KhachHang();
        khachHang.nhap(sc);
        System.out.print("Nhap chi so cu: ");
        chiSoCu = sc.nextInt();
        System.out.print("Nhap chi so moi: ");
        chiSoMoi = sc.nextInt();
    }

    public int tinhTienDien() {
        return (chiSoMoi - chiSoCu) * 750;
    }

    public void hienThi() {
        khachHang.hienThi();
        System.out.println("Chi so cu: " + chiSoCu);
        System.out.println("Chi so moi: " + chiSoMoi);
        System.out.println("So tien phai tra: " + tinhTienDien() + " VND");
        System.out.println("-------------------------");
    }
}

