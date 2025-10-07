/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.util.Date;
/**
 *
 * @author Lenovo
 */
public class Model_quanLyDoanhThu {
    private String IDDoanhThu;
    private String loaiVe;
    private Date nam;
    private String khuVuc;
    private int tongSoVeBanRa;
    private int tongDoanhThu;
    private String loaiXe;

    public Model_quanLyDoanhThu() {
    }

    public Model_quanLyDoanhThu(String IDDoanhThu, String loaiVe, Date nam, String khuVuc, int tongSoVeBanRa, int tongDoanhThu, String loaiXe) {
        this.IDDoanhThu = IDDoanhThu;
        this.loaiVe = loaiVe;
        this.nam = nam;
        this.khuVuc = khuVuc;
        this.tongSoVeBanRa = tongSoVeBanRa;
        this.tongDoanhThu = tongDoanhThu;
        this.loaiXe = loaiXe;
    }

    public String getIDDoanhThu() {
        return IDDoanhThu;
    }

    public void setIDDoanhThu(String IDDoanhThu) {
        this.IDDoanhThu = IDDoanhThu;
    }

    public String getLoaiVe() {
        return loaiVe;
    }

    public void setLoaiVe(String loaiVe) {
        this.loaiVe = loaiVe;
    }

    public Date getNam() {
        return nam;
    }

    public void setNam(Date nam) {
        this.nam = nam;
    }

    public String getKhuVuc() {
        return khuVuc;
    }

    public void setKhuVuc(String khuVuc) {
        this.khuVuc = khuVuc;
    }

    public int getTongSoVeBanRa() {
        return tongSoVeBanRa;
    }

    public void setTongSoVeBanRa(int tongSoVeBanRa) {
        this.tongSoVeBanRa = tongSoVeBanRa;
    }

    public int getTongDoanhThu() {
        return tongDoanhThu;
    }

    public void setTongDoanhThu(int tongDoanhThu) {
        this.tongDoanhThu = tongDoanhThu;
    }

    public String getLoaiXe() {
        return loaiXe;
    }

    public void setLoaiXe(String loaiXe) {
        this.loaiXe = loaiXe;
    }

    
   
    
//    public Object[] toDataRow(){
//        return new Object(){}
////        return new Object[]{this.getLoaiVe(), this.getBatDau(), this.getDenNgay(), this.getKhuVuc(), this.getTongSoVeBanRa(), this.getTongDoanhThu()};
//    }
    public Object[] toDataRow(){
        return new Object[]{this.getIDDoanhThu(),this.getLoaiVe(),this.getNam(), this.getKhuVuc(), this.getTongSoVeBanRa(), this.getTongDoanhThu(), this.getLoaiXe()};
    }
}
