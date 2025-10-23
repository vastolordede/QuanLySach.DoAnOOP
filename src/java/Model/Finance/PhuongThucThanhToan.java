/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Finance;

/**
 *
 * @author ADMIN
 */
public class PhuongThucThanhToan {
    private String maPhuongThuc;
    private String tenPhuongThuc;

    public String getMaPhuongThuc() { return maPhuongThuc; }
    public void setMaPhuongThuc(String maPhuongThuc) { this.maPhuongThuc = maPhuongThuc; }

    public String getTenPhuongThuc() { return tenPhuongThuc; }
    public void setTenPhuongThuc(String tenPhuongThuc) { this.tenPhuongThuc = tenPhuongThuc; }

    public void hienThi() {
        System.out.println("Phuong thuc thanh toan: " + tenPhuongThuc);
    }
}
