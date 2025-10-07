/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author DELL
 */
public class model {
    private String ma,loaiv,ten,biensx,sdt,ngaydk,ngayhh,khu,trangthai,loaix;
   private int dongia,khachd,tral;

    public model() {
    }

    public model(String ma, String loaiv, String ten, String biensx, String sdt, String ngaydk, String ngayhh, String khu, String trangthai, String loaix, int dongia, int khachd, int tral) {
        this.ma = ma;
        this.loaiv = loaiv;
        this.ten = ten;
        this.biensx = biensx;
        this.sdt = sdt;
        this.ngaydk = ngaydk;
        this.ngayhh = ngayhh;
        this.khu = khu;
        this.trangthai = trangthai;
        this.loaix = loaix;
        this.dongia = dongia;
        this.khachd = khachd;
        this.tral = tral;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getLoaiv() {
        return loaiv;
    }

    public void setLoaiv(String loaiv) {
        this.loaiv = loaiv;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getBiensx() {
        return biensx;
    }

    public void setBiensx(String biensx) {
        this.biensx = biensx;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getNgaydk() {
        return ngaydk;
    }

    public void setNgaydk(String ngaydk) {
        this.ngaydk = ngaydk;
    }

    public String getNgayhh() {
        return ngayhh;
    }

    public void setNgayhh(String ngayhh) {
        this.ngayhh = ngayhh;
    }

    public String getKhu() {
        return khu;
    }

    public void setKhu(String khu) {
        this.khu = khu;
    }

    public String getTrangthai() {
        return trangthai;
    }

    public void setTrangthai(String trangthai) {
        this.trangthai = trangthai;
    }

    public String getLoaix() {
        return loaix;
    }

    public void setLoaix(String loaix) {
        this.loaix = loaix;
    }

    public int getDongia() {
        return dongia;
    }

    public void setDongia(int dongia) {
        this.dongia = dongia;
    }

    public int getKhachd() {
        return khachd;
    }

    public void setKhachd(int khachd) {
        this.khachd = khachd;
    }

    public int getTral() {
        return getKhachd() - getDongia();
    }

    public void setTral(int tral) {
        this.tral = tral;
    }
    

    public Object[] toDataRow(){
        return new Object[]{this.getMa(),this.getTen(),this.getSdt(),this.getBiensx(),this.getLoaiv(),this.getLoaix(),
            this.getKhu(),this.getNgaydk(),this.getNgayhh(),this.getDongia(),this.getKhachd(),this.getTral(),this.getTrangthai()};
    }
    
}
