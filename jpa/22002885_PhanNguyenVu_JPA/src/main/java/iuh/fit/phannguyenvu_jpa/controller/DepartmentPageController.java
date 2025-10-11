package iuh.fit.phannguyenvu_jpa.controller;

import iuh.fit.phannguyenvu_jpa.model.Department;
import iuh.fit.phannguyenvu_jpa.service.DepartmentService;
import iuh.fit.phannguyenvu_jpa.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class DepartmentPageController {

    private final EmployeeService employeeService;
    private final DepartmentService departmentService;

    @GetMapping("/departments")
    public String showDepartmentsPage(@RequestParam(value = "name", required = false) String name, Model model) {

        List<Department> departments;
        if (name != null && !name.trim().isEmpty()) {
            departments = departmentService.findByDeptName(name);
        } else {
            departments = departmentService.getAllDepartments();
        }
        model.addAttribute("departments", departments);
        model.addAttribute("department", new Department());
        return "department/dept-list";
    }

    @GetMapping("/departments/add")
    public String showAddDeptForm(Model model) {
        model.addAttribute("department", new Department());
        return "department/dept-add";
    }

    @PostMapping("/departments/save")
    public String saveDept(@ModelAttribute Department department) {
        departmentService.createDepartment(department);
        return "redirect:/departments";
    }

    @GetMapping("/departments/edit/{id}")
    public String showEditDeptForm(@PathVariable int id, Model model) {
        Department department = departmentService.getDepartmentById(id);
        model.addAttribute("department", department);
        return "department/dept-edit";
    }

    @PostMapping("/departments/update")
    public String updateDept(@ModelAttribute Department department) {
        departmentService.createDepartment(department);
        return "redirect:/departments";
    }

    @DeleteMapping("/departments/delete/{id}")
    public String deleteDept(@PathVariable int id) {
        departmentService.deleteDepartment(id);
        return "redirect:/departments";
    }

    @GetMapping("/departments/{id}/employees")
    public String showEmpInDept(@PathVariable int id, Model model) {
        Department department = departmentService.getDepartmentById(id);
        if (department == null) {
            return "redirect:/departments";
        }
        model.addAttribute("department", department);
        model.addAttribute("employees", employeeService.findEmployeesByDepartment(id));
        return "employee/emp-list";
    }
}
