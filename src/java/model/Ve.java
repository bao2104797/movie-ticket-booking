package model;

public class Ve {
    private String ma_ve;
    private String tai_khoan;
    private String ma_phim;
    private String ten_phim;
    private String ngay_chieu;
    private String gio_chieu;
    private String ma_phong;

    public Ve() {
        super();
    }
    
    public Ve(String ma_ve, String tai_khoan, String ma_phim, String ten_phim, String ngay_chieu, String gio_chieu, String ma_phong) {
        this.ma_ve = ma_ve;
        this.tai_khoan = tai_khoan;
        this.ma_phim = ma_phim;
        this.ten_phim = ten_phim;
        this.ngay_chieu = ngay_chieu;
        this.gio_chieu = gio_chieu;
        this.ma_phong = ma_phong;
    }

    public String getMa_ve() {
        return ma_ve;
    }

    public void setMa_ve(String ma_ve) {
        this.ma_ve = ma_ve;
    }

    public String getTai_khoan() {
        return tai_khoan;
    }

    public void setTai_khoan(String tai_khoan) {
        this.tai_khoan = tai_khoan;
    }

    public String getMa_phim() {
        return ma_phim;
    }

    public void setMa_phim(String ma_phim) {
        this.ma_phim = ma_phim;
    }

    public String getTen_phim() {
        return ten_phim;
    }

    public void setTen_phim(String ten_phim) {
        this.ten_phim = ten_phim;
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

    public String getMa_phong() {
        return ma_phong;
    }

    public void setMa_phong(String ma_phong) {
        this.ma_phong = ma_phong;
    }

    @Override
    public String toString() {
        return "Ve{" + "ma_ve=" + ma_ve + ", tai_khoan=" + tai_khoan + ", ma_phim=" + ma_phim + ", ten_phim=" + ten_phim + ", ngay_chieu=" + ngay_chieu + ", gio_chieu=" + gio_chieu + ", ma_phong=" + ma_phong + '}';
    }
    
}
