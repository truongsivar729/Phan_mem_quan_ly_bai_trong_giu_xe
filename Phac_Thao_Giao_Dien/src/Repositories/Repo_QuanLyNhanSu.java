/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositories;

import Model.Model_QuanLyNhanSu;
import PTGD.DBConnect1;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author trann
 */
public class Repo_QuanLyNhanSu {

    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    private String sql;

    public ArrayList<Model.Model_QuanLyNhanSu> getAll() {
        ArrayList<Model.Model_QuanLyNhanSu> list_nhanVien = new ArrayList<>();
        sql = "SELECT MaNV,HoTen,NgaySinh,GioiTinh,SoDienThoai,DiaChi,Email,VaiTro,NgayBatDauLam,TenDangNhap,matKhau,TrangThai,AnhNV FROM NhanVien";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                String maNv, hoTen, ngaySinh, gioiTinh, soDienThoai, diaChi, email, viTri, ngayBatDauLam, tenDangNhap, matKhau, trangThai, anhNV;
                maNv = rs.getString(1);
                hoTen = rs.getString(2);
                ngaySinh = rs.getString(3);
                gioiTinh = rs.getString(4);
                soDienThoai = rs.getString(5);
                diaChi = rs.getString(6);
                email = rs.getString(7);
                viTri = rs.getString(8);
                ngayBatDauLam = rs.getString(9);
                tenDangNhap = rs.getString(10);
                matKhau = rs.getString(11);
                trangThai = rs.getString(12);
                anhNV = rs.getString(13);
                Model.Model_QuanLyNhanSu nv = new Model_QuanLyNhanSu(maNv, hoTen, ngaySinh, gioiTinh, soDienThoai, diaChi, email, viTri, ngayBatDauLam, tenDangNhap, matKhau, trangThai, anhNV);

                list_nhanVien.add(nv);
            }
            return list_nhanVien;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Model.Model_QuanLyNhanSu checkTrung(String maNvMoi) {
        ArrayList<Model.Model_QuanLyNhanSu> list_nhanVien = new ArrayList<>();
        sql = "SELECT MaNV,HoTen,NgaySinh,GioiTinh,SoDienThoai,DiaChi,Email,VaiTro,NgayBatDauLam,TenDangNhap,matKhau,TrangThai,AnhNV FROM NhanVien WHERE MaNV = ?";
        Model.Model_QuanLyNhanSu nv = null;
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maNvMoi);
            rs = ps.executeQuery();
            while (rs.next()) {
                String maNv, hoTen, ngaySinh, gioiTinh, soDienThoai, diaChi, email, viTri, ngayBatDauLam, tenDangNhap, matKhau, trangThai, anhNV;
                maNv = rs.getString(1);
                hoTen = rs.getString(2);
                ngaySinh = rs.getString(3);
                gioiTinh = rs.getString(4);
                soDienThoai = rs.getString(5);
                diaChi = rs.getString(6);
                email = rs.getString(7);
                viTri = rs.getString(8);
                ngayBatDauLam = rs.getString(9);
                tenDangNhap = rs.getString(10);
                matKhau = rs.getString(11);
                trangThai = rs.getString(12);
                anhNV = rs.getString(13);
                nv = new Model.Model_QuanLyNhanSu(maNv, hoTen, ngaySinh, gioiTinh, soDienThoai, diaChi, email, viTri, ngayBatDauLam, tenDangNhap, matKhau, trangThai, anhNV);
            }
            return nv;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public int them(Model.Model_QuanLyNhanSu nv) {
        sql = "INSERT INTO NhanVien(MaNV,HoTen,NgaySinh,GioiTinh,SoDienThoai,DiaChi,Email,VaiTro,NgayBatDauLam,TenDangNhap,matKhau,TrangThai,AnhNV)\n"
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);

            ps.setObject(1, nv.getMaNv());
            ps.setObject(2, nv.getHoten());
            ps.setObject(3, nv.getNgaySinh());
            ps.setObject(4, nv.getGioiTinh());
            ps.setObject(5, nv.getSoDienThoai());
            ps.setObject(6, nv.getDiaChi());
            ps.setObject(7, nv.getEmail());
            ps.setObject(8, nv.getVaiTro());
            ps.setObject(9, nv.getNgayBatDauLam());
            ps.setObject(10, nv.getTenDangNhap());
            ps.setObject(11, nv.getMatKhau());
            ps.setObject(12, nv.getTrangThai());
            ps.setObject(13, nv.getAnhNV());

            return ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

//
    public int sua(String maNv, Model.Model_QuanLyNhanSu nv) {
        sql = "UPDATE NhanVien SET HoTen =?,NgaySinh=?,GioiTinh=?,SoDienThoai=?,DiaChi=?,Email=?,VaiTro=?,NgayBatDauLam=?,TenDangNhap=?,matKhau=?,TrangThai=?,AnhNV=? WHERE MaNV =?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);

            ps.setObject(1, nv.getHoten());
            ps.setObject(2, nv.getNgaySinh());
            ps.setObject(3, nv.getGioiTinh());
            ps.setObject(4, nv.getSoDienThoai());
            ps.setObject(5, nv.getDiaChi());
            ps.setObject(6, nv.getEmail());
            ps.setObject(7, nv.getVaiTro());
            ps.setObject(8, nv.getNgayBatDauLam());
            ps.setObject(9, nv.getTenDangNhap());
            ps.setObject(10, nv.getMatKhau());
            ps.setObject(11, nv.getTrangThai());
            ps.setObject(12, nv.getAnhNV());
            ps.setObject(13, maNv);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
//

    public ArrayList<Model.Model_QuanLyNhanSu> timKiem(String maNVCT) {
        ArrayList<Model.Model_QuanLyNhanSu> list_nhanVien = new ArrayList<>();
        sql = "SELECT MaNV,HoTen,NgaySinh,GioiTinh,SoDienThoai,DiaChi,Email,VaiTro,NgayBatDauLam,TenDangNhap,matKhau,TrangThai,AnhNV FROM NhanVien WHERE MaNV = ?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maNVCT);
            rs = ps.executeQuery();
            while (rs.next()) {
                String maNv, hoTen, ngaySinh, gioiTinh, soDienThoai, diaChi, email, viTri, ngayBatDauLam, tenDangNhap, matKhau, trangThai, anhNV;
                maNv = rs.getString(1);
                hoTen = rs.getString(2);
                ngaySinh = rs.getString(3);
                gioiTinh = rs.getString(4);
                soDienThoai = rs.getString(5);
                diaChi = rs.getString(6);
                email = rs.getString(7);
                viTri = rs.getString(8);
                ngayBatDauLam = rs.getString(9);
                tenDangNhap = rs.getString(10);
                matKhau = rs.getString(11);
                trangThai = rs.getString(12);
                anhNV = rs.getString(13);
                Model.Model_QuanLyNhanSu nv = new Model.Model_QuanLyNhanSu(maNv, hoTen, ngaySinh, gioiTinh, soDienThoai, diaChi, email, viTri, ngayBatDauLam, tenDangNhap, matKhau, trangThai, anhNV);

                list_nhanVien.add(nv);
            }
            return list_nhanVien;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public int xoa(String maNvPt) {
        sql = "DELETE FROM NhanVien WHERE MaNV =?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maNvPt);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

}
