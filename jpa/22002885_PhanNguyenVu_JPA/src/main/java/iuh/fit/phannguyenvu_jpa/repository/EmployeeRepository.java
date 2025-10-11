package iuh.fit.phannguyenvu_jpa.repository;

import iuh.fit.phannguyenvu_jpa.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findBySalaryGreaterThan(Double salary);

    @Query("SELECT e FROM Employee e WHERE e.salary > :salary")
    List<Employee> findEmployeesWithSalaryGreaterThan(@Param("salary") Double salary);

    @Query(value = "SELECT * FROM employees  WHERE salary > :salary", nativeQuery = true)
    List<Employee> findEmployeesWithSalaryGreaterThanNative(@Param("salary") Double salary);

    @Query("SELECT e FROM Employee e WHERE e.name LIKE CONCAT('%', :emp_name,'%')")
    List<Employee> findEmpByName(@Param("emp_name") String emp_name);

    @Query("SELECT e FROM Employee e WHERE e.department.id = :dept_id")
    List<Employee> findEmployeesByDepartment(@Param("dept_id") Integer dept_id);


}
