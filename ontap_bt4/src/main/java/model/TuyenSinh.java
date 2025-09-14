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
// Lop quan ly
class TuyenSinh {
    private List<ThiSinh> danhSach = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Nhap thong tin thi sinh
    public void nhapThiSinh() {
        System.out.print("Nhap so bao danh: ");
        String sbd = sc.nextLine();
        System.out.print("Nhap ho ten: ");
        String ten = sc.nextLine();
        System.out.print("Nhap dia chi: ");
        String dc = sc.nextLine();
        System.out.print("Nhap dien uu tien: ");
        String ut = sc.nextLine();

        System.out.print("Nhap khoi thi (A/B/C): ");
        String khoi = sc.nextLine().toUpperCase();

        ThiSinh ts = null;
        switch (khoi) {
            case "A":
                ts = new ThiSinhKhoiA(sbd, ten, dc, ut);
                break;
            case "B":
                ts = new ThiSinhKhoiB(sbd, ten, dc, ut);
                break;
            case "C":
                ts = new ThiSinhKhoiC(sbd, ten, dc, ut);
                break;
            default:
                System.out.println("Khoi khong hop le!");
                return;
        }
        danhSach.add(ts);
        System.out.println("Da them thi sinh thanh cong!");
    }

    // Tim kiem theo so bao danh
    public void timKiemTheoSBD(String sbd) {
        boolean found = false;
        for (ThiSinh ts : danhSach) {
            if (ts.getSoBaoDanh().equalsIgnoreCase(sbd)) {
                ts.hienThiThongTin();
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Khong tim thay thi sinh co SBD: " + sbd);
        }
    }

    // Hien thi tat ca thi sinh
    public void hienThiTatCa() {
        for (ThiSinh ts : danhSach) {
            ts.hienThiThongTin();
            System.out.println("--------------------");
        }
    }
}
