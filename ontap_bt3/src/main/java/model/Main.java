/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.Scanner;

/**
 *
 * @author ThankPad
 */
public class Main {
    public static void main(String[] args) {
        QuanLySach ql = new QuanLySach();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập tài liệu mới");
            System.out.println("2. Tìm kiếm theo mã tài liệu");
            System.out.println("3. Tìm kiếm theo loại (Sách/Báo/Tạp chí)");
            System.out.println("4. Hiển thị toàn bộ");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1:
                    ql.nhapTaiLieu();
                    break;
                case 2:
                    System.out.print("Nhập mã cần tìm: ");
                    String ma = sc.nextLine();
                    ql.timKiemTheoMa(ma);
                    break;
                case 3:
                    System.out.println("Chọn loại: 1. Sách | 2. Tạp chí | 3. Báo");
                    int loai = Integer.parseInt(sc.nextLine());
                    if (loai == 1) ql.timKiemTheoLoai(Sach.class);
                    else if (loai == 2) ql.timKiemTheoLoai(TapChi.class);
                    else if (loai == 3) ql.timKiemTheoLoai(Bao.class);
                    else System.out.println("Loại không hợp lệ!");
                    break;
                case 4:
                    ql.hienThiTatCa();
                    break;
                case 0:
                    System.out.println("Thoát chương trình.");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
