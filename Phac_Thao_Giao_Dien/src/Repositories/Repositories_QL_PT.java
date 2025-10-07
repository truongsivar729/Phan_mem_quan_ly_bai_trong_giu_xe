/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repositories;
import Model.Model_QL_PT;
import PTGD.DBConnect1;
import java.sql.*;
import java.util.ArrayList;
import javax.swing.JOptionPane;
/**
 *
 * @author Luu sontruong
 */
public class Repositories_QL_PT {
    private Connection con=null;
    private PreparedStatement ps=null;
    private ResultSet rs=null;
    private String sql;
    
    public ArrayList<Model.Model_QL_PT>getAll(){
        ArrayList<Model_QL_PT> list_pt=new ArrayList<>();
        sql="SELECT MaPT,BienSoXe,HangXe,MauSac,LoaiXe,HinhAnh FROM PhuongTien";
        try {
            con=DBConnect1.getConnection();
            ps=con.prepareStatement(sql);
            rs=ps.executeQuery();
            
            while(rs.next()){
                String maPT;
                String HangXe;
                String MauSac;
                String LoaiXe;
                String BienSoXe;
                String HinhAnh;
                
                maPT = rs.getString(1);
                BienSoXe=rs.getString(2);  
                HangXe=rs.getString(3);
                MauSac=rs.getString(4);
                LoaiXe=rs.getString(5);           
                HinhAnh=rs.getString(6);
                
                Model_QL_PT qlpt=new Model_QL_PT(maPT, BienSoXe, HangXe, MauSac, LoaiXe, HinhAnh);
                list_pt.add(qlpt);
            }
            return list_pt;
        } catch (SQLException e) {
           if (e.getSQLState().startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
                JOptionPane.showMessageDialog(null, "Lỗi: Mã PT chưa được đăng ký trong quản lý vé xe!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            return null;
        }finally {
            closeResources();
        }
    }
    
    public int them(Model_QL_PT m){
        sql="INSERT INTO PhuongTien(MaPT,BienSoXe,HangXe,MauSac,LoaiXe,HinhAnh)\n" +
            "VALUES (?,?,?,?,?,?)";
        
        try {
            con=DBConnect1.getConnection();
            ps=con.prepareStatement(sql);
            
            
            ps.setObject(1, m.getMaPT());
            ps.setObject(2, m.getBienSo());
            ps.setObject(3, m.getHangXe());
            ps.setObject(4, m.getMauSac());
            ps.setObject(5, m.getLoaiXe());
            ps.setObject(6, m.getHinhAnh());
            return ps.executeUpdate();
        } catch (SQLException e) {
            if (e.getSQLState().startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
                JOptionPane.showMessageDialog(null, "Lỗi: Mã PT chưa được đăng ký trong quản lý vé xe!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            return 0;
        }finally {
            closeResources();
        }
    }
    
    public int sua(Model_QL_PT m, String maCanSua){
        sql="UPDATE PhuongTien\n" +
"SET BienSoXe=?,HangXe=?,MauSac=?,LoaiXe=?,HinhAnh=?\n" +
"WHERE MaPT=?";
        try {
            con=DBConnect1.getConnection();
            ps=con.prepareStatement(sql);
            
            ps.setObject(1, m.getBienSo());
            ps.setObject(2, m.getHangXe());
            ps.setObject(3, m.getMauSac());
            ps.setObject(4, m.getLoaiXe());
            ps.setObject(5, m.getHinhAnh());
            ps.setObject(6, maCanSua);
            return ps.executeUpdate();
        } catch (SQLException e) {
             if (e.getSQLState().startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
                JOptionPane.showMessageDialog(null, "Lỗi: Mã PT chưa được đăng ký trong quản lý vé xe!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            return 0;
        }finally {
            closeResources();
        }
    
    }
    
     public int xoa(String maCanXoa){
        sql="DELETE FROM PhuongTien WHERE MaPT=?";
        try {
            con=DBConnect1.getConnection();
            ps=con.prepareStatement(sql);
            
            ps.setObject(1, maCanXoa);      
            return ps.executeUpdate();
        } catch (SQLException e) {
             if (e.getSQLState().startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
                JOptionPane.showMessageDialog(null, "Lỗi: Mã PT chưa được đăng ký trong quản lý vé xe!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            return 0;
        }finally {
            closeResources();
        }
    }
     
     public ArrayList<Model_QL_PT> timKiem(String maCanTim){
         ArrayList<Model_QL_PT> list_pt=new ArrayList<>();
        sql="SELECT MaPT,BienSoXe,HangXe,MauSac,LoaiXe,HinhAnh FROM PhuongTien WHERE  MaPT = ?";
        try {
            con=DBConnect1.getConnection();
            ps=con.prepareStatement(sql);
            ps.setObject(1, maCanTim);
            rs=ps.executeQuery();
            
            while(rs.next()){
                String maPT;
                String HangXe;
                String MauSac;
                String LoaiXe;
                String BienSoXe;
                String HinhAnh;
                
                maPT = rs.getString(1);
                BienSoXe=rs.getString(2);  
                HangXe=rs.getString(3);
                MauSac=rs.getString(4);
                LoaiXe=rs.getString(5);           
                HinhAnh=rs.getString(6);
                
                Model_QL_PT qlpt=new Model_QL_PT(maPT, BienSoXe, HangXe, MauSac, LoaiXe, HinhAnh);
                list_pt.add(qlpt);
            }
            return list_pt;
        } catch (SQLException e) {
             if (e.getSQLState().startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
                JOptionPane.showMessageDialog(null, "Lỗi: Mã PT chưa được đăng ký trong quản lý vé xe!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
            return null;
        }finally {
            closeResources();
        }
     }
     
    public Model_QL_PT checkTrung(String ma_new){
         sql="SELECT MaPT,BienSoXe,HangXe,MauSac,LoaiXe,HinhAnh FROM PhuongTien WHERE MaPT = ?";
         Model_QL_PT qlpt=null;
        try {
            con=DBConnect1.getConnection();
            ps=con.prepareStatement(sql);
            ps.setObject(1, ma_new);
            rs=ps.executeQuery();
            
            while(rs.next()){
                String maPT;
                String HangXe;
                String MauSac;
                String LoaiXe;
                String BienSoXe;
                String HinhAnh;
                
                maPT = rs.getString(1);
                BienSoXe=rs.getString(2);  
                HangXe=rs.getString(3);
                MauSac=rs.getString(4);
                LoaiXe=rs.getString(5);           
                HinhAnh=rs.getString(6);
                
                 qlpt=new Model_QL_PT(maPT, BienSoXe, HangXe, MauSac, LoaiXe, HinhAnh);       
            }
            return qlpt;
        } catch (SQLException e) {
           if (e.getSQLState().startsWith("23")) { // Mã trạng thái lỗi cho khóa ngoại
                JOptionPane.showMessageDialog(null, "Lỗi: Mã PT chưa được đăng ký trong quản lý vé xe!", "Lỗi ràng buộc khóa ngoại", JOptionPane.ERROR_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Lỗi cơ sở dữ liệu: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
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
}


