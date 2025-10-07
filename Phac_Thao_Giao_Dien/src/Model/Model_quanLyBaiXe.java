/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author khanh
 */
public class Model_quanLyBaiXe {

    private String khuVuc;
    private String nv;
    private int sucChua;
    private int tongXe;
    private int trong;
    private String trangThai;

    public Model_quanLyBaiXe() {
    }

    public Model_quanLyBaiXe(String khuVuc, String nv, int sucChua, int tongXe, int trong, String trangThai) {
        this.khuVuc = khuVuc;
        this.nv = nv;
        this.sucChua = sucChua;
        this.tongXe = tongXe;
        this.trong = trong;
        this.trangThai = trangThai;
    }

    public String getKhuVuc() {
        return khuVuc;
    }

    public void setKhuVuc(String khuVuc) {
        this.khuVuc = khuVuc;
    }

    public String getNv() {
        return nv;
    }

    public void setNv(String nv) {
        this.nv = nv;
    }

    public int getSucChua() {
        return sucChua;
    }

    public void setSucChua(int sucChua) {
        this.sucChua = sucChua;
    }

    public int getTongXe() {
        return tongXe;
    }

    public void setTongXe(int tongXe) {
        this.tongXe = tongXe;
    }

    public int getTrong() {
        return getSucChua() - getTongXe();
    }

    public void setTrong(int trong) {
        this.trong = trong;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public Object[] toDataRow() {
        return new Object[]{this.getKhuVuc(), this.getNv(), this.getSucChua(), this.getTongXe(), this.getTrong(), this.getTrangThai()};
    }
}
