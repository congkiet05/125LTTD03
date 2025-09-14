/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ThankPad
 */
// Lop KhuPho
class KhuPho {
    private List<HoDan> danhSachHoDan = new ArrayList<>();

    public void nhapDuLieu(Scanner sc) {
        System.out.print("Nhap so ho dan: ");
        int n = Integer.parseInt(sc.nextLine());
        for (int i = 0; i < n; i++) {
            System.out.println("Nhap thong tin ho dan thu " + (i + 1));
            System.out.print("So nha: ");
            int soNha = Integer.parseInt(sc.nextLine());
            HoDan ho = new HoDan(soNha);

            System.out.print("Nhap so thanh vien: ");
            int soTV = Integer.parseInt(sc.nextLine());
            for (int j = 0; j < soTV; j++) {
                System.out.println("Nhap thong tin thanh vien thu " + (j + 1));
                System.out.print("Ho ten: ");
                String ten = sc.nextLine();
                System.out.print("Ngay sinh (dd/mm/yyyy): ");
                String ns = sc.nextLine();
                System.out.print("Nghe nghiep: ");
                String nn = sc.nextLine();

                ho.themNguoi(new Nguoi(ten, ns, nn));
            }
            danhSachHoDan.add(ho);
        }
    }

    public void hienThiTatCa() {
        for (HoDan ho : danhSachHoDan) {
            ho.hienThi();
            System.out.println("====================");
        }
    }

    // tim ho dan co nguoi 80 tuoi
    public void hienThiThuongTho(int namHienTai) {
        for (HoDan ho : danhSachHoDan) {
            for (Nguoi n : ho.getThanhVien()) {
                if (n.getTuoi(namHienTai) == 80) {
                    System.out.println("Ho dan so nha " + ho.getSoNha() + " co nguoi mung thuong tho:");
                    n.hienThi();
                    System.out.println("====================");
                }
            }
        }
    }
}
