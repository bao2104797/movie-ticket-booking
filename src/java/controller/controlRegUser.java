/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.FilmDAO;
import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import model.User;
import model.Film;

/**
 *
 * @author nguyenbao
 */
public class controlRegUser extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {   
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String ten_nguoi_dung = request.getParameter("ten_nguoi_dung");
        String tai_khoan = request.getParameter("tai_khoan");
        String mat_khau = request.getParameter("mat_khau");
        try {
            // Xem người dùng đã nhập đủ thông tin chưa
            boolean hople = true;
            if (ten_nguoi_dung.equals("") || tai_khoan.equals("") || mat_khau.equals("")) {
                hople = false;
            }
            // Kiểm tra xem tài khoản có bị trùng không
            ArrayList<User> list = UserDAO.getInstance().selectAll();
            boolean khongtrung = true;
            for (User i : list) {
                if (tai_khoan.equals(i.getTaiKhoan())) {
                    khongtrung = false;
                }
            }
            // Xử lý tài khoản và chuyển hướng người dùng
            if (khongtrung == true && hople == true) { // Nếu không trùng và đủ thông tin -> đăng ký thành công
                User u = new User(ten_nguoi_dung,tai_khoan,mat_khau,"","");
                UserDAO.getInstance().insert(u);
                // Tạo session
                HttpSession ss = request.getSession();
                ss.setAttribute("tennguoidung", u.getHoVaten());
                ss.setAttribute("iduser", u);
                ArrayList<Film> ls = FilmDAO.getInstance().selecAll();
                HttpSession s1 = request.getSession();
                s1.setAttribute("films", ls);
                // Chuyển hướng
                response.sendRedirect("./homeUser.jsp");
            } else { // Ngược lại -> không thành công
                response.sendRedirect("./errorReg.jsp");
            }
        } catch (Exception e) {
        }
    }

}
