package iuh.fit.phannguyenvu_jpa.service;

import iuh.fit.phannguyenvu_jpa.model.Employee;
import iuh.fit.phannguyenvu_jpa.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository employeeRepository;

    public EmployeeService(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }


    public Employee findEmpById(Integer id) {
        return employeeRepository.findById(id).orElse(null);
    }

    public List<Employee> findEmpByName(String name) {
        return employeeRepository.findEmpByName(name);
    }

    public List<Employee> findEmployeesWithSalaryGreaterThan(Double salary) {
        return employeeRepository.findEmployeesWithSalaryGreaterThan(salary);
    }

    public List<Employee> findEmployeesByDepartment(int deptId) {
        return employeeRepository.findEmployeesByDepartment(deptId);
    }

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(int id, Employee employee) {
        return employeeRepository.findById(id).map(emp -> {
            emp.setName(employee.getName());
            emp.setRole(employee.getRole());
            emp.setSalary(employee.getSalary());
            emp.setDepartment(employee.getDepartment());
            return employeeRepository.save(emp);
        }).orElse(null);
    }

    public void deleteEmployee(int id) {
        employeeRepository.deleteById(id);
    }


}
