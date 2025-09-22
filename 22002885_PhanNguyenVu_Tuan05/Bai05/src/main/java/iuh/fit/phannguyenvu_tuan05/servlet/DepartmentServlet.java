package iuh.fit.phannguyenvu_tuan05.servlet;

import iuh.fit.phannguyenvu_tuan05.dao.DepartmentDAO;
import iuh.fit.phannguyenvu_tuan05.dao.EmployeeDAO;
import iuh.fit.phannguyenvu_tuan05.model.Department;
import iuh.fit.phannguyenvu_tuan05.model.Employee;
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

@WebServlet("/departments")
public class DepartmentServlet extends HttpServlet {

    @Resource(name = "jdbc/www05")
    private DataSource dataSource;

    private EmployeeDAO employeeDAO;
    private DepartmentDAO departmentDAO;

    @Override
    public void init(ServletConfig config) throws ServletException {
        try {
            employeeDAO = new EmployeeDAO(dataSource);
            departmentDAO = new DepartmentDAO(dataSource);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if (action == null) {
            action = "list";
        }
        switch (action) {
            case "list":
                List<Department> allDept = departmentDAO.getAllDept();
                req.setAttribute("departments", allDept);
                req.getRequestDispatcher("department-list.jsp").forward(req, resp);
                break;

            case "new":
                req.setAttribute("departments", departmentDAO.getAllDept());
                req.getRequestDispatcher("department-form.jsp").forward(req, resp);
                break;

            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Department department = departmentDAO.getDeptById(id);

                req.setAttribute("department", department);
                req.getRequestDispatcher("department-form.jsp").forward(req, resp);
                break;

            case "delete":
                departmentDAO.deleteDept(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect("departments");
                break;


            case "viewByDeptId":
                String deptId = req.getParameter("id");
                List<Employee> employeeList;
                if (deptId != null) {
                    employeeList = employeeDAO.getEmpByDept(Integer.parseInt(deptId));
                } else {
                    employeeList = employeeDAO.getEmpByDept(1); // mac dinh dept = 1
                }
                req.setAttribute("employees", employeeList);
                req.setAttribute("departments", departmentDAO.getAllDept());
                req.getRequestDispatcher("employee-list.jsp").forward(req, resp);
                break;

            case "search":
                String keywords = req.getParameter("keywords");
                List<Department> departmentList = departmentDAO.getDeptByName(keywords);
                req.setAttribute("departments", departmentList);
                req.getRequestDispatcher("department-list.jsp").forward(req, resp);
                break;


        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id"); //lay id tu req
        int id;
        if (idParam != null && !idParam.isEmpty()) {
            id = Integer.parseInt(idParam); // co gia tri thi parse sang int va gan vao id
        } else {
            id = 0; //neu idParam null thi id =0
        }

        String name = req.getParameter("name");

        Department department = new Department(id, name);

        if (id > 0) {
            departmentDAO.updateDept(department);
        } else {
            departmentDAO.saveDept(department);
        }

        resp.sendRedirect("departments");


    }


}
