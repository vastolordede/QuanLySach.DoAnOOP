/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Book;

/**
 *
 * @author ADMIN
 */
public class SachThamKhao extends Sach {
    private String tinhTrang;

    public String getTinhTrang() { return tinhTrang; }
    public void setTinhTrang(String tinhTrang) { this.tinhTrang = tinhTrang; }

    @Override
    public double tinhGia() { return getGiaGoc() * 0.9; }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Tinh trang: " + tinhTrang);
    }
}