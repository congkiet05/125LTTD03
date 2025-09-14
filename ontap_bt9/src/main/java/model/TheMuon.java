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
class TheMuon {
    private String soPhieuMuon;
    private String ngayMuon;
    private String hanTra; // dd/mm/yyyy
    private String soHieuSach;
    private SinhVien sv;

    public void nhap(Scanner sc) {
        sc.nextLine();
        System.out.print("Nhap so phieu muon: ");
        soPhieuMuon = sc.nextLine();
        System.out.print("Nhap ngay muon (dd/mm/yyyy): ");
        ngayMuon = sc.nextLine();
        System.out.print("Nhap han tra (dd/mm/yyyy): ");
        hanTra = sc.nextLine();
        System.out.print("Nhap so hieu sach: ");
        soHieuSach = sc.nextLine();

        System.out.println("Nhap thong tin sinh vien:");
        sv = new SinhVien();
        sv.nhap(sc);
    }

    public void hienThi() {
        System.out.println("So phieu muon: " + soPhieuMuon);
        System.out.println("Ngay muon: " + ngayMuon);
        System.out.println("Han tra: " + hanTra);
        System.out.println("So hieu sach: " + soHieuSach);
        sv.hienThi();
        System.out.println("-------------------------");
    }

    public boolean hanTraCuoiThang() {
        // tach ngay, thang, nam
        String[] parts = hanTra.split("/");
        if (parts.length != 3) return false;
        int ngay = Integer.parseInt(parts[0]);
        int thang = Integer.parseInt(parts[1]);
        int nam = Integer.parseInt(parts[2]);

        // tinh so ngay trong thang
        int soNgayTrongThang;
        switch (thang) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                soNgayTrongThang = 31; break;
            case 4: case 6: case 9: case 11:
                soNgayTrongThang = 30; break;
            case 2:
                if ((nam % 4 == 0 && nam % 100 != 0) || (nam % 400 == 0))
                    soNgayTrongThang = 29; 
                else soNgayTrongThang = 28;
                break;
            default: return false;
        }

        return ngay == soNgayTrongThang; // han tra dung ngay cuoi thang
    }

    public SinhVien getSinhVien() {
        return sv;
    }

    public String getSoHieuSach() {
        return soHieuSach;
    }
}

