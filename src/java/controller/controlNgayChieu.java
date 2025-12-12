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

public class controlNgayChieu extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String ngay_chieu = request.getParameter("ngay_chieu");
        String ten_phim_chieu = request.getParameter("ten_phim_chieu");
        ArrayList<Lich> list = LichDAO.getInstance().selecAll();
        ArrayList<Lich> ds_gio = new ArrayList<>();
        // Lấy các giờ chiếu trong ngày được chọn của phim đang chọn
        for (Lich i : list) {
            if (i.getTen_phim_chieu().equals(ten_phim_chieu) && i.getNgay_chieu().equals(ngay_chieu)) {
                ds_gio.add(i);
            }
        }
        // Xoá trùng giờ chiếu
        int p = 0, q = 0;
        while (p < ds_gio.size() - 1) {
            q = p + 1;
            while (q < ds_gio.size()) {
                if (ds_gio.get(p).getGio_chieu().equals(ds_gio.get(q).getGio_chieu())) {
                    ds_gio.remove(q);
                } else {
                    q++;
                }
            }
            p++;
        }
        HttpSession ss = request.getSession();
        // Ket qua
        Lich kq = new Lich();
        kq.setTen_phim_chieu(ten_phim_chieu);
        kq.setNgay_chieu(ngay_chieu);
        ss.setAttribute("KQ", kq);
        // Lưu danh sách giờ chiếu vào session
        ss.setAttribute("gio", ds_gio);
        response.sendRedirect("./bookFilm.jsp");
    }

}
