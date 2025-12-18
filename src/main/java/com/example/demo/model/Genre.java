package com.example.demo.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Genre {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // TODO: Implement Many-to-Many relationship with Book
    // Ensure proper cascade types and mappedBy are set.
     @ManyToMany(mappedBy = "genres")
     private Set<Book> books = new HashSet<>();

    public Genre() {}

    public Genre(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Set<Book> getBooks() {
        return books;
    }

    public void setBooks(Set<Book> books) {
        this.books = books;
    }

    public void addBook(Book b){
        books.add(b);
        b.addGenre(this);
    }
    public void removeBook(Book b){
        books.remove(b);
        b.addGenre(null);
    }
    // TODO: Add getter and setter for books collection
    // Also, consider helper methods to add/remove books to maintain bidirectional consistency
}