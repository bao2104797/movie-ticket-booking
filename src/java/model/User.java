package model;

public class User {
    private String hoVaten;
    private String taiKhoan;
    private String matKhau;
    private String soDienthoai;
    private String email;

    public User() {
        super();
    }
    
    public User(String hoVaten, String taiKhoan, String matKhau, String soDienthoai, String email) {
        this.hoVaten = hoVaten;
        this.taiKhoan = taiKhoan;
        this.matKhau = matKhau;
        this.soDienthoai = soDienthoai;
        this.email = email;
    }
    
    public String getHoVaten() {
        return hoVaten;
    }

    public void setHoVaten(String hoVaten) {
        this.hoVaten = hoVaten;
    }

    public String getTaiKhoan() {
        return taiKhoan;
    }

    public void setTaiKhoan(String taiKhoan) {
        this.taiKhoan = taiKhoan;
    }

    public String getMatKhau() {
        return matKhau;
    }

    public void setMatKhau(String matKhau) {
        this.matKhau = matKhau;
    }

    public String getSoDienthoai() {
        return soDienthoai;
    }

    public void setSoDienthoai(String soDienthoai) {
        this.soDienthoai = soDienthoai;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "User{" + "hoVaten=" + hoVaten + ", taiKhoan=" + taiKhoan + ", matKhau=" + matKhau + ", soDienthoai=" + soDienthoai + ", email=" + email + '}';
    }
    
    
    
}
