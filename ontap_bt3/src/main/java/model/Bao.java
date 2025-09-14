/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ThankPad
 */
public class Bao extends TaiLieu {
    private String ngayPhatHanh;

    public Bao(String maTL, String tenNXB, int soBan, String ngayPhatHanh) {
        super(maTL, tenNXB, soBan);
        this.ngayPhatHanh = ngayPhatHanh;
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Ngày phát hành: " + ngayPhatHanh);
    }
}
