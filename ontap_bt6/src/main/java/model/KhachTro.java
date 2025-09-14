/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ThankPad
 */
// Lop KhachTro
class KhachTro {
    private Nguoi nguoi;
    private int soNgayTro;
    private String loaiPhong;
    private double giaPhong; // gia 1 ngay

    public KhachTro(Nguoi nguoi, int soNgayTro, String loaiPhong, double giaPhong) {
        this.nguoi = nguoi;
        this.soNgayTro = soNgayTro;
        this.loaiPhong = loaiPhong;
        this.giaPhong = giaPhong;
    }

    public String getCmnd() {
        return nguoi.getCmnd();
    }

    public double tinhTien() {
        return soNgayTro * giaPhong;
    }

    public void hienThi() {
        nguoi.hienThi();
        System.out.println("So ngay tro: " + soNgayTro);
        System.out.println("Loai phong: " + loaiPhong);
        System.out.println("Gia phong/1 ngay: " + giaPhong);
        System.out.println("Tong tien: " + tinhTien());
    }
}

