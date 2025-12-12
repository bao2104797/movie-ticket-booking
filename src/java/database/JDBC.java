package database;

import com.mysql.cj.jdbc.Driver;
import java.sql.*;

public class JDBC {
    
    public static Connection openConnection() {
        Connection c = null;
        try {
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            String url = "jdbc:mysql://localhost:3306/DB_Cinema?useSSL=FALSE";
            String username = "root";
            String password = "baong";
            c = DriverManager.getConnection(url, username, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return c;
    }
    
    public static void closeConnection(Connection c) {
        try {
            if (c != null) {
                c.close();
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    
}