
package model;

public class Diem {

    private String maSV;
    private String maMH;
    private int hocKy;
    private String namHoc;
    private double diemQT;
    private double diemThi;
    private double diemTongKet;

    // Constructor
    public Diem(String maSV, String maMH, int hocKy,
                String namHoc, double diemQT,
                double diemThi, double diemTongKet) {

        this.maSV = maSV;
        this.maMH = maMH;
        this.hocKy = hocKy;
        this.namHoc = namHoc;
        this.diemQT = diemQT;
        this.diemThi = diemThi;
        this.diemTongKet = diemTongKet;
    }

    // Getter và Setter mã sinh viên
    public String getMaSV() {
        return maSV;
    }

    public void setMaSV(String maSV) {
        this.maSV = maSV;
    }

    // Getter và Setter mã môn học
    public String getMaMH() {
        return maMH;
    }

    public void setMaMH(String maMH) {
        this.maMH = maMH;
    }

    // Getter và Setter học kỳ
    public int getHocKy() {
        return hocKy;
    }

    public void setHocKy(int hocKy) {
        this.hocKy = hocKy;
    }

    // Getter và Setter năm học
    public String getNamHoc() {
        return namHoc;
    }

    public void setNamHoc(String namHoc) {
        this.namHoc = namHoc;
    }

    // Getter và Setter điểm quá trình
    public double getDiemQT() {
        return diemQT;
    }

    public void setDiemQT(double diemQT) {
        this.diemQT = diemQT;
    }

    // Getter và Setter điểm thi
    public double getDiemThi() {
        return diemThi;
    }

    public void setDiemThi(double diemThi) {
        this.diemThi = diemThi;
    }

    // Getter và Setter điểm tổng kết
    public double getDiemTongKet() {
        return diemTongKet;
    }

    public void setDiemTongKet(double diemTongKet) {
        this.diemTongKet = diemTongKet;
    }
}
