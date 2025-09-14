/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ThankPad
 */
// Thi sinh khoi C
class ThiSinhKhoiC extends ThiSinh {
    private String mon1 = "Van";
    private String mon2 = "Su";
    private String mon3 = "Dia";

    public ThiSinhKhoiC(String soBaoDanh, String hoTen, String diaChi, String uuTien) {
        super(soBaoDanh, hoTen, diaChi, uuTien);
    }

    @Override
    public void hienThiThongTin() {
        super.hienThiThongTin();
        System.out.println("Khoi thi: C (" + mon1 + ", " + mon2 + ", " + mon3 + ")");
    }
}
