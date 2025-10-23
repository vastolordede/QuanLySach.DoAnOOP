/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.Book.Sach;
import java.io.*;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class QuanLySachService {
    private Sach[] danhSachSach = new Sach[100];
    private int soLuong = 0;
    private Scanner sc = new Scanner(System.in);

    public void menu() {
        int chon;
        do {
            System.out.println("===== MENU QUAN LY SACH =====");
            System.out.println("1. Xuat danh sach");
            System.out.println("2. Them sach");
            System.out.println("3. Sua sach");
            System.out.println("4. Xoa sach");
            System.out.println("5. Tim kiem");
            System.out.println("6. Thong ke");
            System.out.println("7. Ghi file");
            System.out.println("8. Doc file");
            System.out.println("0. Quay lai");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> xuatDanhSach();
                case 2 -> themSach();
                case 3 -> suaSach();
                case 4 -> xoaSach();
                case 5 -> timKiem();
                case 6 -> thongKe();
                case 7 -> ghiFile();
                case 8 -> docFile();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void xuatDanhSach() {
        if (soLuong == 0) {
            System.out.println("Danh sach trong!");
            return;
        }
        System.out.println("=== DANH SACH SACH ===");
        for (int i = 0; i < soLuong; i++) {
            System.out.println(danhSachSach[i]);
        }
    }

    private void themSach() {
        if (soLuong >= danhSachSach.length) {
            System.out.println("Danh sach day!");
            return;
        }
        Sach s = new Sach();
        System.out.print("Nhap ma sach: ");
        s.setMaSach(sc.nextLine());
        System.out.print("Nhap ten sach: ");
        s.setTenSach(sc.nextLine());
        System.out.print("Nhap gia: ");
        s.setGiaGoc(Double.parseDouble(sc.nextLine()));
        danhSachSach[soLuong++] = s;
        System.out.println("Them thanh cong!");
    }

    private void suaSach() {
        System.out.print("Nhap ma sach can sua: ");
        String ma = sc.nextLine();
        for (int i = 0; i < soLuong; i++) {
            if (danhSachSach[i].getMaSach().equalsIgnoreCase(ma)) {
                System.out.print("Nhap ten moi: ");
                danhSachSach[i].setTenSach(sc.nextLine());
                System.out.print("Nhap gia moi: ");
                danhSachSach[i].setGiaGoc(Double.parseDouble(sc.nextLine()));
                System.out.println("Cap nhat thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay sach!");
    }

    private void xoaSach() {
        System.out.print("Nhap ma sach can xoa: ");
        String ma = sc.nextLine();
        for (int i = 0; i < soLuong; i++) {
            if (danhSachSach[i].getMaSach().equalsIgnoreCase(ma)) {
                for (int j = i; j < soLuong - 1; j++) {
                    danhSachSach[j] = danhSachSach[j + 1];
                }
                danhSachSach[--soLuong] = null;
                System.out.println("Da xoa thanh cong!");
                return;
            }
        }
        System.out.println("Khong tim thay sach!");
    }

    private void timKiem() {
        System.out.print("Nhap ten sach can tim: ");
        String ten = sc.nextLine().toLowerCase();
        boolean timThay = false;
        for (int i = 0; i < soLuong; i++) {
            if (danhSachSach[i].getTenSach().toLowerCase().contains(ten)) {
                System.out.println(danhSachSach[i]);
                timThay = true;
            }
        }
        if (!timThay) System.out.println("Khong tim thay sach nao!");
    }

    private void thongKe() {
        System.out.println("Tong so sach hien co: " + soLuong);
    }

    private void ghiFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("sach.dat"))) {
            oos.writeInt(soLuong);
            for (int i = 0; i < soLuong; i++) {
                oos.writeObject(danhSachSach[i]);
            }
            System.out.println("Da ghi file thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi ghi file: " + e.getMessage());
        }
    }

    private void docFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("sach.dat"))) {
            soLuong = ois.readInt();
            for (int i = 0; i < soLuong; i++) {
                danhSachSach[i] = (Sach) ois.readObject();
            }
            System.out.println("Da doc file thanh cong!");
        } catch (Exception e) {
            System.out.println("Loi doc file: " + e.getMessage());
        }
    }
}