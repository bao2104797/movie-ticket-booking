package model;

public class Lich {
    private String ma_phong;
    private String ngay_chieu;
    private String gio_chieu;
    private String ten_phim_chieu;
    private int so_luong;

    public Lich() {
        super();
    }

    public Lich(String ma_phong, String ngay_chieu, String gio_chieu, String ten_phim_chieu, int so_luong) {
        this.ma_phong = ma_phong;
        this.ngay_chieu = ngay_chieu;
        this.gio_chieu = gio_chieu;
        this.ten_phim_chieu = ten_phim_chieu;
        this.so_luong = so_luong;
    }

    public String getMa_phong() {
        return ma_phong;
    }

    public void setMa_phong(String ma_phong) {
        this.ma_phong = ma_phong;
    }

    public String getNgay_chieu() {
        return ngay_chieu;
    }

    public void setNgay_chieu(String ngay_chieu) {
        this.ngay_chieu = ngay_chieu;
    }

    public String getGio_chieu() {
        return gio_chieu;
    }

    public void setGio_chieu(String gio_chieu) {
        this.gio_chieu = gio_chieu;
    }

    public String getTen_phim_chieu() {
        return ten_phim_chieu;
    }

    public void setTen_phim_chieu(String ten_phim_chieu) {
        this.ten_phim_chieu = ten_phim_chieu;
    }

    public int getSo_luong() {
        return so_luong;
    }

    public void setSo_luong(int so_luong) {
        this.so_luong = so_luong;
    }

    @Override
    public String toString() {
        return "Lich{" + "ma_phong=" + ma_phong + ", ngay_chieu=" + ngay_chieu + ", gio_chieu=" + gio_chieu + ", ten_phim_chieu=" + ten_phim_chieu + ", so_luong=" + so_luong + '}';
    }
    
}
