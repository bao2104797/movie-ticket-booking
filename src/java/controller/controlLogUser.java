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
import model.Film;
import model.User;

/**
 *
 * @author nguyenbao
 */
public class controlLogUser extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String tai_khoan = request.getParameter("tai_khoan");
        String mat_khau = request.getParameter("mat_khau");  
        try {
            ArrayList<User> list = UserDAO.getInstance().selectAll();
            boolean flag = false;
            // Kiểm tra tài khoản có trong CSDL không
            for (User i : list) {
                if (tai_khoan.equals(i.getTaiKhoan()) && mat_khau.equals(i.getMatKhau())) {
                    flag = true;
                    // Tạo session
                    HttpSession ss = request.getSession();
                    ss.setAttribute("tennguoidung", i.getHoVaten());
                    ss.setAttribute("iduser", i);
                    // Đúng TK và MK thì không duyệt dữ liệu nữa
                    break;
                }
            }
            if (flag == false) { // Nếu không có trong CSDL
                response.sendRedirect("./errorLog.jsp");
            } else { // Nếu có trong CSDL
                // Lấy dữ liệu film cho trang chủ
                ArrayList<Film> ls = FilmDAO.getInstance().selecAll();
                HttpSession s1 = request.getSession();
                s1.setAttribute("films", ls);
                // Chuyển hướng
                response.sendRedirect("./homeUser.jsp");
            }
        } catch (Exception e) {
        }
    }

}
