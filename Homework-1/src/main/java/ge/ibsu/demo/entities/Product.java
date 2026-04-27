package ge.ibsu.demo.entities;
 
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
 
@Entity
@Table(name = "products")
public class Product {
 
    @Column(nullable = false)
    private BigDecimal price;
 
    @Column(nullable = false, length = 100)
    private String name;
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(updatable = false)
    private LocalDateTime createdAt;
 
    @Column(length = 60)
    private String category;
 
    @PrePersist
    protected void assignCreationTime() {
        this.createdAt = LocalDateTime.now();
    }
 
    public void setPrice(BigDecimal price) {
        this.price = price;
    }
 
    public void setName(String name) {
        this.name = name;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
 
    public void setCategory(String category) {
        this.category = category;
    }
 
    public BigDecimal getPrice() {
        return price;
    }
 
    public String getName() {
        return name;
    }
 
    public Long getId() {
        return id;
    }
 
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
 
    public String getCategory() {
        return category;
    }
}