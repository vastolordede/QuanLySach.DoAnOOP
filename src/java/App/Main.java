/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package App;

import Service.QuanLyTongService;
/**
 *
 * @author ADMIN
 */
public class Main {
    public static void main(String[] args) {
        QuanLyTongService heThong = new QuanLyTongService();
        heThong.menuTong();  // Mở menu tổng, cho phép chọn: Quản lý sách, người dùng, doanh thu
    }
}
