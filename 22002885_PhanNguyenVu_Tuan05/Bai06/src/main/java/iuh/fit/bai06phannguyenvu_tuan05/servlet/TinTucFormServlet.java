package iuh.fit.bai06phannguyenvu_tuan05.servlet;

import iuh.fit.bai06phannguyenvu_tuan05.dao.DanhSachTinTucQuanLy;
import iuh.fit.bai06phannguyenvu_tuan05.model.TinTuc;
import jakarta.annotation.Resource;
import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import javax.sql.DataSource;
import java.io.IOException;

@WebServlet("/tin-form")
public class TinTucFormServlet extends HttpServlet {

    @Resource(name = "jdbc/www06")
    private DataSource dataSource;
    private DanhSachTinTucQuanLy danhSachTinTucQuanLy;

    @Override
    public void init(ServletConfig config) throws ServletException {
        try {
            danhSachTinTucQuanLy = new DanhSachTinTucQuanLy(dataSource);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("danhmucList", danhSachTinTucQuanLy.getDanhSachDanhMuc());
        req.getRequestDispatcher("/TinTucForm.jsp").forward(req, resp);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String mattStr = req.getParameter("matt");
        String tieude = req.getParameter("tieude");
        String noidung = req.getParameter("noidungtt");
        String lienket = req.getParameter("lienket");
        String madmStr = req.getParameter("madm");

        int madm = 0;
        try {
            madm = Integer.parseInt(madmStr);
        } catch (NumberFormatException ignored) {
        }

        boolean ok;
        if (mattStr != null && !mattStr.isEmpty()) { // update
            try {
                int matt = Integer.parseInt(mattStr);
                TinTuc t = new TinTuc(matt, tieude, noidung, lienket, madm);
                ok = danhSachTinTucQuanLy.capNhatTin(t);
            } catch (NumberFormatException e) {
                ok = false;
            }
        } else { // insert
            TinTuc t = new TinTuc(tieude, noidung, lienket, madm);
            ok = danhSachTinTucQuanLy.themTin(t);
        }

        if (ok) {
            resp.sendRedirect(req.getContextPath() + "/danh-sach");
        } else {
            req.setAttribute("error", "Không thể lưu tin tức");
            req.setAttribute("danhmucList", danhSachTinTucQuanLy.getDanhSachDanhMuc());
            req.getRequestDispatcher("/TinTucForm.jsp").forward(req, resp);
        }
    }

}
