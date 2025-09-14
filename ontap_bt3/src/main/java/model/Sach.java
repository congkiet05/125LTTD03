/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ThankPad
 */
public class Sach extends TaiLieu {
    private String tenTacGia;
    private int soTrang;

    public Sach(String maTL, String tenNXB, int soBan, String tenTacGia, int soTrang) {
        super(maTL, tenNXB, soBan);
        this.tenTacGia = tenTacGia;
        this.soTrang = soTrang;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Tác giả: " + tenTacGia);
        System.out.println("Số trang: " + soTrang);
    }
}
