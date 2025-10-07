/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositories;

import Model.Model_quanLyDoanhThu;
import PTGD.DBConnect1;
import java.sql.*;
import java.util.ArrayList;
import java.util.Calendar;
import javax.swing.JOptionPane;

/**
 *
 * @author Lenovo
 */
public class repoQLDT {

    private Connection con = null;
    private PreparedStatement ps = null;
    private ResultSet rs = null;
    private String sql;

    public ArrayList<Model_quanLyDoanhThu> getAll() {
        ArrayList<Model_quanLyDoanhThu> list_DT = new ArrayList<>();
        sql = "select IDDoanhThu,LoaiVe,Nam,KhuVuc,TongSoVeBanRa,TongDoanhThu, LoaiXe from DoanhThu";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                String IDDoanhThu;
                String loaiVe;
                Date nam;
                String khuVuc;
                int tongSoVeBanRa;
                int tongDoanhThu;
                String loaiXe;

                IDDoanhThu = rs.getString(1);
                loaiVe = rs.getString(2);
                nam = rs.getDate(3);
                khuVuc = rs.getString(4);
                tongSoVeBanRa = rs.getInt(5);
                tongDoanhThu = rs.getInt(6);
                loaiXe = rs.getString(7);
                Model_quanLyDoanhThu DT = new Model_quanLyDoanhThu(IDDoanhThu, loaiVe, nam, khuVuc, tongSoVeBanRa, tongDoanhThu, loaiXe);
                list_DT.add(DT);
            }
            return list_DT;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public int save(Model_quanLyDoanhThu DT) {
        sql = "INSERT INTO DoanhThu(IDDoanhThu,LoaiVe,Nam, KhuVuc, LoaiXe)\n"
                + "		VALUES (?,?,?,?,?)";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, DT.getIDDoanhThu());
            ps.setObject(2, DT.getLoaiVe());
            ps.setObject(3, DT.getNam());
            ps.setObject(4, DT.getKhuVuc());
            ps.setObject(5, DT.getLoaiXe());
            //ps.setObject(6, DT.getTongSoVeBanRa());
            //ps.setObject(7, DT.getTongDoanhThu());
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

//fix giá của loại vé, fix: ngày, fix2: tháng, fix3: năm
    public int fixa1(Model_quanLyDoanhThu DT) {

        sql = "UPDATE DoanhThu\n"
                + "SET TongDoanhThu = TongSoVeBanRa * 3000 where LoaiVe = 'Vé Ngày' AND KhuVuc = N'A1'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }

    }

    public int fixa2(Model_quanLyDoanhThu DT) {

        sql = "UPDATE DoanhThu\n"
                + "SET TongDoanhThu = TongSoVeBanRa * 3000 where LoaiVe = 'Vé Ngày' AND KhuVuc = N'A2'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }

    }

    public int fixa3(Model_quanLyDoanhThu DT) {

        sql = "UPDATE DoanhThu\n"
                + "SET TongDoanhThu = TongSoVeBanRa * 3000 where LoaiVe = N'Vé Ngày' AND KhuVuc = N'A3'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }

    }

    public int fix2(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongDoanhThu = TongSoVeBanRa * 70000 where LoaiVe = N'Vé Tháng' and LoaiXe = N'Xe Máy'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int fix3(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongDoanhThu = TongSoVeBanRa * 50000 where LoaiVe = N'Vé Tháng' and LoaiXe = N'Xe Đạp' ";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    //xe đieenj
    public int fix4(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongDoanhThu = TongSoVeBanRa * 120000 where LoaiVe = N'Vé Tháng' and LoaiXe = N'Xe Điện'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    //update số lượng vé sau khi ấn: count: ngày, count2: tháng, count3: năm của khu a1, các khu tiếp theo sẽ là coun2t, coun3t.
//ve ngày
    public int count(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "         				FROM XeRaVao\n"
                + "          				WHERE LoaiVe = N'Vé ngày' \n"
                + "				   and MONTH(ThoiGianVao) = ? \n"
                + "				   AND  YEAR(ThoiGianVao) = ?)\n"
                + "                where LoaiVe = N'Vé Ngày' AND KhuVuc = N'A1' and MONTH(NAM) = ? AND  YEAR(NAM) = ?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

   public int count2(Model_quanLyDoanhThu DT) {
    String sql = "UPDATE DoanhThu\n"
            + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
            + "                     FROM XeRaVao\n"
            + "                     WHERE LoaiVe = N'Vé ngày'\n"
            + "                     AND MONTH(ThoiGianVao) = ?\n"
            + "                     AND YEAR(ThoiGianVao) = ?)\n"
            + "WHERE LoaiVe = N'Vé Ngày' AND KhuVuc = N'A2' AND MONTH(NAM) = ? AND YEAR(NAM) = ?";
    try {
        con = DBConnect1.getConnection();
        ps = con.prepareStatement(sql);

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(DT.getNam());
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH) + 1; // Lưu ý: Tháng trong Java bắt đầu từ 0

        // Thiết lập tham số cho tháng và năm
        ps.setInt(1, month); // Tháng của ThoiGianRa
        ps.setInt(2, year);  // Năm của ThoiGianRa
        ps.setInt(3, month); // Tháng của NAM
        ps.setInt(4, year);  // Năm của NAM

        return ps.executeUpdate();
    } catch (Exception e) {
        e.printStackTrace();
        return 0;
    }
}

    public int count3(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "         				FROM XeRaVao\n"
                + "          				WHERE LoaiVe = N'Vé ngày' \n"
                + "				   and MONTH(ThoiGianVao) = ? \n"
                + "				   AND  YEAR(ThoiGianVao) = ?)\n"
                + "                where LoaiVe = N'Vé Ngày' AND KhuVuc = N'A3' and MONTH(NAM) = ? AND  YEAR(NAM) = ?";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
//vé tháng

    public int countA1tm(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "FROM DangKyVeXe\n"
                + "  WHERE TrangThai = N'Đã thanh toán'\n"
                + "             AND ViTriDeXe = 'A1'\n"
                + "              AND LoaiVe = N'Vé Tháng'\n"
                + "			   AND LoaiXe = N'Xe Máy'\n"
                + "				   AND  MONTH(NgayDangKy) = ?\n"
                + "				  and YEAR(NgayDangKy) = ?)\n"
                + "where LoaiVe = N'Vé Tháng' AND KhuVuc = 'A1' AND MONTH(NAM) = ? AND YEAR(NAM) = ? AND LoaiXe = N'Xe Máy'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int countA3tm(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "FROM DangKyVeXe\n"
                + "  WHERE TrangThai = N'Đã thanh toán'\n"
                + "             AND ViTriDeXe = 'A3'\n"
                + "              AND LoaiVe = N'Vé Tháng'\n"
                + "			   AND LoaiXe = N'Xe Máy'\n"
                + "				   AND  MONTH(NgayDangKy) = ?\n"
                + "				  and YEAR(NgayDangKy) = ?)\n"
                + "where LoaiVe = N'Vé Tháng' AND KhuVuc = 'A3' AND MONTH(NAM) = ? AND YEAR(NAM) = ? AND LoaiXe = N'Xe Máy'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int countA2tm(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "FROM DangKyVeXe\n"
                + "  WHERE TrangThai = N'Đã thanh toán'\n"
                + "             AND ViTriDeXe = 'A2'\n"
                + "              AND LoaiVe = N'Vé Tháng'\n"
                + "			   AND LoaiXe = N'Xe Máy'\n"
                + "				   AND  MONTH(NgayDangKy) = ?\n"
                + "				  and YEAR(NgayDangKy) = ?)\n"
                + "where LoaiVe = N'Vé Tháng' AND KhuVuc = 'A2' AND MONTH(NAM) = ? AND YEAR(NAM) = ? AND LoaiXe = N'Xe Máy'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int countA1td(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "FROM DangKyVeXe\n"
                + "  WHERE TrangThai = N'Đã thanh toán'\n"
                + "             AND ViTriDeXe = 'A1'\n"
                + "              AND LoaiVe = N'Vé Tháng'\n"
                + "			   AND LoaiXe = N'Xe Đạp'\n"
                + "				   AND  MONTH(NgayDangKy) = ?\n"
                + "				  and YEAR(NgayDangKy) = ?)\n"
                + "where LoaiVe = N'Vé Tháng' AND KhuVuc = 'A1' AND MONTH(NAM) = ? AND YEAR(NAM) = ? AND LoaiXe = N'Xe Đạp'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int countA2td(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "FROM DangKyVeXe\n"
                + "  WHERE TrangThai = N'Đã thanh toán'\n"
                + "             AND ViTriDeXe = 'A2'\n"
                + "              AND LoaiVe = N'Vé Tháng'\n"
                + "			   AND LoaiXe = N'Xe Đạp'\n"
                + "				   AND  MONTH(NgayDangKy) = ?\n"
                + "				  and YEAR(NgayDangKy) = ?)\n"
                + "where LoaiVe = N'Vé Tháng' AND KhuVuc = 'A2' AND MONTH(NAM) = ? AND YEAR(NAM) = ? AND LoaiXe = N'Xe Đạp'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int countA3td(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "FROM DangKyVeXe\n"
                + "  WHERE TrangThai = N'Đã thanh toán'\n"
                + "             AND ViTriDeXe = 'A3'\n"
                + "              AND LoaiVe = N'Vé Tháng'\n"
                + "			   AND LoaiXe = N'Xe Đạp'\n"
                + "				   AND  MONTH(NgayDangKy) = ?\n"
                + "				  and YEAR(NgayDangKy) = ?)\n"
                + "where LoaiVe = N'Vé Tháng' AND KhuVuc = 'A3' AND MONTH(NAM) = ? AND YEAR(NAM) = ? AND LoaiXe = N'Xe Đạp'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    //xe điện
    public int countA1tz(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "FROM DangKyVeXe\n"
                + "  WHERE TrangThai = N'Đã thanh toán'\n"
                + "             AND ViTriDeXe = 'A1'\n"
                + "              AND LoaiVe = N'Vé Tháng'\n"
                + "			   AND LoaiXe = N'Xe Điện'\n"
                + "				   AND  MONTH(NgayDangKy) = ?\n"
                + "				  and YEAR(NgayDangKy) = ?)\n"
                + "where LoaiVe = N'Vé Tháng' AND KhuVuc = 'A1' AND MONTH(NAM) = ? AND YEAR(NAM) = ? AND LoaiXe = N'Xe Điện'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int countA2tz(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "FROM DangKyVeXe\n"
                + "  WHERE TrangThai = N'Đã thanh toán'\n"
                + "             AND ViTriDeXe = 'A2'\n"
                + "              AND LoaiVe = N'Vé Tháng'\n"
                + "			   AND LoaiXe = N'Xe Điện'\n"
                + "				   AND  MONTH(NgayDangKy) = ?\n"
                + "				  and YEAR(NgayDangKy) = ?)\n"
                + "where LoaiVe = N'Vé Tháng' AND KhuVuc = 'A2' AND MONTH(NAM) = ? AND YEAR(NAM) = ? AND LoaiXe = N'Xe Điện'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int countA3tz(Model_quanLyDoanhThu DT) {
        sql = "UPDATE DoanhThu\n"
                + "SET TongSoVeBanRa = (SELECT COUNT(MaVe)\n"
                + "FROM DangKyVeXe\n"
                + "  WHERE TrangThai = N'Đã thanh toán'\n"
                + "             AND ViTriDeXe = 'A3'\n"
                + "              AND LoaiVe = N'Vé Tháng'\n"
                + "			   AND LoaiXe = N'Xe Điện'\n"
                + "				   AND  MONTH(NgayDangKy) = ?\n"
                + "				  and YEAR(NgayDangKy) = ?)\n"
                + "where LoaiVe = N'Vé Tháng' AND KhuVuc = 'A3' AND MONTH(NAM) = ? AND YEAR(NAM) = ? AND LoaiXe = N'Xe Điện'";
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(DT.getNam());
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH) + 1;

            // Thiết lập tham số cho năm
            ps.setInt(1, month);
            ps.setInt(2, year);
            ps.setInt(3, month);
            ps.setInt(4, year);

            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    public ArrayList<Model_quanLyDoanhThu> timKiem(String maCanTim) {
        sql = "select IDDoanhThu,LoaiVe,Nam,KhuVuc,TongSoVeBanRa,TongDoanhThu, LoaiXe from DoanhThu where IDDoanhThu=?";
        ArrayList<Model_quanLyDoanhThu> list_tg = new ArrayList<>();
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, maCanTim);
            rs = ps.executeQuery();
            while (rs.next()) {
                String IDDoanhThu;
                String loaiVe;
                Date nam;
                String khuVuc;
                int tongSoVeBanRa;
                int tongDoanhThu;
                String loaiXe;

                IDDoanhThu = rs.getString(1);
                loaiVe = rs.getString(2);
                nam = rs.getDate(3);
                khuVuc = rs.getString(4);
                tongSoVeBanRa = rs.getInt(5);
                tongDoanhThu = rs.getInt(6);
                loaiXe = rs.getString(7);
                Model_quanLyDoanhThu DT = new Model_quanLyDoanhThu(IDDoanhThu, loaiVe, nam, khuVuc, tongSoVeBanRa, tongDoanhThu, loaiXe);
                list_tg.add(DT);
            }
            return list_tg;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public Model_quanLyDoanhThu checkTrung(String DT_new) {
        sql = "select IDDoanhThu,LoaiVe,Nam,KhuVuc,TongSoVeBanRa,TongDoanhThu, loaiXe from DoanhThu where IDDoanhThu=?";
        Model_quanLyDoanhThu m = null;

        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            ps.setObject(1, DT_new);
            rs = ps.executeQuery();
            while (rs.next()) {
                String IDDoanhThu;
                String loaiVe;
                Date nam;
                String khuVuc;
                int tongSoVeBanRa;
                int tongDoanhThu;
                String loaiXe;

                IDDoanhThu = rs.getString(1);
                loaiVe = rs.getString(2);
                nam = rs.getDate(3);
                khuVuc = rs.getString(4);
                tongSoVeBanRa = rs.getInt(5);
                tongDoanhThu = rs.getInt(6);
                loaiXe = rs.getString(7);
                m = new Model_quanLyDoanhThu(IDDoanhThu, loaiVe, nam, khuVuc, tongSoVeBanRa, tongDoanhThu, loaiXe);

            }
            return m;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
   public int xoa(String maCanXoa){
       sql="DELETE FROM DoanhThu where IDDoanhThu = ?;";
       try {
           con=DBConnect1.getConnection();
           ps=con.prepareStatement(sql);
           ps.setObject(1, maCanXoa);
           return ps.executeUpdate();
       } catch (Exception e) {
           e.printStackTrace();
           return 0;
       }
   }

    public ArrayList<Model_quanLyDoanhThu> sapXep() {
        sql = "select IDDoanhThu,LoaiVe,Nam,KhuVuc,TongSoVeBanRa,TongDoanhThu, loaiXe from DoanhThu order by  TongDoanhThu desc";
        ArrayList<Model_quanLyDoanhThu> list = new ArrayList<>();
        try {
            con = DBConnect1.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                String IDDoanhThu;
                String loaiVe;
                Date nam;
                String khuVuc;
                int tongSoVeBanRa;
                int tongDoanhThu;
                String loaiXe;

                IDDoanhThu = rs.getString(1);
                loaiVe = rs.getString(2);
                nam = rs.getDate(3);
                khuVuc = rs.getString(4);
                tongSoVeBanRa = rs.getInt(5);
                tongDoanhThu = rs.getInt(6);
                loaiXe = rs.getString(7);
                Model_quanLyDoanhThu DT = new Model_quanLyDoanhThu(IDDoanhThu, loaiVe, nam, khuVuc, tongSoVeBanRa, tongDoanhThu, loaiXe);
                list.add(DT);
            }
            return list;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
