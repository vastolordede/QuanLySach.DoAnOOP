/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Finance;

/**
 *
 * @author ADMIN
 */
public class SoQuy {
    private String maSoQuy;
    private double soDu;

    public String getMaSoQuy() { return maSoQuy; }
    public void setMaSoQuy(String maSoQuy) { this.maSoQuy = maSoQuy; }

    public double getSoDu() { return soDu; }
    public void setSoDu(double soDu) { this.soDu = soDu; }

    public void hienThi() {
        System.out.println("So quy: " + maSoQuy + " - So du: " + soDu);
    }
}
