/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class QuanLyTongService {
    private Scanner sc = new Scanner(System.in);
    private QuanLySachService quanLySachService = new QuanLySachService();
    private QuanLyNguoiDungService quanLyNguoiDungService = new QuanLyNguoiDungService();
    private QuanLyBaoCaoDoanhThuService quanLyBaoCaoDoanhThuService = new QuanLyBaoCaoDoanhThuService();

    public void menuTong() {
        int chon;
        do {
            System.out.println("===== MENU CHINH =====");
            System.out.println("1. Quan ly sach");
            System.out.println("2. Quan ly nguoi dung");
            System.out.println("3. Quan ly bao cao doanh thu va nha cung cap");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1 -> quanLySachService.menu();
                case 2 -> quanLyNguoiDungService.menu();
                case 3 -> quanLyBaoCaoDoanhThuService.menu();
                case 0 -> System.out.println("Tam biet!");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }
}
