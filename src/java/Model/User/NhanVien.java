/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.User;

/**
 *
 * @author ADMIN
 */
public class NhanVien extends NguoiDung {
    private String chucVu;
    private double luong;

    // ===== Constructor =====
    public NhanVien() {}

    public NhanVien(String maNguoiDung, String hoTen, String diaChi, String soDienThoai,
                    String chucVu, double luong) {
        super(maNguoiDung, hoTen, diaChi, soDienThoai);
        this.chucVu = chucVu;
        this.luong = luong;
    }

    // ===== Getter & Setter =====
    public String getChucVu() { return chucVu; }
    public void setChucVu(String chucVu) { this.chucVu = chucVu; }

    public double getLuong() { return luong; }
    public void setLuong(double luong) { this.luong = luong; }

    // ===== Hiển thị =====
    @Override
    public void hienThiThongTin() {
        System.out.println("=== Thong tin nhan vien ===");
        super.hienThiThongTin();
        System.out.println("Chuc vu: " + chucVu);
        System.out.println("Luong: " + luong);
    }
}
