/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositories;

import Model.Model_QuanLyHoaDon;
import PTGD.DBConnect1;
import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author trann
 */
public class Repo_QuanLyHoaDon {

    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    private String sql;

    public ArrayList<Model_QuanLyHoaDon> getAll() {
        ArrayList<Model_QuanLyHoaDon> list_hoaDon = new ArrayList<>();
        sql = "select MaVe,HoTenKH,BienSoXe,LoaiVe,NgayDangKy,NgayHetHan,DonGia,TrangThai from DangKyVeXe";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                String maVe, hoTenKh, bienSo, loaiXe, ngayDangKi, ngayHetHan, trangThai;
                float donGia;
                maVe = rs.getString(1);
                hoTenKh = rs.getString(2);
                bienSo = rs.getString(3);
                loaiXe = rs.getString(4);
                ngayDangKi = rs.getString(5);
                ngayHetHan = rs.getString(6);
                donGia = rs.getFloat(7);
                trangThai = rs.getString(8);

                Model.Model_QuanLyHoaDon hd = new Model_QuanLyHoaDon(maVe, hoTenKh, bienSo, loaiXe, ngayDangKi, ngayHetHan, donGia, trangThai);
                list_hoaDon.add(hd);
            }
            return list_hoaDon;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }

    public ArrayList<Model_QuanLyHoaDon> timKiem(String maCanTim) {
        ArrayList<Model_QuanLyHoaDon> list_hoaDon = new ArrayList<>();
        sql = "select MaVe,HoTenKH,BienSoXe,LoaiVe,NgayDangKy,NgayHetHan,DonGia,TrangThai from DangKyVeXe where MaVe = ?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maCanTim);
            rs = ps.executeQuery();
            while (rs.next()) {
                String maVe, hoTenKh, bienSo, loaiXe, ngayDangKi, ngayHetHan, trangThai;
                float donGia;
                maVe = rs.getString(1);
                hoTenKh = rs.getString(2);
                bienSo = rs.getString(3);
                loaiXe = rs.getString(4);
                ngayDangKi = rs.getString(5);
                ngayHetHan = rs.getString(6);
                donGia = rs.getFloat(7);
                trangThai = rs.getString(8);

                Model_QuanLyHoaDon hd = new Model_QuanLyHoaDon(maVe, hoTenKh, bienSo, loaiXe, ngayDangKi, ngayHetHan, donGia, trangThai);
                list_hoaDon.add(hd);
            }
            return list_hoaDon;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }

    }
}
