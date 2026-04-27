package ge.ibsu.demo.repositories;
 
import ge.ibsu.demo.entities.Order;
import ge.ibsu.demo.entities.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
 
import java.util.List;
 
public interface OrderRepository extends JpaRepository<Order, Long> {
 
    @Query("SELECT o FROM Order o " +
           "WHERE o.status = :orderStatus " +
           "AND LOWER(o.customerName) LIKE LOWER(CONCAT('%', :name, '%')) " +
           "ORDER BY o.createdAt DESC")
    List<Order> searchOrders(@Param("name") String customerName,
                             @Param("orderStatus") OrderStatus status);
}