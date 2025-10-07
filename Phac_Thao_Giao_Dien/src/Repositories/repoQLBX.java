/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositories;

import Model.Model_quanLyBaiXe;
import PTGD.DBConnect1;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author khanh
 */
public class repoQLBX {

    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    private String sql;

    public ArrayList<Model.Model_quanLyBaiXe> getAll() {
        ArrayList<Model.Model_quanLyBaiXe> list_khu = new ArrayList<>();
        sql = "select KhuVuc, MaNV_PhuTrach, SucChua, TongSoXe, SoLuongChoConTrong, TrangThai from KhuVucBaiXe";
        try {
            con = DBConnect1 .getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                String khuVuc;
                String nv;
                int sucChua;
                int tongXe;
                int trong;
                String trangThai;
                khuVuc = rs.getString(1);
                nv = rs.getString(2);
                sucChua = rs.getInt(3);
                tongXe = rs.getInt(4);
                trong = rs.getInt(5);
                trangThai = rs.getString(6);
                Model.Model_quanLyBaiXe m = new Model_quanLyBaiXe(khuVuc, nv, sucChua, tongXe, trong, trangThai);
                list_khu.add(m);
            }
            return list_khu;

        } catch (SQLException e) {
           JOptionPane.showMessageDialog(null, "Lỗi truy vấn dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }finally {
            closeResources();
        }
    }
    
    // Cập nhật tổng số xe trong các khu vực bãi xe
    public void updateParkingAreaData() {
        sql = "UPDATE KhuVucBaiXe " +
                 "SET TongSoXe = (SELECT COUNT(*) " +
                                  "FROM XeRaVao " +
                                  "WHERE KhuVuc = KhuVucBaiXe.KhuVuc AND ThoiGianRa  like 0)";
        try (Connection con = DBConnect1.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.executeUpdate();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi cập nhật số lượng xe: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }
    public void updateTongSoXe() {
    String query = "UPDATE KhuVucBaiXe SET TongSoXe = (SELECT COUNT(*) FROM XeRaVao WHERE KhuVuc = KhuVucBaiXe.KhuVuc)";
    try (Connection con = DBConnect1.getConnection(); 
         Statement stmt = con.createStatement()) {
        stmt.executeUpdate(query);
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Lỗi cập nhật số lượng xe: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
}
    
    public int them(Model_quanLyBaiXe m) {
    sql = "INSERT INTO KhuVucBaiXe (KhuVuc, MaNV_PhuTrach, SucChua, TongSoXe, SoLuongChoConTrong, TrangThai) VALUES (?, ?, ?, ?, ?, ?)";
    try {
        con = DBConnect1.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, m.getKhuVuc());
        ps.setString(2, m.getNv());
        ps.setInt(3, m.getSucChua());
        ps.setInt(4, m.getTongXe());
        ps.setInt(5, m.getTrong());
        ps.setString(6, m.getTrangThai());
        return ps.executeUpdate();
    } catch (SQLException e) {
        if (e.getSQLState().startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
            JOptionPane.showMessageDialog(null, "Lỗi: Mã nhân viên chưa được đăng ký trong quản lý nhân sự!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return 0;
    } finally {
        closeResources();
    }
}
    public int xoa(String id){
        sql = "DELETE FROM KhuVucBaiXe WHERE KhuVuc = ?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareCall(sql);
            ps.setObject(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            if (e.getSQLState().startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
                JOptionPane.showMessageDialog(null, "Lỗi: Mã nhân viên chưa được đăng ký trong quản lý nhân sự!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            return 0;
        }finally {
            closeResources();
        }
    }

public int sua(String khuVuc, Model_quanLyBaiXe m){
    sql = "UPDATE KhuVucBaiXe\n" +
    "SET MaNV_PhuTrach = ?, SucChua = ?, TongSoXe = ?, SoLuongChoConTrong = ?, TrangThai = ?\n" +
    "WHERE KhuVuc = ?;";
    try {
        con = DBConnect1.getConnection();
        ps = con.prepareStatement(sql);
        ps.setObject(1, m.getNv());
        ps.setObject(2, m.getSucChua());
        ps.setObject(3, m.getTongXe());
        ps.setObject(4, m.getTrong());
        ps.setObject(5, m.getTrangThai());
        ps.setObject(6, khuVuc); // Sử dụng khuVuc để xác định bản ghi cần cập nhật
        return ps.executeUpdate();
    } catch (SQLException e) {
        if (e.getSQLState().startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
                JOptionPane.showMessageDialog(null, "Lỗi: Mã Nhân viên chưa được đăng ký trong quản lý nhân sự!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        return 0;
    }finally {
            closeResources();
        }
}

      public ArrayList<Model_quanLyBaiXe> timKiem(String maCanTim){
            ArrayList<Model.Model_quanLyBaiXe> list_khu = new ArrayList<>();
        sql = "select KhuVuc, MaNV_PhuTrach, SucChua, TongSoXe, SoLuongChoConTrong, TrangThai from KhuVucBaiXe where KhuVuc=?";
        try {
            con = DBConnect1 .getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maCanTim);
            rs = ps.executeQuery();
            while (rs.next()) {
                String khuVuc;
                String nv;
                int sucChua;
                int tongXe;
                int trong;
                String trangThai;
                khuVuc = rs.getString(1);
                nv = rs.getString(2);
                sucChua = rs.getInt(3);
                tongXe = rs.getInt(4);
                trong = rs.getInt(5);
                trangThai = rs.getString(6);
                Model.Model_quanLyBaiXe m = new Model_quanLyBaiXe(khuVuc, nv, sucChua, tongXe, trong, trangThai);
                list_khu.add(m);
            }
            return list_khu;

        } catch (SQLException e) {
           JOptionPane.showMessageDialog(null, "Lỗi truy vấn dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        }finally {
            closeResources();
        }
    }    

 private void closeResources() {
    try {
        if (rs != null && !rs.isClosed()) rs.close();
        if (ps != null && !ps.isClosed()) ps.close();
        if (con != null && !con.isClosed()) con.close();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Lỗi đóng tài nguyên: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    }
}
    public void addVehicle(String text, String text0) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    
    
    
}