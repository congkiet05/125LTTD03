/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ThankPad
 */
// Lop HoDan
class HoDan {
    private int soNha;
    private List<Nguoi> thanhVien;

    public HoDan(int soNha) {
        this.soNha = soNha;
        this.thanhVien = new ArrayList<>();
    }

    public void themNguoi(Nguoi n) {
        thanhVien.add(n);
    }

    public int getSoNha() {
        return soNha;
    }

    public List<Nguoi> getThanhVien() {
        return thanhVien;
    }

    public void hienThi() {
        System.out.println("So nha: " + soNha);
        System.out.println("So thanh vien: " + thanhVien.size());
        for (Nguoi n : thanhVien) {
            n.hienThi();
            System.out.println("-----------");
        }
    }
}

