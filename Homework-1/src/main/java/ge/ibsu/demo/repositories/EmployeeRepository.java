package ge.ibsu.demo.repositories;
 
import ge.ibsu.demo.dto.EmployeeSummary;
import ge.ibsu.demo.entities.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
 
import java.util.List;
 
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
 
    List<Employee> findByDepartmentId(Long departmentId);
 
    @Query("SELECT e FROM Employee e WHERE " +
           "(:firstName IS NULL OR e.firstName LIKE %:firstName%) AND " +
           "(:lastName IS NULL OR e.lastName LIKE %:lastName%) AND " +
           "(:departmentId IS NULL OR e.department.id = :departmentId)")
    Page<Employee> searchEmployees(@Param("firstName") String firstName,
                                   @Param("lastName") String lastName,
                                   @Param("departmentId") Long departmentId,
                                   Pageable pageable);
 
    <T> T findByPhoneOrEmail(String phone, String email, Class<T> type);
 
    List<EmployeeSummary> findAllProjectedBy();
}