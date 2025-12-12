/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daoTest;

import dao.FilmDAO;
import dao.LichDAO;
import dao.UserDAO;
import java.util.ArrayList;
import model.Film;
import model.Lich;
import model.User;

/**
 *
 * @author nguyenbao
 */
public class testUserDAO {
    
//    public static void main(String[] args) {
//        User u = new User("Nguyen Gia Bao","bao","1");
//        UserDAO.getInstance().insert(u);
//    }
    
//    public static void main(String[] args) {
//        User u = new User("1","1","1");
//        User list = UserDAO.getInstance().selecById(u);
//        if (list == null) {
//            System.out.print("Khong tim thay");
//        } else {
//            System.out.print("Tim thay");
//        }
//    }
    
    public static void main(String[] args) {
//        ArrayList<Lich> ls = LichDAO.getInstance().selecAll();
//            for (Lich i : ls) {
//                System.out.print(i +"\n");
//            }
//            System.out.print(ls.size());
        ArrayList<Film> list = FilmDAO.getInstance().selectenphim("M");
        for (Film i : list) {
            System.out.print(i.getTenPhim());
        }
    }
}
