/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositories;

import Model.model;
import PTGD.DBConnect1;
import java.sql.*;
import java.util.ArrayList;

public class repos {

    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    private String sql;

    public ArrayList<Model.model> getAll() {
        ArrayList<Model.model> list_bx = new ArrayList<>();
        sql = "select MaVe,HoTenKH,SoDienThoai,BienSoXe,LoaiVe,LoaiXe,ViTriDeXe,NgayDangKy,NgayHetHan,DonGia,TienKhachDua,TienTraLai,TrangThai from DangKyVeXe";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                String ma, ten, sdt, biensx, loaiv, ngaydk, ngayhh, khu, trangthai, loaix;
                int dongia, khachd, tral;

                ma = rs.getString(1);
                ten = rs.getString(2);
                sdt = rs.getString(3);
                biensx = rs.getString(4);
                loaiv = rs.getString(5);
                loaix = rs.getString(6);
                khu = rs.getString(7);
                ngaydk = rs.getString(8);
                ngayhh = rs.getString(9);
                dongia = rs.getInt(10);
                khachd = rs.getInt(11);
                tral = rs.getInt(12);
                trangthai = rs.getString(13);
                Model.model m = new model(ma, loaiv, ten, biensx, sdt, ngaydk, ngayhh, khu, trangthai, loaix, dongia, khachd, tral);
                list_bx.add(m);

            }
            return list_bx;

        } catch (Exception e) {
            return null;
        }
    }

    public int them(model m) {
        sql = "insert into DangKyVeXe (MaVe,HoTenKH,SoDienThoai,BienSoXe,LoaiVe,LoaiXe,ViTriDeXe,NgayDangKy,NgayHetHan,DonGia,TienKhachDua,TienTraLai,TrangThai)\n"
                + "values(?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            
            ps.setObject(1, m.getMa());
            ps.setObject(2, m.getTen());
            ps.setObject(3, m.getSdt());
            ps.setObject(4, m.getBiensx());
            ps.setObject(5, m.getLoaiv());
            ps.setObject(6, m.getLoaix());
            ps.setObject(7, m.getKhu());
            ps.setObject(8, m.getNgaydk());
            ps.setObject(9, m.getNgayhh());
            ps.setObject(10, m.getDongia());
            ps.setObject(11, m.getKhachd());
            ps.setObject(12, m.getTral());
            ps.setObject(13, m.getTrangthai());
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }



    public int xoa(String ma) {
        sql = "delete from DangKyVeXe where MaVe=?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, ma);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int sua(String ma, model m) {
        sql = "update DangKyVeXe set HoTenKH=?,SoDienThoai=?,BienSoXe=?,LoaiVe=?,LoaiXe=?,ViTriDeXe=?,NgayDangKy=?,NgayHetHan=?,DonGia=?,TienKhachDua=?,TienTraLai=?,TrangThai=?\n"
                + "where MaVe=?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareCall(sql);

            ps.setObject(1, m.getTen());
            ps.setObject(2, m.getSdt());
            ps.setObject(3, m.getBiensx());
            ps.setObject(4, m.getLoaiv());
            ps.setObject(5, m.getLoaix());
            ps.setObject(6, m.getKhu());
            ps.setObject(7, m.getNgaydk());
            ps.setObject(8, m.getNgayhh());
            ps.setObject(9, m.getDongia());
            ps.setObject(10, m.getKhachd());
            ps.setObject(11, m.getTral());
            ps.setObject(12, m.getTrangthai());
            ps.setObject(13, ma);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }

    }

    public ArrayList<model> timkiem(String macantim) {
        sql = "select MaVe,HoTenKH,SoDienThoai,BienSoXe,LoaiVe,LoaiXe,ViTriDeXe,NgayDangKy,NgayHetHan,DonGia,TienKhachDua,TienTraLai,TrangThai from DangKyVeXe\n"
                + "where MaVe=?";
        ArrayList<model> list_bx = new ArrayList<>();

        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, macantim);//soos1 = ? = tencantim
            rs = ps.executeQuery();//chạy câu lệnh select
            //lấy dl từ rs dang list
            while (rs.next()) {
                String ma, ten, sdt, biensx, loaiv, ngaydk, ngayhh, khu, trangthai, loaix;
                int dongia, khachd, tral;

                ma = rs.getString(1);
                ten = rs.getString(2);
                sdt = rs.getString(3);
                biensx = rs.getString(4);
                loaiv = rs.getString(5);
                loaix = rs.getString(6);
                khu = rs.getString(7);
                ngaydk = rs.getString(8);
                ngayhh = rs.getString(9);
                dongia = rs.getInt(10);
                khachd = rs.getInt(11);
                tral = rs.getInt(12);
                trangthai = rs.getString(13);
                model m = new model(ma, loaiv, ten, biensx, sdt, ngaydk, ngayhh, khu, trangthai, loaix, dongia, khachd, tral);
                list_bx.add(m);

            }//đóng while
            return list_bx;
        } catch (Exception e) {//kết nối thấtbaij

            return null;
        }

    }

    public Model.model checkTrung(String ma_new) {
        sql = "select MaVe,HoTenKH,SoDienThoai,BienSoXe,LoaiVe,LoaiXe,ViTriDeXe,NgayDangKy,NgayHetHan,DonGia,TienKhachDua,TienTraLai,TrangThai from DangKyVeXe\n"
                + "where MaVe=?";
        Model.model m = null;
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, ma_new);
            rs = ps.executeQuery();
            while (rs.next()) {
                String ma, ten, sdt, biensx, loaiv, ngaydk, ngayhh, khu, trangthai, loaix;
                int dongia, khachd, tral;

                ma = rs.getString(1);
                ten = rs.getString(2);
                sdt = rs.getString(3);
                biensx = rs.getString(4);
                loaiv = rs.getString(5);
                loaix = rs.getString(6);
                khu = rs.getString(7);
                ngaydk = rs.getString(8);
                ngayhh = rs.getString(9);
                dongia = rs.getInt(10);
                khachd = rs.getInt(11);
                tral = rs.getInt(12);
                trangthai = rs.getString(13);
                m = new model(ma, loaiv, ten, biensx, sdt, ngaydk, ngayhh, khu, trangthai, loaix, dongia, khachd, tral);
            }
            return m;

        } catch (Exception e) {
            return null;
        }
    }

}
