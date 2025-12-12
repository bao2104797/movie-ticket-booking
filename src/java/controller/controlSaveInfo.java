/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.UserDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

/**
 *
 * @author nguyenbao
 */
public class controlSaveInfo extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String ho_va_ten = request.getParameter("ho_va_ten");
        String so_dien_thoai = request.getParameter("so_dien_thoai");
        String email = request.getParameter("email");
        
        User a = new User();
       
        HttpSession ss = request.getSession();
        
        User b = (User)ss.getAttribute("iduser");
        
        a.setHoVaten(ho_va_ten);
        a.setSoDienthoai(so_dien_thoai);
        a.setEmail(email);          
        a.setTaiKhoan(b.getTaiKhoan());
        a.setMatKhau(b.getMatKhau());
        
        UserDAO.getInstance().update(b, a);
        // gán lại iduser để duy trì đăng nhập
        ss.setAttribute("iduser", a);
        
        response.sendRedirect("./accountUser.jsp");
    }
    
}
