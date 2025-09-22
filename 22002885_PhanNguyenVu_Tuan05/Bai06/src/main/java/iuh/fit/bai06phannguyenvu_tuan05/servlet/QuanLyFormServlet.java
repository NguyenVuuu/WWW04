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
import java.util.List;

@WebServlet("/quan-ly")
public class QuanLyFormServlet extends HttpServlet {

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
        String action = req.getParameter("action");

        if ("delete".equals(action)) {
            String mattStr = req.getParameter("matt");
            if (mattStr != null) {
                try {
                    int matt = Integer.parseInt(mattStr);
                    danhSachTinTucQuanLy.xoaTin(matt);
                } catch (NumberFormatException ignored) {
                }
            }
            resp.sendRedirect(req.getContextPath() + "/quan-ly");
            return;
        }

        // Nếu không phải xóa thì load danh sách
        String madmParam = req.getParameter("madm");
        int madm = 0;
        if (madmParam != null && !madmParam.isEmpty()) {
            try {
                madm = Integer.parseInt(madmParam);
            } catch (NumberFormatException ignored) {
            }
        }
        List<TinTuc> tinTucList = danhSachTinTucQuanLy.getTinTheoDanhMuc(madm);
        req.setAttribute("tinList", tinTucList);
        req.getRequestDispatcher("/QuanLyForm.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String mattStr = req.getParameter("matt");
        if (mattStr != null) {
            try {
                int matt = Integer.parseInt(mattStr);
                danhSachTinTucQuanLy.xoaTin(matt);
            } catch (NumberFormatException ignored) {
            }
        }
        resp.sendRedirect(req.getContextPath() + "/quan-ly");
    }
}
