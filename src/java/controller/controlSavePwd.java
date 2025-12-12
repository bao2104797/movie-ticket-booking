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
public class controlSavePwd extends HttpServlet {

    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String pwd_old = request.getParameter("pwd_old");
        String pwd_new1 = request.getParameter("pwd_new1");
        String pwd_new2 = request.getParameter("pwd_new2");
        
        User temp = new User();
        
        HttpSession ss = request.getSession();
        
        User main = (User)ss.getAttribute("iduser");
        
        temp.setHoVaten(main.getHoVaten());
        temp.setTaiKhoan(main.getTaiKhoan());
        temp.setSoDienthoai(main.getSoDienthoai());
        temp.setEmail(main.getEmail());
        
        if (pwd_old.equals(main.getMatKhau()) && pwd_new1.equals(pwd_new2)) {
            temp.setMatKhau(pwd_new1);
            UserDAO.getInstance().update(main, temp);
            ss.setAttribute("iduser", temp);   
            response.sendRedirect("./accountUser.jsp");
        }   else {
            response.sendRedirect("./errorChange.jsp");
        }
        
        
    }

}
