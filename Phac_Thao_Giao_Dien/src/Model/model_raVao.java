/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.util.Date;
/**
 *
 * @author khanh
 */
public class model_raVao {

    private String ma;
    private String khuvuc;
    private String bienSoXe;
    private String loaiVe;
    private String thoiGianVao;
    private String thoiGianRa;
    private Date today;
    private String donGia;

    public model_raVao() {
    }

    public model_raVao(String ma, String khuvuc, String bienSoXe, String loaiVe, String thoiGianVao, String thoiGianRa, String donGia) {
        this.ma = ma;
        this.khuvuc = khuvuc;
        this.bienSoXe = bienSoXe;
        this.loaiVe = loaiVe;
        this.thoiGianVao = thoiGianVao;
        this.thoiGianRa = thoiGianRa;
        this.donGia = donGia;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getKhuvuc() {
        return khuvuc;
    }

    public void setKhuvuc(String khuvuc) {
        this.khuvuc = khuvuc;
    }

    public String getBienSoXe() {
        return bienSoXe;
    }

    public void setBienSoXe(String bienSoXe) {
        this.bienSoXe = bienSoXe;
    }

    public String getLoaiVe() {
        return loaiVe;
    }

    public void setLoaiVe(String loaiVe) {
        this.loaiVe = loaiVe;
    }

    public String getThoiGianVao() {
        return thoiGianVao;
    }

    public void setThoiGianVao(String thoiGianVao) {
        this.thoiGianVao = thoiGianVao;
    }

    public String getThoiGianRa() {
        return thoiGianRa;
    }

    public void setThoiGianRa(String thoiGianRa) {
        this.thoiGianRa = thoiGianRa;
    }
 
   public Date getToday() {
        return today;
    }

    public void setToday(Date today) {
        this.today = today;
    }

    public String getDonGia() {
        return donGia;
    }

    public void setDonGia(String donGia) {
        this.donGia = donGia;
    }
    
    

    
    public Object[] toDataRow() {
        return new Object[]{this.getMa(),this.getKhuvuc(), this.getBienSoXe(), this.getLoaiVe(), this.getThoiGianVao(),this.getThoiGianRa(),this.getDonGia()};
    }
    
    
}
