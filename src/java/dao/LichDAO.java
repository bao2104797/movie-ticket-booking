package dao;

import database.JDBC;
import java.util.ArrayList;
import java.sql.*;
import model.Lich;

public class LichDAO implements DAOinterface<Lich>{

    public static LichDAO getInstance() {
        return new LichDAO();
    }
    
    @Override
    public ArrayList<Lich> selecAll() {
        ArrayList<Lich> list = new ArrayList<Lich>();
        try {
            String sql = "SELECT * FROM lich;";
            Connection c = (Connection) JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                String maphong = rs.getString("ma_phong");
                String ngaychieu = rs.getString("ngay_chieu");
                String giochieu = rs.getString("gio_chieu");
                String tenphim = rs.getString("ten_phim_chieu");
                int soluong = rs.getInt("so_luong");
                Lich u = new Lich(maphong,ngaychieu,giochieu,tenphim,soluong);
                list.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Lich selecById(Lich t) {
        Lich temp = new Lich();
        temp.setTen_phim_chieu(t.getTen_phim_chieu());
        try {
            ArrayList<Lich> list = LichDAO.getInstance().selecAll();
            for (Lich u : list) {
                if (u.getTen_phim_chieu().equals(temp.getTen_phim_chieu()))
                    return u;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public int insert(Lich t) {
        try {
            String sql = "INSERT INTO lich values(?,?,?,?,?);";
            Connection c = JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1,t.getMa_phong());
            ps.setString(2, t.getNgay_chieu());
            ps.setString(3, t.getGio_chieu());
            ps.setString(4, t.getTen_phim_chieu());
            ps.setInt(5, t.getSo_luong());
            ps.executeUpdate();
            JDBC.closeConnection(c);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int update(Lich a, Lich b) {
        try {
            Lich list = LichDAO.getInstance().selecById(b);
            if (list != null) {
                String sql = "UPDATE lich SET so_luong = ? WHERE ten_phim_chieu = ? AND ma_phong = ? AND ngay_chieu = ? AND  gio_chieu = ?;";
                Connection c = JDBC.openConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ps.setInt(1,b.getSo_luong());
                ps.setString(2,a.getTen_phim_chieu());
                ps.setString(3,a.getMa_phong());
                ps.setString(4,a.getNgay_chieu());
                ps.setString(5,a.getGio_chieu());
                ps.executeUpdate();
                JDBC.closeConnection(c);
            }
        } catch (Exception e) {
           e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int delete(Lich t) {
        try {
            String sql = "DELETE FROM lich WHERE ma_phong = ? AND ngay_chieu = ? AND gio_chieu = ? AND ten_phim_chieu = ? AND so_luong = ?;";
            Connection c = JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, t.getMa_phong());
            ps.setString(2, t.getNgay_chieu());
            ps.setString(3, t.getGio_chieu());
            ps.setString(4, t.getTen_phim_chieu());
            ps.setInt(5, t.getSo_luong());
            ps.executeUpdate();
            JDBC.closeConnection(c);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    
}
