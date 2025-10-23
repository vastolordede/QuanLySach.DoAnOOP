/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Finance;

import java.time.LocalDate;
/**
 *
 * @author ADMIN
 */
public class BaoCaoDoanhThu {
    private String maBaoCao;
    private LocalDate tuNgay;
    private LocalDate denNgay;
    private double tongDoanhThu;

    // --- Constructor mặc định ---
    public BaoCaoDoanhThu() {}

    // --- Constructor có tham số ---
    public BaoCaoDoanhThu(String maBaoCao, LocalDate tuNgay, LocalDate denNgay, double tongDoanhThu) {
        this.maBaoCao = maBaoCao;
        this.tuNgay = tuNgay;
        this.denNgay = denNgay;
        this.tongDoanhThu = tongDoanhThu;
    }

    // --- Getter & Setter ---
    public String getMaBaoCao() { return maBaoCao; }
    public void setMaBaoCao(String maBaoCao) { this.maBaoCao = maBaoCao; }

    public LocalDate getTuNgay() { return tuNgay; }
    public void setTuNgay(LocalDate tuNgay) { this.tuNgay = tuNgay; }

    public LocalDate getDenNgay() { return denNgay; }
    public void setDenNgay(LocalDate denNgay) { this.denNgay = denNgay; }

    public double getTongDoanhThu() { return tongDoanhThu; }
    public void setTongDoanhThu(double tongDoanhThu) { this.tongDoanhThu = tongDoanhThu; }

    // --- Phương thức hiển thị ---
    public void hienThi() {
        System.out.println("Mã báo cáo: " + maBaoCao);
        System.out.println("Từ ngày: " + tuNgay + " - Đến ngày: " + denNgay);
        System.out.println("Tổng doanh thu: " + tongDoanhThu);
    }

    @Override
    public String toString() {
        return "BaoCaoDoanhThu{" +
                "maBaoCao='" + maBaoCao + '\'' +
                ", tuNgay=" + tuNgay +
                ", denNgay=" + denNgay +
                ", tongDoanhThu=" + tongDoanhThu +
                '}';
    }
}
