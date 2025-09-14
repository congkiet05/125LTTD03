/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ThankPad
 */
import java.util.Scanner;

class PhanSo {
    private int tu;
    private int mau;

    // Constructor khong tham so
    public PhanSo() {
        this.tu = 0;
        this.mau = 1;
    }

    // Constructor co tham so
    public PhanSo(int tu, int mau) {
        if (mau == 0) {
            throw new IllegalArgumentException("Mau so khong the bang 0");
        }
        this.tu = tu;
        this.mau = mau;
        rutGon(); // rut gon ngay khi tao
    }

    // Getter - Setter
    public int getTu() { return tu; }
    public int getMau() { return mau; }
    public void setTu(int tu) { this.tu = tu; }
    public void setMau(int mau) { 
        if (mau == 0) throw new IllegalArgumentException("Mau so khong the bang 0");
        this.mau = mau; 
    }

    // Tim UCLN
    private int uscln(int a, int b) {
        if (b == 0) return a;
        return uscln(b, a % b);
    }

    // Rut gon phan so
    public void rutGon() {
        int u = uscln(Math.abs(tu), Math.abs(mau));
        tu /= u;
        mau /= u;
        if (mau < 0) { // dua dau ve mau duong
            tu = -tu;
            mau = -mau;
        }
    }

    // Kiem tra toi gian
    public boolean laToiGian() {
        return uscln(Math.abs(tu), Math.abs(mau)) == 1;
    }

    // Cac phep toan
    public PhanSo cong(PhanSo p) {
        int t = this.tu * p.mau + p.tu * this.mau;
        int m = this.mau * p.mau;
        return new PhanSo(t, m);
    }

    public PhanSo tru(PhanSo p) {
        int t = this.tu * p.mau - p.tu * this.mau;
        int m = this.mau * p.mau;
        return new PhanSo(t, m);
    }

    public PhanSo nhan(PhanSo p) {
        int t = this.tu * p.tu;
        int m = this.mau * p.mau;
        return new PhanSo(t, m);
    }

    public PhanSo chia(PhanSo p) {
        if (p.tu == 0) throw new ArithmeticException("Khong the chia cho phan so co tu = 0");
        int t = this.tu * p.mau;
        int m = this.mau * p.tu;
        return new PhanSo(t, m);
    }

    // In phan so
    public String toString() {
        if (mau == 1) return tu + "";
        return tu + "/" + mau;
    }
}

