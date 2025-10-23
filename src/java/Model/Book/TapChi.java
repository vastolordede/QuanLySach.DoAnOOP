/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Book;

/**
 *
 * @author ADMIN
 */
public class TapChi extends Sach {
    private String kyPhatHanh;

    public String getKyPhatHanh() { return kyPhatHanh; }
    public void setKyPhatHanh(String kyPhatHanh) { this.kyPhatHanh = kyPhatHanh; }

    @Override
    public double tinhGia() { return getGiaGoc() * 1.1; }

    @Override
    public void hienThi() {
        super.hienThi();
        System.out.println("Ky phat hanh: " + kyPhatHanh);
    }
}
