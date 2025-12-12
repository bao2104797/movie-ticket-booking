/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.VeDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import model.User;
import model.Ve;

/**
 *
 * @author nguyenbao
 */
public class controlHistory extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession ss = request.getSession();
        ArrayList<Ve> list = VeDAO.getInstance().selecAll();
        User u = (User)ss.getAttribute("iduser");
        for (Ve i : list) {
            if (i.getTai_khoan().equals(u.getTaiKhoan())) {
                
            } else {
                list.remove(i);
            }
        }
        ss.setAttribute("history", list);
        response.sendRedirect("./history.jsp");
    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

}
