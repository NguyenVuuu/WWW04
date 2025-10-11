package iuh.fit.phannguyenvu_jpa.repository;

import iuh.fit.phannguyenvu_jpa.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Integer> {
    @Query("SELECT d FROM Department d WHERE d.name LIKE CONCAT('%',:dept_name,'%')")
    List<Department> findByDeptName(@Param("dept_name") String name);
}
