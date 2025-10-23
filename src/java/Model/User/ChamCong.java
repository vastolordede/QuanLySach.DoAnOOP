/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.User;

import java.time.LocalDate;
import java.time.LocalTime;
/**
 *
 * @author ADMIN
 */
public class ChamCong {
    private String maChamCong;
    private LocalDate ngay;
    private LocalTime gioVao;
    private LocalTime gioRa;
    private NhanVien nhanVien;

    // ===== Constructor =====
    public ChamCong() {}

    public ChamCong(String maChamCong, LocalDate ngay, LocalTime gioVao,
                    LocalTime gioRa, NhanVien nhanVien) {
        this.maChamCong = maChamCong;
        this.ngay = ngay;
        this.gioVao = gioVao;
        this.gioRa = gioRa;
        this.nhanVien = nhanVien;
    }

    // ===== Getter & Setter =====
    public String getMaChamCong() { return maChamCong; }
    public void setMaChamCong(String maChamCong) { this.maChamCong = maChamCong; }

    public LocalDate getNgay() { return ngay; }
    public void setNgay(LocalDate ngay) { this.ngay = ngay; }

    public LocalTime getGioVao() { return gioVao; }
    public void setGioVao(LocalTime gioVao) { this.gioVao = gioVao; }

    public LocalTime getGioRa() { return gioRa; }
    public void setGioRa(LocalTime gioRa) { this.gioRa = gioRa; }

    public NhanVien getNhanVien() { return nhanVien; }
    public void setNhanVien(NhanVien nhanVien) { this.nhanVien = nhanVien; }

    // ===== Hiển thị =====
    public void hienThi() {
        System.out.println("=== Cham cong ===");
        System.out.println("Ma cham cong: " + maChamCong);
        System.out.println("Ngay: " + ngay);
        System.out.println("Gio vao: " + gioVao);
        System.out.println("Gio ra: " + gioRa);
        System.out.println("Nhan vien: " + (nhanVien != null ? nhanVien.getHoTen() : "Chua gan"));
    }
}
