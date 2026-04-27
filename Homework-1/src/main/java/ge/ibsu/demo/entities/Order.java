package ge.ibsu.demo.entities;
 
import jakarta.persistence.*;
import java.time.LocalDateTime;
 
@Entity
@Table(name = "orders")
public class Order {
 
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status;
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable = false)
    private String customerName;
 
    @Column(updatable = false)
    private LocalDateTime createdAt;
 
    @PrePersist
    protected void initTimestamp() {
        this.createdAt = LocalDateTime.now();
    }
 
    public void setStatus(OrderStatus status) {
        this.status = status;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
 
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
 
    public OrderStatus getStatus() {
        return status;
    }
 
    public Long getId() {
        return id;
    }
 
    public String getCustomerName() {
        return customerName;
    }
 
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}