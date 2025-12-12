/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package databaseTest;

import database.JDBC;
import java.sql.*;

/**
 *
 * @author nguyenbao
 */
public class testJDBC {
    
    public static void main(String[] args) {
        Connection c = JDBC.openConnection();
        System.out.print(c);
    }
    
}
