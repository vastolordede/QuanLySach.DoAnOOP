/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Order;

import Model.User.KhachHang;
import Model.Book.Sach;
import java.time.LocalDate;
import java.util.List;
/**
 *
 * @author ADMIN
 */
public class HoaDon {
    private String maHoaDon;
    private LocalDate ngayLap;
    private KhachHang khachHang;
    private Sach[] danhSachSach;
    private int soLuong;
    private double tongTien;

    // ===== Constructor =====
    public HoaDon() {
        // Constructor mặc định
    }

    public HoaDon(String maHoaDon, LocalDate ngayLap, KhachHang khachHang, int kichThuoc) {
        this.maHoaDon = maHoaDon;
        this.ngayLap = ngayLap;
        this.khachHang = khachHang;
        this.danhSachSach = new Sach[kichThuoc];
        this.soLuong = 0;
        this.tongTien = 0;
    }

    // ===== Getter & Setter =====
    public String getMaHoaDon() { return maHoaDon; }
    public void setMaHoaDon(String maHoaDon) { this.maHoaDon = maHoaDon; }

    public LocalDate getNgayLap() { return ngayLap; }
    public void setNgayLap(LocalDate ngayLap) { this.ngayLap = ngayLap; }

    public KhachHang getKhachHang() { return khachHang; }
    public void setKhachHang(KhachHang khachHang) { this.khachHang = khachHang; }

    public Sach[] getDanhSachSach() { return danhSachSach; }
    public void setDanhSachSach(Sach[] danhSachSach) { this.danhSachSach = danhSachSach; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public double getTongTien() { return tongTien; }
    public void setTongTien(double tongTien) { this.tongTien = tongTien; }

    // ===== Các phương thức xử lý =====
    public void themSach(Sach s) {
        if (soLuong < danhSachSach.length) {
            danhSachSach[soLuong++] = s;
            tongTien += s.getGiaGoc();
        } else {
            System.out.println("Hoa don da day!");
        }
    }

    public void hienThi() {
        System.out.println("=== Hoa don: " + maHoaDon + " ===");
        System.out.println("Ngay lap: " + ngayLap);
        System.out.println("Khach hang: " 
                    + (khachHang != null ? khachHang.getHoTen() : "Khong co"));
        for (int i = 0; i < soLuong; i++) {
            System.out.println("  - " + danhSachSach[i].getTenSach() 
                    + " : " + danhSachSach[i].getGiaGoc());
        }
        System.out.println("Tong tien: " + tongTien);
    }
}
