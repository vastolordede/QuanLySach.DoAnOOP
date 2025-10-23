/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.User.*;
import java.util.*;
/**
 *
 * @author ADMIN
 */
public class QuanLyNguoiDungService {
    private KhachHang[] danhSachKhachHang = new KhachHang[100];
    private NhanVien[] danhSachNhanVien = new NhanVien[100];
    private ChamCong[] danhSachChamCong = new ChamCong[500]; // Lưu chấm công
    private int soLuongKhachHang = 0;
    private int soLuongNhanVien = 0;
    private int soLuongChamCong = 0;

    private Scanner sc = new Scanner(System.in);

    public void menu() {
        int chon;
        do {
            System.out.println("===== MENU QUAN LY NGUOI DUNG =====");
            System.out.println("1. Khach hang");
            System.out.println("2. Nhan vien");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> menuKhachHang();
                case 2 -> menuNhanVien();
                case 0 -> System.out.println("Thoat chuong trinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    // ===== MENU KHACH HANG =====
    private void menuKhachHang() {
        int chon;
        do {
            System.out.println("=== QUAN LY KHACH HANG ===");
            System.out.println("1. Xem danh sach khach hang");
            System.out.println("2. Them khach hang");
            System.out.println("3. Tim kiem theo ten");
            System.out.println("4. Tra cuu hang muc the");
            System.out.println("0. Quay lai");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> xuatDanhSachKhachHang();
                case 2 -> themKhachHang();
                case 3 -> timKiemKhachHang();
                case 4 -> traCuuHangMucThe();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void xuatDanhSachKhachHang() {
        if (soLuongKhachHang == 0) {
            System.out.println("Danh sach trong!");
            return;
        }
        for (int i = 0; i < soLuongKhachHang; i++) {
            KhachHang kh = danhSachKhachHang[i];
            System.out.println("Ten: " + kh.getHoTen() + ", Diem: " + kh.getDiemTichLuy());
        }
    }

    private void themKhachHang() {
        if (soLuongKhachHang >= danhSachKhachHang.length) {
            System.out.println("Danh sach day!");
            return;
        }
        KhachHang kh = new KhachHang();
        System.out.print("Nhap ten khach hang: ");
        kh.setHoTen(sc.nextLine());
        System.out.print("Nhap diem tich luy: ");
        kh.setDiemTichLuy(Integer.parseInt(sc.nextLine()));

        // Tao the thanh vien tu dong (co the tu chinh sua sau)
        TheThanhVien the = new TheThanhVien("THE" + (soLuongKhachHang + 1), "Silver", 0.05);
        kh.setTheThanhVien(the);

        danhSachKhachHang[soLuongKhachHang++] = kh;
        System.out.println("Them thanh cong!");
    }

    private void timKiemKhachHang() {
        System.out.print("Nhap ten can tim: ");
        String ten = sc.nextLine().toLowerCase();
        boolean timThay = false;
        for (int i = 0; i < soLuongKhachHang; i++) {
            if (danhSachKhachHang[i].getHoTen().toLowerCase().contains(ten)) {
                System.out.println("Ten: " + danhSachKhachHang[i].getHoTen());
                timThay = true;
            }
        }
        if (!timThay) System.out.println("Khong tim thay khach hang nao!");
    }

    private void traCuuHangMucThe() {
        System.out.print("Nhap ten khach hang: ");
        String ten = sc.nextLine().toLowerCase();
        boolean timThay = false;
        for (int i = 0; i < soLuongKhachHang; i++) {
            if (danhSachKhachHang[i].getHoTen().toLowerCase().contains(ten)) {
                TheThanhVien the = danhSachKhachHang[i].getTheThanhVien();
                if (the != null) the.hienThi();
                else System.out.println("Khach hang chua co the thanh vien!");
                timThay = true;
            }
        }
        if (!timThay) System.out.println("Khong tim thay khach hang nao!");
    }

    // ===== MENU NHAN VIEN =====
    private void menuNhanVien() {
        int chon;
        do {
            System.out.println("=== QUAN LY NHAN VIEN ===");
            System.out.println("1. Xem danh sach nhan vien");
            System.out.println("2. Them nhan vien");
            System.out.println("3. Tim kiem theo ten");
            System.out.println("4. Kiem tra cham cong");
            System.out.println("0. Quay lai");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> xuatDanhSachNhanVien();
                case 2 -> themNhanVien();
                case 3 -> timKiemNhanVien();
                case 4 -> kiemTraChamCong();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void xuatDanhSachNhanVien() {
        if (soLuongNhanVien == 0) {
            System.out.println("Danh sach trong!");
            return;
        }
        for (int i = 0; i < soLuongNhanVien; i++) {
            NhanVien nv = danhSachNhanVien[i];
            nv.hienThiThongTin();
            System.out.println("--------------------");
        }
    }

    private void themNhanVien() {
        if (soLuongNhanVien >= danhSachNhanVien.length) {
            System.out.println("Danh sach day!");
            return;
        }
        NhanVien nv = new NhanVien();
        System.out.print("Nhap ma nhan vien: ");
        nv.setMaNguoiDung(sc.nextLine());
        System.out.print("Nhap ho ten: ");
        nv.setHoTen(sc.nextLine());
        System.out.print("Nhap dia chi: ");
        nv.setDiaChi(sc.nextLine());
        System.out.print("Nhap so dien thoai: ");
        nv.setSoDienThoai(sc.nextLine());
        System.out.print("Nhap chuc vu: ");
        nv.setChucVu(sc.nextLine());
        System.out.print("Nhap luong: ");
        nv.setLuong(Double.parseDouble(sc.nextLine()));

        danhSachNhanVien[soLuongNhanVien++] = nv;
        System.out.println("Them thanh cong!");
    }

    private void timKiemNhanVien() {
        System.out.print("Nhap ten can tim: ");
        String ten = sc.nextLine().toLowerCase();
        boolean timThay = false;
        for (int i = 0; i < soLuongNhanVien; i++) {
            if (danhSachNhanVien[i].getHoTen().toLowerCase().contains(ten)) {
                danhSachNhanVien[i].hienThiThongTin();
                timThay = true;
            }
        }
        if (!timThay) System.out.println("Khong tim thay nhan vien nao!");
    }

    private void kiemTraChamCong() {
        System.out.print("Nhap ten nhan vien: ");
        String ten = sc.nextLine().toLowerCase();
        boolean timThay = false;
        for (int i = 0; i < soLuongChamCong; i++) {
            ChamCong cc = danhSachChamCong[i];
            if (cc.getNhanVien() != null && cc.getNhanVien().getHoTen().toLowerCase().contains(ten)) {
                cc.hienThi();
                timThay = true;
            }
        }
        if (!timThay) System.out.println("Khong co cham cong cho nhan vien nay!");
    }

    // ===== Them chấm công cho nhan vien (co the goi khi cham cong) =====
    public void themChamCong(ChamCong cc) {
        if (soLuongChamCong < danhSachChamCong.length) {
            danhSachChamCong[soLuongChamCong++] = cc;
        }
    }
}
