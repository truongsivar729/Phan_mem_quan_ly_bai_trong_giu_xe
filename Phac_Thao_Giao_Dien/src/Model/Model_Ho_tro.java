/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Luu sontruong
 */
public class Model_Ho_tro {
    private String maHT;
    private String nguyenNhan;
    private String khuVuc;
    private String ngayTao;
    private String ghiChu;

    public Model_Ho_tro() {
    }

    public Model_Ho_tro(String maHT, String nguyenNhan, String khuVuc, String ngayTao, String ghiChu) {
        this.maHT = maHT;
        this.nguyenNhan = nguyenNhan;
        this.khuVuc = khuVuc;
        this.ngayTao = ngayTao;
        this.ghiChu = ghiChu;
    }

    public String getMaHT() {
        return maHT;
    }

    public void setMaHT(String maHT) {
        this.maHT = maHT;
    }

    public String getNguyenNhan() {
        return nguyenNhan;
    }

    public void setNguyenNhan(String nguyenNhan) {
        this.nguyenNhan = nguyenNhan;
    }

    public String getKhuVuc() {
        return khuVuc;
    }

    public void setKhuVuc(String khuVuc) {
        this.khuVuc = khuVuc;
    }

    public String getNgayTao() {
        return ngayTao;
    }

    public void setNgayTao(String ngayTao) {
        this.ngayTao = ngayTao;
    }

    public String getGhiChu() {
        return ghiChu;
    }

    public void setGhiChu(String ghiChu) {
        this.ghiChu = ghiChu;
    }
    
    public Object[] toDataRow(){
        return new Object[]{
            this.getMaHT(),this.getNguyenNhan(),this.getKhuVuc(),this.getNgayTao(),this.getGhiChu()
        };
    }
}
