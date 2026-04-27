package ge.ibsu.demo.entities;
 
import jakarta.persistence.*;
 
@Entity
@Table(name = "books")
public class Book {
 
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable = false)
    private String title;
 
    public void setAuthor(Author author) {
        this.author = author;
    }
 
    public void setId(Long id) {
        this.id = id;
    }
 
    public void setTitle(String title) {
        this.title = title;
    }
 
    public Author getAuthor() {
        return author;
    }
 
    public Long getId() {
        return id;
    }
 
    public String getTitle() {
        return title;
    }
}