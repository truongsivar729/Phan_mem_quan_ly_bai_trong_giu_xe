/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositories;

import PTGD.DBConnect1;
import Model.model_raVao;
import java.util.Date;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.JOptionPane;

/**
 *
 * @author khanh
 */
public class repoRaVao {

    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    private String sql = null;

    public ArrayList<model_raVao> getAll() {
        ArrayList<model_raVao> list_ra = new ArrayList<>();
        sql = "SELECT MaVe,KhuVuc, BienSoXe, LoaiVe, ThoiGianVao, ThoiGianRa,DonGia  FROM XeRaVao";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                String ma;
                String thoiGianVao;
                String thoiGianRa;
                String loaiVe;
                String bienSoXe;
                String KhuVuc;
                String DonGia;

                ma = rs.getString(1);
                KhuVuc  = rs.getString(2);
                bienSoXe = rs.getString(3);
                loaiVe = rs.getString(4);
                thoiGianVao = rs.getString(5);
                thoiGianRa = rs.getString(6);
                DonGia = rs.getString(7);
                
                Model.model_raVao ra = new model_raVao(ma, KhuVuc, bienSoXe, loaiVe, thoiGianVao, thoiGianRa,DonGia);
                list_ra.add(ra);
            }
            return list_ra;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Lỗi truy vấn dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        } finally {
            closeResources();
        }
    }
    public void addVehicle(String maVe, String khuVuc) {
    try {
        con = DBConnect1.getConnection();

        // Kiểm tra xem mã vé đã được sử dụng để vào và chưa ra khỏi khu vực chưa
        String checkSql = "SELECT COUNT(*) FROM XeRaVao WHERE MaVe = ? AND ThoiGianRa IS NULL";
        ps = con.prepareStatement(checkSql);
        ps.setString(1, maVe);
        rs = ps.executeQuery();

        if (rs.next() && rs.getInt(1) > 0) {
            JOptionPane.showMessageDialog(null, "Mã Vé đã được sử dụng để vào và chưa ra! Không thể cho phép xe khác vào với mã vé này.", "Lỗi", JOptionPane.ERROR_MESSAGE);
            return; // Không thực hiện thêm vé mới
        }

        // Thực hiện thêm xe mới
        sql = "INSERT INTO XeRaVao (MaVe, KhuVuc, ThoiGianVao) VALUES (?, ?, GETDATE())";
        ps = con.prepareStatement(sql);
        ps.setString(1, maVe);
        ps.setString(2, khuVuc);
        ps.executeUpdate();

        // Cập nhật số lượng xe trong khu vực
        updateParkingAreaData();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Lỗi thêm xe: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    } finally {
        closeResources();
    }
}
    public void updateParkingAreaData() {
    String sql = "UPDATE KhuVucBaiXe SET TongSoXe = (SELECT COUNT(*) FROM XeRaVao WHERE KhuVuc = KhuVucBaiXe.KhuVuc) GROUP BY KhuVuc";
    try {
        con = DBConnect1.getConnection();
        ps = con.prepareStatement(sql);
        ps.executeUpdate();
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Lỗi cập nhật số lượng xe: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    } finally {
        closeResources();
    }
}
    public void removeVehicle(String maVe) {
    try {
        con = DBConnect1.getConnection();

        // Cập nhật thời gian ra của xe
        String sql = "UPDATE XeRaVao SET ThoiGianRa = GETDATE() WHERE MaVe = ? AND ThoiGianRa IS NULL";
        ps = con.prepareStatement(sql);
        ps.setString(1, maVe);
        ps.executeUpdate();

        // Cập nhật số lượng xe trong khu vực
        updateParkingAreaData();

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Lỗi thêm xe ra: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    } finally {
        closeResources();
    }
}

public int them(model_raVao m) {
    Connection con = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    boolean isValid = true;
    boolean isExisting = false; // Biến để kiểm tra nếu mã vé đã tồn tại trong bảng XeRaVao
    String checkSql;
    String sql;

    try {
        con = DBConnect1.getConnection();

        // Kiểm tra nếu loại vé là "Vé tháng" hoặc "Vé năm"
        if (m.getLoaiVe().equals("Vé tháng") || m.getLoaiVe().equals("Vé năm")) {
            // Kiểm tra mã vé trong bảng DangKyVeXe
            checkSql = "SELECT COUNT(*) FROM DangKyVeXe WHERE MaVe = ?";
            ps = con.prepareStatement(checkSql);
            ps.setObject(1, m.getMa());
            rs = ps.executeQuery();

            if (rs.next() && rs.getInt(1) == 0) {
                isValid = false;
                JOptionPane.showMessageDialog(null, "Mã Vé chưa được đăng ký trong quản lý vé xe!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        }

        // Kiểm tra nếu mã vé đã tồn tại trong bảng XeRaVao và chưa ra
        if (isValid) {
            checkSql = "SELECT COUNT(*) FROM XeRaVao WHERE MaVe = ? AND ThoiGianRa = 'XE CHƯA RA'";
            ps = con.prepareStatement(checkSql);
            ps.setObject(1, m.getMa());
            rs = ps.executeQuery();

            if (rs.next() && rs.getInt(1) > 0) {
                isExisting = true;
                JOptionPane.showMessageDialog(null, "Mã Vé đã tồn tại và xe chưa ra! Cần cập nhật thông tin ra cho vé này.", "Lỗi", JOptionPane.ERROR_MESSAGE);
                return 0; // Dừng thực hiện nếu mã vé đã tồn tại
            }
        }

        // Nếu mã vé chưa tồn tại hoặc đã ra, thực hiện thêm mới
        if (isValid && !isExisting) {
            sql = "INSERT INTO XeRaVao(MaVe, KhuVuc, BienSoXe, LoaiVe, ThoiGianVao, ThoiGianRa, DonGia) VALUES (?, ?, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(sql);
            ps.setObject(1, m.getMa());
            ps.setObject(2, m.getKhuvuc());
            ps.setObject(3, m.getBienSoXe());
            ps.setObject(4, m.getLoaiVe());
            ps.setObject(5, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date())); // Hoặc format phù hợp với định dạng ngày của bạn
            ps.setObject(6, "0");
            ps.setObject(7, m.getDonGia());
            return ps.executeUpdate();
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
    } finally {
        closeResources();
    }

    return 0;
}
   public int sua(String maVeChoRa, model_raVao m) {
    Connection con = null;
    PreparedStatement ps = null;
    sql = "UPDATE XeRaVao SET KhuVuc = ?, BienSoXe = ?, LoaiVe = ?, ThoiGianRa = ?, DonGia = ? WHERE MaVe = ?";

    try {
        con = DBConnect1.getConnection();
        ps = con.prepareStatement(sql);
        ps.setString(1, m.getKhuvuc());
        ps.setString(2, m.getBienSoXe());
        ps.setString(3, m.getLoaiVe());
        ps.setString(4, new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        ps.setString(5, m.getDonGia());
        ps.setString(6, maVeChoRa);
        return ps.executeUpdate();
    } catch (SQLException e) {
        String sqlState = e.getSQLState();
        if (sqlState != null && sqlState.startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
            JOptionPane.showMessageDialog(null, "Lỗi: Mã Vé chưa được đăng ký trong quản lý vé xe!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
        return 0;
    } finally {
        closeResources();
    }
}

    public ArrayList<model_raVao> timKiem(String maCanTim) {
        sql = "SELECT MaVe,KhuVuc, BienSoXe, LoaiVe, ThoiGianVao, ThoiGianRa,DonGia  FROM XeRaVao WHERE MaVe=?";
        ArrayList<model_raVao> list_ra = new ArrayList<>();
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maCanTim);
            rs = ps.executeQuery();
            while (rs.next()) {
                String ma;
                String thoiGianVao;
                String thoiGianRa;
                String loaiVe;
                String bienSoXe;
                String KhuVuc;
                String DonGia;

                ma = rs.getString(1);
                KhuVuc  = rs.getString(2);
                bienSoXe = rs.getString(3);
                loaiVe = rs.getString(4);
                thoiGianVao = rs.getString(5);
                thoiGianRa = rs.getString(6);
                DonGia = rs.getString(7);
                
                Model.model_raVao ra = new model_raVao(ma, KhuVuc, bienSoXe, loaiVe, thoiGianVao, thoiGianRa,DonGia);
                list_ra.add(ra);
            }
            return list_ra;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi truy vấn dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        } finally {
            closeResources();
        }
    }
    
    public ArrayList<model_raVao> timKiem1(String maCanTim) {
        sql = "SELECT MaVe,KhuVuc, BienSoXe, LoaiVe, ThoiGianVao, ThoiGianRa,DonGia  FROM XeRaVao WHERE MaVe=? AND ThoiGianRa = '0'";
        ArrayList<model_raVao> list_ra = new ArrayList<>();
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maCanTim);
            rs = ps.executeQuery();
            while (rs.next()) {
                String ma;
                String thoiGianVao;
                String thoiGianRa;
                String loaiVe;
                String bienSoXe;
                String KhuVuc;
                String DonGia;

                ma = rs.getString(1);
                KhuVuc  = rs.getString(2);
                bienSoXe = rs.getString(3);
                loaiVe = rs.getString(4);
                thoiGianVao = rs.getString(5);
                thoiGianRa = rs.getString(6);
                DonGia = rs.getString(7);
                
                Model.model_raVao ra = new model_raVao(ma, KhuVuc, bienSoXe, loaiVe, thoiGianVao, thoiGianRa,DonGia);
                list_ra.add(ra);
            }
            return list_ra;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Lỗi truy vấn dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            return null;
        } finally {
            closeResources();
        }
    }

    public int xoa(String maCanXoa) {
        sql = "DELETE FROM XeRaVao WHERE MaVe = ?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maCanXoa);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

  private void closeResources() {
    try {
        if (rs != null) rs.close();
        if (ps != null) ps.close();
        if (con != null) con.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
  }
}
