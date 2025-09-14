/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ThankPad
 */
// Lop KhachSan
class KhachSan {
    private List<KhachTro> danhSach = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Nhap thong tin khach tro
    public void nhapKhachTro() {
        System.out.print("Nhap ho ten: ");
        String ten = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/mm/yyyy): ");
        String ns = sc.nextLine();
        System.out.print("Nhap so CMND: ");
        String cmnd = sc.nextLine();

        System.out.print("Nhap so ngay tro: ");
        int soNgay = Integer.parseInt(sc.nextLine());
        System.out.print("Nhap loai phong: ");
        String loai = sc.nextLine();
        System.out.print("Nhap gia phong/1 ngay: ");
        double gia = Double.parseDouble(sc.nextLine());

        Nguoi n = new Nguoi(ten, ns, cmnd);
        KhachTro kt = new KhachTro(n, soNgay, loai, gia);
        danhSach.add(kt);
        System.out.println("Da them khach tro!");
    }

    // Hien thi thong tin tat ca khach tro
    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Khach san hien khong co ai tro.");
            return;
        }
        for (KhachTro kt : danhSach) {
            kt.hienThi();
            System.out.println("----------------");
        }
    }

    // Xoa khach tro theo CMND
    public void xoaKhachTro(String cmnd) {
        Iterator<KhachTro> it = danhSach.iterator();
        boolean found = false;
        while (it.hasNext()) {
            KhachTro kt = it.next();
            if (kt.getCmnd().equalsIgnoreCase(cmnd)) {
                it.remove();
                System.out.println("Da xoa khach co CMND: " + cmnd);
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay khach co CMND: " + cmnd);
        }
    }

    // Tinh tien tra phong theo CMND
    public void tinhTien(String cmnd) {
        for (KhachTro kt : danhSach) {
            if (kt.getCmnd().equalsIgnoreCase(cmnd)) {
                System.out.println("Khach co CMND " + cmnd + " phai tra: " + kt.tinhTien());
                return;
            }
        }
        System.out.println("Khong tim thay khach co CMND: " + cmnd);
    }
}

