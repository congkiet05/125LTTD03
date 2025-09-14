/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ThankPad
 */
// Thi sinh khoi B
class ThiSinhKhoiB extends ThiSinh {
    private String mon1 = "Toan";
    private String mon2 = "Hoa";
    private String mon3 = "Sinh";

    public ThiSinhKhoiB(String soBaoDanh, String hoTen, String diaChi, String uuTien) {
        super(soBaoDanh, hoTen, diaChi, uuTien);
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Khoi thi: B (" + mon1 + ", " + mon2 + ", " + mon3 + ")");
    }
}
