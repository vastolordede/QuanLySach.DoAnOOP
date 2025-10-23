/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Book;

/**
 *
 * @author ADMIN
 */
public class TieuThuyet extends Sach {
    private String theLoai;

    public String getTheLoai() { return theLoai; }
    public void setTheLoai(String theLoai) { this.theLoai = theLoai; }

    @Override
    public double tinhGia() { return getGiaGoc() * 1.15; }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("The loai: " + theLoai);
    }
}
