package controller;

import dao.LichDAO;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.util.ArrayList;
import model.Lich;

/**
 *
 * @author nguyenbao
 */
public class controlGioChieu extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String gio_chieu = request.getParameter("gio_chieu");
        String ngay_chieu = request.getParameter("ngay_chieu");
        String ten_phim_chieu = request.getParameter("ten_phim_chieu");
        ArrayList<Lich> list = LichDAO.getInstance().selecAll();
        for (Lich i : list) {
            if (i.getTen_phim_chieu().equals(ten_phim_chieu) && i.getNgay_chieu().equals(ngay_chieu) && i.getGio_chieu().equals(gio_chieu)) {
                HttpSession ss = request.getSession();
                // Kết quả
                Lich kq = new Lich();
                kq.setTen_phim_chieu(ten_phim_chieu);
                kq.setNgay_chieu(ngay_chieu);
                kq.setGio_chieu(gio_chieu);
                ArrayList<Lich> ls = LichDAO.getInstance().selecAll();
                // Lấy mã phòng và số lượng vé của phòng
                for (Lich j : ls) {
                    if (j.getTen_phim_chieu().equals(kq.getTen_phim_chieu())) {
                        if (j.getNgay_chieu().equals(kq.getNgay_chieu())) {
                            if (j.getGio_chieu().equals(kq.getGio_chieu())) {
                                kq.setMa_phong(j.getMa_phong());
                                kq.setSo_luong(j.getSo_luong());
                                break;
                            }
                        }
                    }
                }
                ss.setAttribute("KQ", kq);
                // Chuyển hướng trang
                response.sendRedirect("./bookFilm.jsp");
                break;
            }
        }
    }

}
