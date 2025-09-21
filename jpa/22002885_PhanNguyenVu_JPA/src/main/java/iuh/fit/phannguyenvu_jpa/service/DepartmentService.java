package iuh.fit.phannguyenvu_jpa.service;

import iuh.fit.phannguyenvu_jpa.model.Department;
import iuh.fit.phannguyenvu_jpa.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    private final DepartmentRepository departmentRepository;

    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    public List<Department> getAllDepartments() {
        return departmentRepository.findAll();
    }

    public Department getDepartmentById(int id) {
        return departmentRepository.findById(id).orElse(null);
    }

    public List<Department> findByDeptName(String deptName) {
        return departmentRepository.findByDeptName(deptName);
    }


    public Department createDepartment(Department department) {
        return departmentRepository.save(department);
    }


    public void deleteDepartment(int id) {
        departmentRepository.deleteById(id);
    }


}
