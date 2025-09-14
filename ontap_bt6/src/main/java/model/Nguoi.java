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
    private String ngaySinh;
    private String cmnd;

    public Nguoi(String hoTen, String ngaySinh, String cmnd) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.cmnd = cmnd;
    }

    public String getCmnd() {
        return cmnd;
    }

    public void hienThi() {
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Ngay sinh: " + ngaySinh);
        System.out.println("CMND: " + cmnd);
    }
}

