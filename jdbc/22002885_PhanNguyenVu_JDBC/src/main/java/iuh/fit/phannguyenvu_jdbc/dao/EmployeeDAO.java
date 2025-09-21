package iuh.fit.phannguyenvu_jdbc.dao;

import iuh.fit.phannguyenvu_jdbc.model.Employee;

import java.util.List;

public interface EmployeeDAO {
    void save(Employee employee);
    void update(Employee employee);
    Employee getById(int id);
    List<Employee> getAll();
    void deleteBydId(int id);
    Employee findById(int id);
    List<Employee> findAll();
}
