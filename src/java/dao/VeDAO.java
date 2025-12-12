package dao;

import database.JDBC;
import java.sql.*;
import java.util.ArrayList;
import model.Ve;

public class VeDAO implements DAOinterface<Ve>{

    public static VeDAO getInstance() {
        return new VeDAO();
    }
    
    @Override
    public ArrayList<Ve> selecAll() {
        ArrayList<Ve> list = new ArrayList<Ve>();
        try {
            String sql = "SELECT * FROM ve;";
            Connection c = (Connection) JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                String ma_ve = rs.getString("ma_ve");
                String tai_khoan = rs.getString("tai_khoan");
                String ma_phim = rs.getString("ma_phim");
                String ten_phim = rs.getString("ten_phim");
                String ngay_chieu = rs.getString("ngay_chieu");
                String gio_chieu = rs.getString("gio_chieu");
                String ma_phong = rs.getString("ma_phong");
                Ve u = new Ve(ma_ve,tai_khoan,ma_phim,ten_phim,ngay_chieu,gio_chieu,ma_phong);
                list.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public Ve selecById(Ve t) {
        return null;
    }

    @Override
    public int insert(Ve t) {
        try {
            String sql = "INSERT INTO ve values(?,?,?,?,?,?,?);";
            Connection c = JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1,t.getMa_ve());
            ps.setString(2,t.getTai_khoan());
            ps.setString(3,t.getMa_phim());
            ps.setString(4,t.getTen_phim());
            ps.setString(5,t.getNgay_chieu());
            ps.setString(6,t.getGio_chieu());
            ps.setString(7,t.getMa_phong());
            ps.executeUpdate();
            JDBC.closeConnection(c);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public int update(Ve a, Ve b) {
        return 0;
    }

    @Override
    public int delete(Ve t) {
        return 0;
    }
    
}
