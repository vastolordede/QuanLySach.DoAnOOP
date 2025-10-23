/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Book;

/**
 *
 * @author ADMIN
 */
public class Sach {
    private String maSach;
    private String tenSach;
    private NhaXuatBan nhaXuatBan;
    private double giaGoc;
    private TacGia tacGia;

    public String getMaSach() { return maSach; }
    public void setMaSach(String maSach) { this.maSach = maSach; }

    public String getTenSach() { return tenSach; }
    public void setTenSach(String tenSach) { this.tenSach = tenSach; }

    public NhaXuatBan getNhaXuatBan() { return nhaXuatBan; }
    public void setNhaXuatBan(NhaXuatBan nhaXuatBan) { this.nhaXuatBan = nhaXuatBan; }

    public double getGiaGoc() { return giaGoc; }
    public void setGiaGoc(double giaGoc) { this.giaGoc = giaGoc; }

    public TacGia getTacGia() { return tacGia; }
    public void setTacGia(TacGia tacGia) { this.tacGia = tacGia; }

    public double tinhGia() { return giaGoc; }

    public void hienThi() {
        System.out.println("Ma sach: " + maSach);
        System.out.println("Ten sach: " + tenSach);
        System.out.println("Gia goc: " + giaGoc);
    }
     @Override
    public String toString() {
        return "Ma sach: " + maSach
                + " | Ten sach: " + tenSach
                + " | Gia goc: " + giaGoc
                + " | Tac gia: " + (tacGia != null ? tacGia.getTenTacGia() : "Chua co")
                + " | NXB: " + (nhaXuatBan != null ? nhaXuatBan.getTenNxb() : "Chua co");
    }
}
