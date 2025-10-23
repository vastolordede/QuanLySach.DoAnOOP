/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Model.Finance.*;
import Model.Supply.*;
import Model.Order.HoaDon;
import java.time.LocalDate;
import java.util.Scanner;
/**
 *
 * @author ADMIN
 */
public class QuanLyBaoCaoDoanhThuService {
    private Scanner sc = new Scanner(System.in);

    private BaoCaoDoanhThu[] danhSachBaoCao = new BaoCaoDoanhThu[100];
    private int soLuongBaoCao = 0;

    private HoaDon[] danhSachHoaDon = new HoaDon[100];
    private int soLuongHoaDon = 0;

    private PhuongThucThanhToan[] danhSachPTTT = new PhuongThucThanhToan[50];
    private int soLuongPTTT = 0;

    private SoQuy[] danhSachSoQuy = new SoQuy[50];
    private int soLuongSoQuy = 0;

    private NhaCungCap[] danhSachNCC = new NhaCungCap[50];
    private int soLuongNCC = 0;

    public void menu() {
        int chon;
        do {
            System.out.println("\n===== QUAN LY TAI CHINH VA BAO CAO =====");
            System.out.println("1. Quan ly bao cao doanh thu");
            System.out.println("2. Quan ly hoa don");
            System.out.println("3. Quan ly phuong thuc thanh toan");
            System.out.println("4. Quan ly so quy");
            System.out.println("5. Quan ly nha cung cap");
            System.out.println("0. Thoat");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());

            switch (chon) {
                case 1 -> menuBaoCaoDoanhThu();
                case 2 -> menuHoaDon();
                case 3 -> menuPhuongThucThanhToan();
                case 4 -> menuSoQuy();
                case 5 -> menuNhaCungCap();
                case 0 -> System.out.println("Thoat chuong trinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    // ===================== BAO CAO DOANH THU =====================
    private void menuBaoCaoDoanhThu() {
        int chon;
        do {
            System.out.println("\n--- Quan ly bao cao doanh thu ---");
            System.out.println("1. Xem danh sach bao cao");
            System.out.println("2. Them bao cao moi");
            System.out.println("3. Tong doanh thu tat ca bao cao");
            System.out.println("0. Quay lai");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> xuatDanhSachBaoCao();
                case 2 -> themBaoCao();
                case 3 -> tongDoanhThuBaoCao();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void xuatDanhSachBaoCao() {
        if (soLuongBaoCao == 0) System.out.println("Danh sach trong!");
        else {
            for (int i = 0; i < soLuongBaoCao; i++) danhSachBaoCao[i].hienThi();
        }
    }

    private void themBaoCao() {
        if (soLuongBaoCao >= danhSachBaoCao.length) { System.out.println("Danh sach day!"); return; }

        System.out.print("Nhap ma bao cao: ");
        String ma = sc.nextLine();
        System.out.print("Nhap ngay bat dau (yyyy-MM-dd): ");
        LocalDate tu = LocalDate.parse(sc.nextLine());
        System.out.print("Nhap ngay ket thuc (yyyy-MM-dd): ");
        LocalDate den = LocalDate.parse(sc.nextLine());
        System.out.print("Nhap tong doanh thu: ");
        double tong = Double.parseDouble(sc.nextLine());

        danhSachBaoCao[soLuongBaoCao++] = new BaoCaoDoanhThu(ma, tu, den, tong);
        System.out.println("Them bao cao thanh cong!");
    }

    private void tongDoanhThuBaoCao() {
        double tong = 0;
        for (int i = 0; i < soLuongBaoCao; i++) tong += danhSachBaoCao[i].getTongDoanhThu();
        System.out.println("Tong doanh thu tat ca bao cao: " + tong);
    }

    // ===================== HOA DON =====================
    private void menuHoaDon() {
        int chon;
        do {
            System.out.println("\n--- Quan ly hoa don ---");
            System.out.println("1. Xem danh sach hoa don");
            System.out.println("2. Them hoa don moi");
            System.out.println("0. Quay lai");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> xuatDanhSachHoaDon();
                case 2 -> themHoaDon();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void xuatDanhSachHoaDon() {
        if (soLuongHoaDon == 0) System.out.println("Danh sach hoa don trong!");
        else {
            for (int i = 0; i < soLuongHoaDon; i++) danhSachHoaDon[i].hienThi();
        }
    }

    private void themHoaDon() {
        if (soLuongHoaDon >= danhSachHoaDon.length) { System.out.println("Danh sach day!"); return; }

        System.out.print("Nhap ma hoa don: ");
        String ma = sc.nextLine();
        LocalDate ngayLap = LocalDate.now(); // hoac nhap tu ban phim
        danhSachHoaDon[soLuongHoaDon++] = new HoaDon(ma, ngayLap, null, 50);
        System.out.println("Them hoa don thanh cong!");
    }

    // ===================== PHUONG THUC THANH TOAN =====================
    private void menuPhuongThucThanhToan() {
        int chon;
        do {
            System.out.println("\n--- Quan ly phuong thuc thanh toan ---");
            System.out.println("1. Xem danh sach");
            System.out.println("2. Them moi");
            System.out.println("0. Quay lai");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> xuatDanhSachPTTT();
                case 2 -> themPTTT();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void xuatDanhSachPTTT() {
        if (soLuongPTTT == 0) System.out.println("Danh sach trong!");
        else {
            for (int i = 0; i < soLuongPTTT; i++) danhSachPTTT[i].hienThi();
        }
    }

    private void themPTTT() {
        if (soLuongPTTT >= danhSachPTTT.length) { System.out.println("Danh sach day!"); return; }

        PhuongThucThanhToan pt = new PhuongThucThanhToan();
        System.out.print("Nhap ma phuong thuc: "); pt.setMaPhuongThuc(sc.nextLine());
        System.out.print("Nhap ten phuong thuc: "); pt.setTenPhuongThuc(sc.nextLine());
        danhSachPTTT[soLuongPTTT++] = pt;
        System.out.println("Them phuong thuc thanh cong!");
    }

    // ===================== SO QUY =====================
    private void menuSoQuy() {
        int chon;
        do {
            System.out.println("\n--- Quan ly so quy ---");
            System.out.println("1. Xem danh sach");
            System.out.println("2. Them moi");
            System.out.println("0. Quay lai");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> xuatDanhSachSoQuy();
                case 2 -> themSoQuy();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void xuatDanhSachSoQuy() {
        if (soLuongSoQuy == 0) System.out.println("Danh sach trong!");
        else {
            for (int i = 0; i < soLuongSoQuy; i++) danhSachSoQuy[i].hienThi();
        }
    }

    private void themSoQuy() {
        if (soLuongSoQuy >= danhSachSoQuy.length) { System.out.println("Danh sach day!"); return; }

        SoQuy sq = new SoQuy();
        System.out.print("Nhap ma so quy: "); sq.setMaSoQuy(sc.nextLine());
        System.out.print("Nhap so du: "); sq.setSoDu(Double.parseDouble(sc.nextLine()));
        danhSachSoQuy[soLuongSoQuy++] = sq;
        System.out.println("Them so quy thanh cong!");
    }

    // ===================== NHA CUNG CAP =====================
    private void menuNhaCungCap() {
        int chon;
        do {
            System.out.println("\n--- Quan ly nha cung cap ---");
            System.out.println("1. Xem danh sach");
            System.out.println("2. Them moi");
            System.out.println("0. Quay lai");
            System.out.print("Chon chuc nang: ");
            chon = Integer.parseInt(sc.nextLine());
            switch (chon) {
                case 1 -> xuatDanhSachNCC();
                case 2 -> themNCC();
                case 0 -> System.out.println("Quay lai menu chinh...");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (chon != 0);
    }

    private void xuatDanhSachNCC() {
        if (soLuongNCC == 0) System.out.println("Danh sach trong!");
        else {
            for (int i = 0; i < soLuongNCC; i++) {
                System.out.println("Ma NCC: " + danhSachNCC[i].getMaNcc() 
                                 + ", Ten: " + danhSachNCC[i].getTenNcc()
                                 + ", SDT: " + danhSachNCC[i].getSoDienThoai());
            }
        }
    }

    private void themNCC() {
        if (soLuongNCC >= danhSachNCC.length) { System.out.println("Danh sach day!"); return; }

        NhaCungCap ncc = new NhaCungCap();
        System.out.print("Nhap ma NCC: "); ncc.setMaNcc(sc.nextLine());
        System.out.print("Nhap ten NCC: "); ncc.setTenNcc(sc.nextLine());
        System.out.print("Nhap so dien thoai: "); ncc.setSoDienThoai(sc.nextLine());
        danhSachNCC[soLuongNCC++] = ncc;
        System.out.println("Them nha cung cap thanh cong!");
    }
}