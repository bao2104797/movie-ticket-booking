package dao;

import database.JDBC;
import java.util.ArrayList;
import model.Film;
import java.sql.*;

public class FilmDAO implements DAOinterface<Film> {

    public static FilmDAO getInstance() {
        return new FilmDAO();
    }

    @Override
    public ArrayList<Film> selecAll() {
        ArrayList<Film> list = new ArrayList<Film>();
        try {
            String sql = "SELECT * FROM film;";
            Connection c = (Connection) JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                String maphim = rs.getString("ma_phim");
                String tenphim = rs.getString("ten_phim");
                String theloai = rs.getString("the_loai");
                int thoiluongphim = rs.getInt("thoi_luong_phim");
                String quocgia = rs.getString("quoc_gia");
                String doituongxem = rs.getString("doi_tuong_xem");
                String daodien = rs.getString("dao_dien");
                String noidungphim = rs.getString("noi_dung_phim");
                boolean trangthai = rs.getBoolean("trang_thai");
                Film u = new Film(maphim,tenphim,theloai,thoiluongphim,quocgia,doituongxem,daodien,noidungphim,trangthai);
                list.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    public ArrayList<Film> selectenphim(String s) {
        ArrayList<Film> list = new ArrayList<Film>();
        try {
            String sql = "SELECT * FROM film WHERE ten_phim LIKE '" +"%" +s +"%';";
            Connection c = (Connection) JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                String maphim = rs.getString("ma_phim");
                String tenphim = rs.getString("ten_phim");
                String theloai = rs.getString("the_loai");
                int thoiluongphim = rs.getInt("thoi_luong_phim");
                String quocgia = rs.getString("quoc_gia");
                String doituongxem = rs.getString("doi_tuong_xem");
                String daodien = rs.getString("dao_dien");
                String noidungphim = rs.getString("noi_dung_phim");
                boolean trangthai = rs.getBoolean("trang_thai");
                Film u = new Film(maphim,tenphim,theloai,thoiluongphim,quocgia,doituongxem,daodien,noidungphim,trangthai);
                list.add(u);
            }
            JDBC.closeConnection(c);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Film selecById(Film t) {
        return null;
    }

    @Override
    public int insert(Film t) {
        return 0;
    }

    @Override
    public int update(Film a, Film b) {
        return 0;
    }

    @Override
    public int delete(Film t) {
        return 0;
    }

}
