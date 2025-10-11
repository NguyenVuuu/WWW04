package iuh.fit.phannguyenvu_jpa.controller;

import iuh.fit.phannguyenvu_jpa.model.Department;
import iuh.fit.phannguyenvu_jpa.model.Employee;
import iuh.fit.phannguyenvu_jpa.repository.DepartmentRepository;
import iuh.fit.phannguyenvu_jpa.service.DepartmentService;
import iuh.fit.phannguyenvu_jpa.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@CrossOrigin(origins = "*")
public class DepartmentController {
    private final DepartmentService departmentService;
    private final DepartmentRepository departmentRepository;

    public DepartmentController(DepartmentService departmentService, DepartmentRepository departmentRepository) {
        this.departmentService = departmentService;
        this.departmentRepository = departmentRepository;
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

    @PutMapping("/{id}")
    public Department updateDepartment(@PathVariable int id, @RequestBody Department department) {
        Department existing = departmentService.getDepartmentById(id);
        if (existing == null) return null;
        existing.setName(department.getName());
        return departmentService.createDepartment(existing);
    }

    @DeleteMapping("/{id}")
    public void deleteDepartment(@PathVariable int id) {
        departmentService.deleteDepartment(id);
    }


    public List<Employee> getEmployeesByDepartmentId(int id) {
        Department department = departmentRepository.findById(id).orElse(null);
        if (department == null) {
            return List.of();
        }
        return (List<Employee>) department.getEmployees();
    }
}
