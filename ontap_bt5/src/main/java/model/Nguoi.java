/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ThankPad
 */
import java.util.*;

// Lop Nguoi
class Nguoi {
    private String hoTen;
    private String ngaySinh; // co the de dang chuoi dd/mm/yyyy
    private String ngheNghiep;

    public Nguoi(String hoTen, String ngaySinh, String ngheNghiep) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.ngheNghiep = ngheNghiep;
    }

    public int getTuoi(int namHienTai) {
        // tach nam sinh tu ngaySinh dang dd/mm/yyyy
        try {
            String[] parts = ngaySinh.split("/");
            int namSinh = Integer.parseInt(parts[2]);
            return namHienTai - namSinh;
        } catch (Exception e) {
            return -1; // neu format sai
        }
    }

    public void hienThi() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("Nghe nghiep: " + ngheNghiep);
    }
}


