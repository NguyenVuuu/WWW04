package iuh.fit.phannguyenvu_tuan05.servlet;

import iuh.fit.phannguyenvu_tuan05.dao.DepartmentDAO;
import iuh.fit.phannguyenvu_tuan05.dao.EmployeeDAO;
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

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {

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
                List<Employee> allEmp = employeeDAO.getAllEmp();
                req.setAttribute("employees", allEmp);
                req.getRequestDispatcher("employee-list.jsp").forward(req, resp);
                break;

            case "new":
                req.setAttribute("departments", departmentDAO.getAllDept());
                req.getRequestDispatcher("employee-form.jsp").forward(req, resp);
                break;

            case "edit":
                int id = Integer.parseInt(req.getParameter("id"));
                Employee existingEmp = employeeDAO.findById(id);

                req.setAttribute("employees", existingEmp);
                req.setAttribute("departments", departmentDAO.getAllDept());

                req.getRequestDispatcher("employee-form.jsp").forward(req, resp);
                break;

            case "delete":
                employeeDAO.deleteEmp(Integer.parseInt(req.getParameter("id")));
                resp.sendRedirect("employees");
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
        double salary = Double.parseDouble(req.getParameter("salary"));
        int deptId = Integer.parseInt(req.getParameter("departmentId"));

        Employee employee = new Employee(id, name, salary, deptId);

        if (id > 0) {
            employeeDAO.updateEmp(employee);
        } else {
            employeeDAO.saveEmp(employee);
        }

        resp.sendRedirect("employees");
    }


}
