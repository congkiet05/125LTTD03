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
// Lop main de test
public class UngDungPhanSo {
    public static void main(String[] args) {
        Scanner sc115 = new Scanner(System.in);

        // Nhap phan so sp1
        System.out.print("Nhap tu so sp1: ");
        int tu1 = sc115.nextInt();
        System.out.print("Nhap mau so sp1: ");
        int mau1 = sc115.nextInt();
        PhanSo sp1 = new PhanSo(tu1, mau1);

        // Nhap phan so sp2
        System.out.print("Nhap tu so sp2: ");
        int tu2 = sc115.nextInt();
        System.out.print("Nhap mau so sp2: ");
        int mau2 = sc115.nextInt();
        PhanSo sp2 = new PhanSo(tu2, mau2);

        // Cong 2 phan so
        PhanSo spTong = sp1.cong(sp2);

        // Hien thi ket qua
        System.out.println("\nPhan so 1: " + sp1);
        System.out.println("Phan so 2: " + sp2);
        System.out.println("Tong: " + spTong);
        System.out.println("Hieu: " + sp1.tru(sp2));
        System.out.println("Tich: " + sp1.nhan(sp2));
        System.out.println("Thuong: " + sp1.chia(sp2));

        // Kiem tra toi gian
        System.out.println("\nsp1 toi gian? " + sp1.laToiGian());
        System.out.println("sp2 toi gian? " + sp2.laToiGian());

        sc115.close();
    }
}
