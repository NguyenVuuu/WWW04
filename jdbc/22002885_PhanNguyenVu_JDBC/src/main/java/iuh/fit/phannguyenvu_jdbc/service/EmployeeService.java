package iuh.fit.phannguyenvu_jdbc.service;

import iuh.fit.phannguyenvu_jdbc.dao.EmployeeDAO;
import iuh.fit.phannguyenvu_jdbc.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    @Autowired
    private final EmployeeDAO employeeDAO;

    public EmployeeService(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    public void save(Employee employee) {
        employeeDAO.save(employee);
    }

    public void update(Employee employee) {
        employeeDAO.update(employee);
    }


    public Employee getById(int id) {
        return employeeDAO.getById(id);
    }

    public List<Employee> getAll() {
        return employeeDAO.getAll();
    }

    public void deleteById(int id) {
        employeeDAO.deleteBydId(id);
    }

    public Employee findById(int id) {
        return employeeDAO.findById(id);
    }

    public List<Employee> findAll() {
        return employeeDAO.findAll();
    }
}
