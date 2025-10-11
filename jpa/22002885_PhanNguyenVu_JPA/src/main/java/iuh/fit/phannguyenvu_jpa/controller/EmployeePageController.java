package iuh.fit.phannguyenvu_jpa.controller;

import iuh.fit.phannguyenvu_jpa.model.Department;
import iuh.fit.phannguyenvu_jpa.model.Employee;
import iuh.fit.phannguyenvu_jpa.service.DepartmentService;
import iuh.fit.phannguyenvu_jpa.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class EmployeePageController {
    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    @GetMapping("/employees")
    public String showEmployeePage(@RequestParam(value = "name", required = false) String name,
                                   @RequestParam(value = "salary", required = false) Double salary,
                                   Model model) {
        List<Employee> employees;
        if (name != null && !name.trim().isEmpty()) {
            employees = employeeService.findEmpByName(name);
        } else if (salary != null) {
            employees = employeeService.findEmployeesWithSalaryGreaterThan(salary);
        } else {
            employees = employeeService.findAll();
        }
        model.addAttribute("employees", employees);
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "employee/emp-list";
    }

    @GetMapping("employees/add")
    public String showAddForm(Model model) {
        model.addAttribute("employee", new Employee());
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "employee/emp-add";
    }

    @PostMapping("/employees/save")
    public String saveEmp(@RequestParam String name,
                          @RequestParam String role,
                          @RequestParam double salary,
                          @RequestParam int deptId) {
        Department department = departmentService.getDepartmentById(deptId);
        Employee employee = new Employee();
        employee.setName(name);
        employee.setRole(role);
        employee.setSalary(salary);
        employee.setDepartment(department);

        employeeService.saveEmployee(employee);

        return "redirect:/employees";
    }

    @GetMapping("/employees/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Employee emp = employeeService.findEmpById(id);
        model.addAttribute("employee", emp);
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "employee/emp-edit";
    }

    @PostMapping("/employees/update")
    public String updateEmployee(@ModelAttribute Employee employee,
                                 @RequestParam int departmentId) {
        Department dept = departmentService.getDepartmentById(departmentId);
        employee.setDepartment(dept);
        employeeService.updateEmployee(employee.getId(), employee);
        return "redirect:/employees";
    }


    @DeleteMapping("/employees/delete/{id}")
    public String deleteEmp(@PathVariable int id) {
        employeeService.deleteEmployee(id);
        return "redirect:/employees";
    }


}
