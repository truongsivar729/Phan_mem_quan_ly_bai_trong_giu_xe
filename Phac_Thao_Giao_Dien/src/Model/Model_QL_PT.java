/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

public class Model_QL_PT {
    private String maPT;
   private String bienSo;
   private String hangXe;
   private String mauSac;
   private String loaiXe;
   private String hinhAnh;

    public Model_QL_PT() {
    }

    public Model_QL_PT(String maPT, String bienSo, String hangXe, String mauSac, String loaiXe, String hinhAnh) {
        this.maPT = maPT;
        this.bienSo = bienSo;
        this.hangXe = hangXe;
        this.mauSac = mauSac;
        this.loaiXe = loaiXe;
        this.hinhAnh = hinhAnh;
    }

    public String getMaPT() {
        return maPT;
    }

    public void setMaPT(String maPT) {
        this.maPT = maPT;
    }

    public String getBienSo() {
        return bienSo;
    }

    public void setBienSo(String bienSo) {
        this.bienSo = bienSo;
    }

    public String getHangXe() {
        return hangXe;
    }

    public void setHangXe(String hangXe) {
        this.hangXe = hangXe;
    }

    public String getMauSac() {
        return mauSac;
    }

    public void setMauSac(String mauSac) {
        this.mauSac = mauSac;
    }

    public String getLoaiXe() {
        return loaiXe;
    }

    public void setLoaiXe(String loaiXe) {
        this.loaiXe = loaiXe;
    }

    public String getHinhAnh() {
        return hinhAnh;
    }

    public void setHinhAnh(String hinhAnh) {
        this.hinhAnh = hinhAnh;
    }

   
   
   public Object[] toDataRow(){
       return new Object[]{
           this.getMaPT(),this.getBienSo(),this.getHangXe(),this.getMauSac(),this.getLoaiXe(),this.getHinhAnh()
       };
   }   
}
