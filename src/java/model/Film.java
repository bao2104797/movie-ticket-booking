package model;

public class Film {
    private String maPhim;
    private String tenPhim;
    private String theLoai;
    private int thoiLuongPhim;
    private String quocGia;
    private String doiTuongXem;
    private String daoDien;
    private String noiDungPhim;
    private boolean trangThai;

    public Film() {
        super();
    }
    
    public Film(String maPhim, String tenPhim, String theLoai, int thoiLuongPhim, String quocGia, String doiTuongXem, String daoDien, String noiDungPhim, boolean trangThai) {
        this.maPhim = maPhim;
        this.tenPhim = tenPhim;
        this.theLoai = theLoai;
        this.thoiLuongPhim = thoiLuongPhim;
        this.quocGia = quocGia;
        this.doiTuongXem = doiTuongXem;
        this.daoDien = daoDien;
        this.noiDungPhim = noiDungPhim;
        this.trangThai = trangThai;
    }

    public String getMaPhim() {
        return maPhim;
    }

    public void setMaPhim(String maPhim) {
        this.maPhim = maPhim;
    }

    public String getTenPhim() {
        return tenPhim;
    }

    public void setTenPhim(String tenPhim) {
        this.tenPhim = tenPhim;
    }

    public String getTheLoai() {
        return theLoai;
    }

    public void setTheLoai(String theLoai) {
        this.theLoai = theLoai;
    }

    public int getThoiLuongPhim() {
        return thoiLuongPhim;
    }

    public void setThoiLuongPhim(int thoiLuongPhim) {
        this.thoiLuongPhim = thoiLuongPhim;
    }

    public String getQuocGia() {
        return quocGia;
    }

    public void setQuocGia(String quocGia) {
        this.quocGia = quocGia;
    }

    public String getDoiTuongXem() {
        return doiTuongXem;
    }

    public void setDoiTuongXem(String doiTuongXem) {
        this.doiTuongXem = doiTuongXem;
    }

    public String getDaoDien() {
        return daoDien;
    }

    public void setDaoDien(String daoDien) {
        this.daoDien = daoDien;
    }

    public String getNoiDungPhim() {
        return noiDungPhim;
    }

    public void setNoiDungPhim(String noiDungPhim) {
        this.noiDungPhim = noiDungPhim;
    }

    public boolean isTrangThai() {
        return trangThai;
    }

    public void setTrangThai(boolean trangThai) {
        this.trangThai = trangThai;
    }

    @Override
    public String toString() {
        return "Film{" + "maPhim=" + maPhim + ", tenPhim=" + tenPhim + ", theLoai=" + theLoai + ", thoiLuongPhim=" + thoiLuongPhim + ", quocGia=" + quocGia + ", doiTuongXem=" + doiTuongXem + ", daoDien=" + daoDien + ", noiDungPhim=" + noiDungPhim + ", trangThai=" + trangThai + '}';
    }
    
}
