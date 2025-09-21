package iuh.fit.phannguyenvu_jpa.controller;

import iuh.fit.phannguyenvu_jpa.model.Employee;
import iuh.fit.phannguyenvu_jpa.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.findAll();
    }

    @GetMapping("/id/{id}")
    public Employee getEmployeeById(@PathVariable int id) {
        return employeeService.findEmpById(id);
    }

    @GetMapping("/name/{name}")
    public List<Employee> findEmpByName(@PathVariable String name) {
        return employeeService.findEmpByName(name);
    }

    @GetMapping("/salary/{salary}")
    public List<Employee> findEmployeesWithSalaryGreaterThan(@PathVariable Double salary) {
        return employeeService.findEmployeesWithSalaryGreaterThan(salary);
    }

    @PostMapping
    public Employee saveEmployee(@RequestBody Employee employee) {
        return employeeService.saveEmployee(employee);
    }


}
