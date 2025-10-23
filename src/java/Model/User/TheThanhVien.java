/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.User;

/**
 *
 * @author ADMIN
 */
public class TheThanhVien {
    private String maThe;
    private String capDo;
    private double chietKhau; // Ví dụ: 0.1 = 10%

    // ===== Constructor =====
    public TheThanhVien() {}

    public TheThanhVien(String maThe, String capDo, double chietKhau) {
        this.maThe = maThe;
        this.capDo = capDo;
        this.chietKhau = chietKhau;
    }

    // ===== Getter & Setter =====
    public String getMaThe() { return maThe; }
    public void setMaThe(String maThe) { this.maThe = maThe; }

    public String getCapDo() { return capDo; }
    public void setCapDo(String capDo) { this.capDo = capDo; }

    public double getChietKhau() { return chietKhau; }
    public void setChietKhau(double chietKhau) { this.chietKhau = chietKhau; }

    // ===== Hiển thị =====
    public void hienThi() {
        System.out.println("=== Thong tin the thanh vien ===");
        System.out.println("Ma the: " + maThe);
        System.out.println("Cap do: " + capDo);
        System.out.println("Chiet khau: " + (chietKhau * 100) + "%");
    }
}