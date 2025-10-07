/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author trann
 */
public class Model_QuanLyHoaDon { 
   private String maVe;
   private String hoTenKh;
   private String bienSo;
    private String loaiXe;
    private String ngayDangKi;
    private String ngayHetHan;
    private float  donGia;
    private String trangThai;

    public Model_QuanLyHoaDon() {
    }

    public Model_QuanLyHoaDon(String maVe, String hoTenKh, String bienSo, String loaiXe, String ngayDangKi, String ngayHetHan, float donGia, String trangThai) {
        this.maVe = maVe;
        this.hoTenKh = hoTenKh;
        this.bienSo = bienSo;
        this.loaiXe = loaiXe;
        this.ngayDangKi = ngayDangKi;
        this.ngayHetHan = ngayHetHan;
        this.donGia = donGia;
        this.trangThai = trangThai;
    }

    public String getMaVe() {
        return maVe;
    }

    public void setMaVe(String maVe) {
        this.maVe = maVe;
    }

    public String getHoTenKh() {
        return hoTenKh;
    }

    public void setHoTenKh(String hoTenKh) {
        this.hoTenKh = hoTenKh;
    }

    public String getBienSo() {
        return bienSo;
    }

    public void setBienSo(String bienSo) {
        this.bienSo = bienSo;
    }

    public String getLoaiXe() {
        return loaiXe;
    }

    public void setLoaiXe(String loaiXe) {
        this.loaiXe = loaiXe;
    }

    public String getNgayDangKi() {
        return ngayDangKi;
    }

    public void setNgayDangKi(String ngayDangKi) {
        this.ngayDangKi = ngayDangKi;
    }

    public String getNgayHetHan() {
        return ngayHetHan;
    }

    public void setNgayHetHan(String ngayHetHan) {
        this.ngayHetHan = ngayHetHan;
    }

    public float getDonGia() {
        return donGia;
    }

    public void setDonGia(float donGia) {
        this.donGia = donGia;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
 
    
    public Object[] toDataRow(){
        return new Object[]{this.getMaVe(),this.getHoTenKh(),this.getBienSo(),this.getLoaiXe(),this.getNgayDangKi(),this.getNgayHetHan(),this.getDonGia(),this.getTrangThai()};
    }
}
