package controller;

import dao.FilmDAO;
import dao.LichDAO;
import dao.VeDAO;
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
import model.User;
import model.Ve;

public class controlAccept extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String temp = request.getParameter("sove");
        int sovedat = Integer.parseInt(temp);
        // Lấy kết quả của người dùng đã chọn
        HttpSession ss = request.getSession();
        Lich l = (Lich) ss.getAttribute("KQ");
        User u = (User) ss.getAttribute("iduser");

        if (l.getNgay_chieu() == null || l.getGio_chieu() == null) {

        } else { // Nếu người dùng đã chọn ngày, giờ chiếu
            // Tạo vé được người dùng chọn
            Ve v = new Ve();
            v.setTai_khoan(u.getTaiKhoan());
            v.setTen_phim(l.getTen_phim_chieu());
            v.setNgay_chieu(l.getNgay_chieu());
            v.setGio_chieu(l.getGio_chieu());
            v.setMa_phong(l.getMa_phong());
            // Gán mã phim
            ArrayList<Film> ds_film = FilmDAO.getInstance().selecAll();
            for (Film i : ds_film) {
                if (i.getTenPhim().equals(l.getTen_phim_chieu())) {
                    v.setMa_phim(i.getMaPhim());
                    break;
                }
            }
            // Thêm vé vào CSDL
            for (int i = 0; i < sovedat; i++) {
                int stt = l.getSo_luong() - i;
                v.setMa_ve(u.getTaiKhoan() +"-" + stt +"-" + v.getGio_chieu() +"-" + v.getNgay_chieu() +"-" + l.getTen_phim_chieu());
                VeDAO.getInstance().insert(v);
            }
            // Cập nhật lại số vé hiện còn khả dụng của suất chiếu phim đó
            l.setSo_luong(l.getSo_luong() - sovedat);
            ArrayList<Lich> list = LichDAO.getInstance().selecAll();
            for (Lich i : list) {
                if (i.getMa_phong().equals(l.getMa_phong())) {
                    if (i.getTen_phim_chieu().equals(l.getTen_phim_chieu())) {
                        if (i.getNgay_chieu().equals(l.getNgay_chieu())) {
                            if (i.getGio_chieu().equals(l.getGio_chieu())) {
                                  LichDAO.getInstance().update(i, l);
                            }
                        }
                    }
                }
            }
            // Gỡ các session tạm
            ss.removeAttribute("KQ");
            ss.removeAttribute("gio");
            ss.removeAttribute("ngay");
            ss.setAttribute("giaTien", sovedat*45000);
            response.sendRedirect("./thanhtoan.jsp");
        }

    }

}
