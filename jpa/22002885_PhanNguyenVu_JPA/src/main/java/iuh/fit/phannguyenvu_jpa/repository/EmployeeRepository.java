package iuh.fit.phannguyenvu_jpa.repository;

import iuh.fit.phannguyenvu_jpa.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    //c1: get emp co salary > value
    List<Employee> findBySalaryGreaterThan(Double salary);

    //c2:jpql query
    @Query("SELECT e FROM Employee e WHERE e.salary > :salary")
    List<Employee> findEmployeesWithSalaryGreaterThan(@Param("salary") Double salary);

    //c3:native sql
    @Query(value = "SELECT * FROM employees  WHERE salary > :salary", nativeQuery = true)
    List<Employee> findEmployeesWithSalaryGreaterThanNative(@Param("salary") Double salary);

    //tim emp theo id
//    Employee findEmpById(@Param("id") Integer id);

    //tim emp theo name
    @Query("SELECT e FROM Employee e WHERE e.name = :emp_name")
    List<Employee> findEmpByName(@Param("emp_name") String emp_name);

    //tim emp theo depart
    @Query("SELECT e FROM Employee e WHERE e.department.id = :dept_id")
    List<Employee> findEmployeesByDepartment(@Param("dept_id") Integer dept_id);


}
