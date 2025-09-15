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
        QLCB ql115 = new QLCB();
        Scanner sc115 = new Scanner(System.in);

        while (true) {
            System.out.println("===== MENU =====");
            System.out.println("1. Nhập cán bộ mới");
            System.out.println("2. Tìm kiếm theo tên");
            System.out.println("3. Hiển thị toàn bộ danh sách");
            System.out.println("0. Thoát");
            System.out.print("Chọn: ");
            int chon = Integer.parseInt(sc115.nextLine());

            switch (chon) {
                case 1:
                    ql115.nhapCanBo();
                    break;
                case 2:
                    System.out.print("Nhập tên cần tìm: ");
                    String ten = sc115.nextLine();
                    ql115.timKiemTheoTen(ten);
                    break;
                case 3:
                    ql115.hienThiDanhSach();
                    break;
                case 0:
                    System.out.println("Kết thúc chương trình!");
                    return;
                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
