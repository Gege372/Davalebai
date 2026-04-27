package ge.ibsu.demo.repositories;
 
import ge.ibsu.demo.dto.DepartmentInfoDTO;
import ge.ibsu.demo.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
 
import java.util.List;
 
public interface DepartmentRepository extends JpaRepository<Department, Long> {
 
    @Query("SELECT d FROM Department d " +
           "WHERE (:countryName IS NULL OR d.location.country LIKE %:countryName%) " +
           "AND (:cityName IS NULL OR d.location.city LIKE %:cityName%)")
    List<DepartmentInfoDTO> searchDepartments(@Param("countryName") String countryName,
                                              @Param("cityName") String cityName);
 
    @Query("SELECT DISTINCT d FROM Department d JOIN FETCH d.employees")
    List<Department> findAllWithEmployees();
}
 