/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Book;

/**
 *
 * @author ADMIN
 */
public class NhaXuatBan {
    private String maNxb;
    private String tenNxb;

    public String getMaNxb() { return maNxb; }
    public void setMaNxb(String maNxb) { this.maNxb = maNxb; }

    public String getTenNxb() { return tenNxb; }
    public void setTenNxb(String tenNxb) { this.tenNxb = tenNxb; }

    public void hienThi() {
        System.out.println("Nha xuat ban: " + tenNxb);
    }
}
