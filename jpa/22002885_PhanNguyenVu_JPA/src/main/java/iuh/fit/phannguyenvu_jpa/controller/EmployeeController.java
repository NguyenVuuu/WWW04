package iuh.fit.phannguyenvu_jpa.controller;

import iuh.fit.phannguyenvu_jpa.model.Department;
import iuh.fit.phannguyenvu_jpa.model.Employee;
import iuh.fit.phannguyenvu_jpa.service.DepartmentService;
import iuh.fit.phannguyenvu_jpa.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class EmployeeController {
    private final EmployeeService employeeService;
    private final DepartmentService departmentService;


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

    @GetMapping("/department/{deptId}")
    public List<Employee> findEmployeesByDepartment(@PathVariable int deptId) {
        return employeeService.findEmployeesByDepartment(deptId);
    }

    @PostMapping
    public Employee saveEmployee(@RequestBody Employee employee) {
        if (employee.getDepartment() != null && employee.getDepartment().getId() != null) {
            Department department = departmentService.getDepartmentById(employee.getDepartment().getId());
            employee.setDepartment(department);
        }
        return employeeService.saveEmployee(employee);
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable int id, @RequestBody Employee employee) {
        if (employee.getDepartment() != null && employee.getDepartment().getId() != null) {
            Department department = departmentService.getDepartmentById(employee.getDepartment().getId());
            employee.setDepartment(department);
        } else {
            employee.setDepartment(null);
        }
        return employeeService.updateEmployee(id, employee);
    }

    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable int id) {
        employeeService.deleteEmployee(id);
    }


}
