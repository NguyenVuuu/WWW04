package iuh.fit.phannguyenvu_jpa.controller;

import iuh.fit.phannguyenvu_jpa.model.Department;
import iuh.fit.phannguyenvu_jpa.model.Employee;
import iuh.fit.phannguyenvu_jpa.service.DepartmentService;
import iuh.fit.phannguyenvu_jpa.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @GetMapping
    public List<Department> getAllDepartments() {
        return departmentService.getAllDepartments();
    }

    @GetMapping("/id/{id}")
    public Department getDepartmentById(@PathVariable Integer id) {
        return departmentService.getDepartmentById(id);
    }

    @GetMapping("/name/{name}")
    public List<Department> findByDeptName(@PathVariable String name) {
        return departmentService.findByDeptName(name);
    }

    @PostMapping
    public Department createDepartment(@RequestBody Department department) {
        return departmentService.createDepartment(department);
    }


    @DeleteMapping("/id/{id}")
    public void deleteDepartment(@PathVariable int id) {
        departmentService.deleteDepartment(id);
    }


}
