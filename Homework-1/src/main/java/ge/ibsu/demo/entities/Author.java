package ge.ibsu.demo.entities;
 
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
 
@Entity
@Table(name = "authors")
public class Author {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable = false)
    private String name;
 
    @OneToMany(mappedBy = "author", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Book> books = new ArrayList<>();
 
    public void setName(String name) {
        this.name = name;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public void setBooks(List<Book> books) {
        this.books = books;
    }
 
    public String getName() {
        return name;
    }
 
    public Long getId() {
        return id;
    }
 
    public List<Book> getBooks() {
        return books;
    }
}