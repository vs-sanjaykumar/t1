package com.example.demo.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // TODO: Implement One-to-One relationship with AuthorProfile
    // Ensure proper cascade types and mappedBy are set.

    // TODO: Implement One-to-Many relationship with Book
    // Ensure proper cascade types and mappedBy are set.
    // private Set<Book> books = new HashSet<>();

    @OneToOne(cascade=CascadeType.ALL ,mappedBy="author")
    private AuthorProfile ar;

    @OneToMany(cascade=CascadeType.ALL,orphanRemoval=true,mappedBy="author")
    private Set<Book> books = new HashSet<>();


    public Author() {}

    public Author(String name) {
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

    public AuthorProfile getAr() {
        return ar;
    }

    public void setAr(AuthorProfile ar) {
        this.ar = ar;
    }

    public Set<Book> getBooks() {
        return books;
    }

    public void setBooks(Set<Book> books) {
        this.books = books;
    }
    
    public void addBook(Book book){
        books.add(book);
        book.setAuthor(this);
    }

    public void removeBook(Book book){
        books.remove(book);
        book.setAuthor(null);
    }


    // TODO: Add getter and setter for AuthorProfile

    // TODO: Add getter and setter for books collection
    // Also, consider helper methods to add/remove books to maintain bidirectional consistency
}