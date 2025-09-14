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

public class QuanLySach {
    private ArrayList<TaiLieu> danhSach = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // Nhập tài liệu mới
    public void nhapTaiLieu() {
        System.out.println("Chọn loại tài liệu: 1. Sách | 2. Tạp chí | 3. Báo");
        int loai = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập mã tài liệu: ");
        String ma = sc.nextLine();
        System.out.print("Nhập tên NXB: ");
        String nxb = sc.nextLine();
        System.out.print("Nhập số bản phát hành: ");
        int soBan = Integer.parseInt(sc.nextLine());

        switch (loai) {
            case 1:
                System.out.print("Nhập tên tác giả: ");
                String tg = sc.nextLine();
                System.out.print("Nhập số trang: ");
                int soTrang = Integer.parseInt(sc.nextLine());
                danhSach.add(new Sach(ma, nxb, soBan, tg, soTrang));
                break;
            case 2:
                System.out.print("Nhập số phát hành: ");
                int soPH = Integer.parseInt(sc.nextLine());
                System.out.print("Nhập tháng phát hành: ");
                int thangPH = Integer.parseInt(sc.nextLine());
                danhSach.add(new TapChi(ma, nxb, soBan, soPH, thangPH));
                break;
            case 3:
                System.out.print("Nhập ngày phát hành: ");
                String ngayPH = sc.nextLine();
                danhSach.add(new Bao(ma, nxb, soBan, ngayPH));
                break;
            default:
                System.out.println("Loại tài liệu không hợp lệ!");
        }
    }

    // Tìm kiếm theo mã
    public void timKiemTheoMa(String ma) {
        boolean found = false;
        for (TaiLieu tl : danhSach) {
            if (tl.getMaTaiLieu().equalsIgnoreCase(ma)) {
                tl.hienThiThongTin();
                System.out.println("----------------");
                found = true;
            }
        }
        if (!found) System.out.println("Không tìm thấy tài liệu có mã: " + ma);
    }

    // Tìm kiếm theo loại
    public void timKiemTheoLoai(Class<?> loai) {
        boolean found = false;
        for (TaiLieu tl : danhSach) {
            if (loai.isInstance(tl)) {
                tl.hienThiThongTin();
                System.out.println("----------------");
                found = true;
            }
        }
        if (!found) System.out.println("Không có tài liệu thuộc loại này!");
    }

    // Hiển thị toàn bộ
    public void hienThiTatCa() {
        for (TaiLieu tl : danhSach) {
            tl.hienThiThongTin();
            System.out.println("----------------");
        }
    }
}
