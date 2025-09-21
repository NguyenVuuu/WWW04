package iuh.fit.phannguyenvu_jdbc.controller;

import iuh.fit.phannguyenvu_jdbc.dao.EmployeeDAO;
import iuh.fit.phannguyenvu_jdbc.model.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeDAO employeeDAO;

    public EmployeeController(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    @PostMapping
    public void create(@RequestBody Employee employee) {
        employeeDAO.save(employee);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable int id, @RequestBody Employee employee) {
        employee.setId(id);
        employeeDAO.update(employee);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        employeeDAO.deleteBydId(id);
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable int id) {
        return employeeDAO.getById(id);
    }

    @GetMapping
    public List<Employee> getAll() {
        return employeeDAO.getAll();
    }

//    @GetMapping("/{id}")
//    public Employee findById(@PathVariable int id) {
//        return employeeDAO.findById(id);
//    }
//
//    @GetMapping
//    public List<Employee> findAll() {
//        return employeeDAO.findAll();
//    }
}
