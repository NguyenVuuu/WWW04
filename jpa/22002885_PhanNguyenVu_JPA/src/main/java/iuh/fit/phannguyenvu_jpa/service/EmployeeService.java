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

    public List<Employee> findEmployeesByDepartment(Integer id) {
        return employeeRepository.findEmployeesByDepartment(id);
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

    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }



}
