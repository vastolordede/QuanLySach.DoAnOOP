/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.User;

/**
 *
 * @author ADMIN
 */
public class KhachHang extends NguoiDung {
    private int diemTichLuy;
    private TheThanhVien theThanhVien;

    // ===== Constructor =====
    public KhachHang() {}

    public KhachHang(String maNguoiDung, String hoTen, String diaChi, String soDienThoai,
                     int diemTichLuy, TheThanhVien theThanhVien) {
        super(maNguoiDung, hoTen, diaChi, soDienThoai);
        this.diemTichLuy = diemTichLuy;
        this.theThanhVien = theThanhVien;
    }

    // ===== Getter & Setter =====
    public int getDiemTichLuy() { return diemTichLuy; }
    public void setDiemTichLuy(int diemTichLuy) { this.diemTichLuy = diemTichLuy; }

    public TheThanhVien getTheThanhVien() { return theThanhVien; }
    public void setTheThanhVien(TheThanhVien theThanhVien) { this.theThanhVien = theThanhVien; }

    public String getTenKhachHang() { return getHoTen(); }

    // ===== Hiển thị =====
    @Override
    public void hienThiThongTin() {
        System.out.println("=== Thong tin khach hang ===");
        super.hienThiThongTin();
        System.out.println("Diem tich luy: " + diemTichLuy);
        System.out.println("The thanh vien: " +
                (theThanhVien != null ? theThanhVien.getCapDo() : "Chua co"));
    }
}