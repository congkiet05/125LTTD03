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

// Lop Nguoi
class Nguoi {
    protected String hoTen;
    protected String ngaySinh; // co the dung String de don gian
    protected String queQuan;

    public void nhap(Scanner sc) {
        sc.nextLine(); // bo qua \n thua
        System.out.print("Nhap ho ten: ");
        hoTen = sc.nextLine();
        System.out.print("Nhap ngay sinh (dd/mm/yyyy): ");
        ngaySinh = sc.nextLine();
        System.out.print("Nhap que quan: ");
        queQuan = sc.nextLine();
    }

    public void hienThi() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("Que quan: " + queQuan);
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public String getQueQuan() {
        return queQuan;
    }
}

