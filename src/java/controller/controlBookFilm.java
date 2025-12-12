/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import dao.FilmDAO;
import dao.LichDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import model.Film;
import model.Lich;

/**
 *
 * @author nguyenbao
 */
public class controlBookFilm extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String ma_phim = request.getParameter("maphim");
        Film f = new Film();
        ArrayList<Film> list = FilmDAO.getInstance().selecAll();
        for (Film i : list) {
            if (i.getMaPhim().equals(ma_phim)) {
                f.setMaPhim(i.getMaPhim());
                f.setDaoDien(i.getDaoDien());
                f.setDoiTuongXem(i.getDoiTuongXem());
                f.setMaPhim(i.getMaPhim());
                f.setNoiDungPhim(i.getNoiDungPhim());
                f.setQuocGia(i.getQuocGia());
                f.setTenPhim(i.getTenPhim());
                f.setTheLoai(i.getTheLoai());
                f.setThoiLuongPhim(i.getThoiLuongPhim());
                f.setTrangThai(i.isTrangThai());
                // Lưu phim được chọn
                HttpSession ss = request.getSession();
                ss.setAttribute("book", f);
                // Lấy các ngày chiếu của phim
                ArrayList<Lich> ls = LichDAO.getInstance().selecAll();
                ArrayList<Lich> ds_ngay = new ArrayList<>();
                for (Lich j : ls) {
                    if (j.getTen_phim_chieu().equals(i.getTenPhim())) {
                        ds_ngay.add(j);
                    }
                }
                // Xoá trùng ngày chiếu
                int p=0, q=0;
                while (p < ds_ngay.size()-1){
                    q = p +1;
                    while (q < ds_ngay.size()) {
                        if (ds_ngay.get(p).getNgay_chieu().equals(ds_ngay.get(q).getNgay_chieu())) {
                            ds_ngay.remove(q);
                        }
                        else {
                            q++;
                        }
                    }
                    p++;
                }
                // Lưu lại mảng các ngày chiếu của phim được chọn
                ss.setAttribute("ngay",ds_ngay);
                ss.setAttribute("gio",null);
                Lich kq = new Lich();
                ss.setAttribute("KQ", kq);
                // Chuyển hướng trang
                response.sendRedirect("./bookFilm.jsp");
            }
        }
    }

}
