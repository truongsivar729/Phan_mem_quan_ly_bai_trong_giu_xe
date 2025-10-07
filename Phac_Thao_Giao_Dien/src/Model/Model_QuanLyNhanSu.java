/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author trann
 */
public class Model_QuanLyNhanSu {
    private String maNv;
    private String hoten;
    private String ngaySinh;
    private String gioiTinh;
    private String soDienThoai;
    private String diaChi;
    private String email;
    private String vaiTro;
    private String ngayBatDauLam;
    private String tenDangNhap;
    private String matKhau;
    private String trangThai;
    private String anhNV;

    public Model_QuanLyNhanSu() {
    }

   public Model_QuanLyNhanSu(String maNv, String hoten, String ngaySinh, String gioiTinh, String soDienThoai, String diaChi, String email, String vaiTro, String ngayBatDauLam, String tenDangNhap, String matKhau, String trangThai, String anhNV) {
    this.maNv = maNv;
    this.hoten = hoten;
    this.ngaySinh = ngaySinh;
    this.gioiTinh = gioiTinh;
    this.soDienThoai = soDienThoai;
    this.diaChi = diaChi;
    this.email = email;
    this.vaiTro = vaiTro;
    this.ngayBatDauLam = ngayBatDauLam;
    this.tenDangNhap = tenDangNhap;
    this.matKhau = matKhau;
    this.trangThai = trangThai;
    this.anhNV = anhNV;
}

    public String getMaNv() {
        return maNv;
    }

    public void setMaNv(String maNv) {
        this.maNv = maNv;
    }

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getVaiTro() {
        return vaiTro;
    }

    public void setVaiTro(String vaiTro) {
        this.vaiTro = vaiTro;
    }

    public String getNgayBatDauLam() {
        return ngayBatDauLam;
    }

    public void setNgayBatDauLam(String ngayBatDauLam) {
        this.ngayBatDauLam = ngayBatDauLam;
    }

    public String getTenDangNhap() {
        return tenDangNhap;
    }

    public void setTenDangNhap(String tenDangNhap) {
        this.tenDangNhap = tenDangNhap;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getAnhNV() {
        return anhNV;
    }

    public void setAnhNV(String anhNV) {
        this.anhNV = anhNV;
    }

   
    public Object[] toDataRow(){
        return new Object[]{this.getMaNv(),this.getHoten(),this.getNgaySinh(),this.getGioiTinh(),this.getSoDienThoai(),this.getDiaChi(),this.getEmail(),this.getVaiTro(),this.getNgayBatDauLam(),this.getTenDangNhap(),this.getMatKhau(),this.getTrangThai(),this.getAnhNV()};
    }
}
