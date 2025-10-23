/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Book;

/**
 *
 * @author ADMIN
 */
public class SachKhoaHoc extends Sach {
    private String linhVuc;

    public String getLinhVuc() { return linhVuc; }
    public void setLinhVuc(String linhVuc) { this.linhVuc = linhVuc; }

    @Override
    public double tinhGia() { return getGiaGoc() * 1.2; }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Linh vuc: " + linhVuc);
    }
}
