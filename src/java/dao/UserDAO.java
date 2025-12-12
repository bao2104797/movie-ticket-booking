package dao;

import database.JDBC;
import java.util.ArrayList;
import model.User;
import java.sql.*;

public class UserDAO {

    public static UserDAO getInstance() {
        return new UserDAO();
    }
    
    public int insert(User t) {
        try {
            String sql = "INSERT INTO infoUser values(?,?,?,?,?);";
            Connection c = JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1,t.getHoVaten());
            ps.setString(2, t.getTaiKhoan());
            ps.setString(3, t.getMatKhau());
            ps.setString(4, t.getSoDienthoai());
            ps.setString(5, t.getEmail());
            ps.executeUpdate();
            JDBC.closeConnection(c);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int delete(User t) {
        try {
            String sql = "DELETE FROM infoUser WHERE tai_khoan = ?;";
            Connection c = JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, t.getTaiKhoan());
            ps.executeUpdate();
            JDBC.closeConnection(c);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public ArrayList<User> selectAll() {
        ArrayList<User> list = new ArrayList<User>();
        try {
            String sql = "SELECT * FROM infoUser;";
            Connection c = JDBC.openConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery(sql);
            while (rs.next()) {
                String tnd = rs.getString("ten_nguoi_dung");
                String tk = rs.getString("tai_khoan");
                String mk = rs.getString("mat_khau");
                String sdt = rs.getString("so_dien_thoai");
                String em = rs.getString("email");
                User u = new User(tnd,tk,mk,sdt,em);
                list.add(u);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
    
    public User selecById(User t) {
        User temp = new User();
        temp.setTaiKhoan(t.getTaiKhoan());
        try {
            ArrayList<User> list = UserDAO.getInstance().selectAll();
            for (User u : list) {
                if (u.getTaiKhoan().equals(temp.getTaiKhoan()))
                    return u;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    // update b thành a
    public int update(User a, User b) {
        try {
            User list = UserDAO.getInstance().selecById(b);
            if (list != null) {
                String sql = "UPDATE infoUser SET ten_nguoi_dung = ?, tai_khoan = ?, mat_khau = ?, so_dien_thoai = ?, email = ? WHERE tai_khoan = ? ;";
                Connection c = JDBC.openConnection();
                PreparedStatement ps = c.prepareStatement(sql);
                ps.setString(1,b.getHoVaten());
                ps.setString(2,b.getTaiKhoan());
                ps.setString(3,b.getMatKhau());
                ps.setString(4,b.getSoDienthoai());
                ps.setString(5,b.getEmail());
                ps.setString(6,a.getTaiKhoan());
                ps.executeUpdate();
                JDBC.closeConnection(c);
            }
        } catch (Exception e) {
           e.printStackTrace();
        }
        return 0;
    }
    
}
