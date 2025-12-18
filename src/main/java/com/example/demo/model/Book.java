package com.example.demo.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String isbn;

    // TODO: Implement Many-to-One relationship with Author
    // Ensure proper cascade types and @JoinColumn are set.
    // private Author author;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="author_id")
    private Author author;

    // TODO: Implement Many-to-Many relationship with Genre
    // Ensure proper cascade types and @JoinTable are set.
    // private Set<Genre> genres = new HashSet<>();

    @ManyToMany(cascade ={CascadeType.PERSIST,CascadeType.MERGE})
    @JoinTable(name="Bk", 
    joinColumns = @JoinColumn(name="genre"), 
    inverseJoinColumns = @JoinColumn (name="Book"))
    private Set<Genre> genres = new HashSet<>();


    public Book() {}

    public Book(String title, String isbn) {
        this.title = title;
        this.isbn = isbn;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public Set<Genre> getGenres() {
        return genres;
    }

    public void setGenres(Set<Genre> genres) {
        this.genres = genres;
    }

    // TODO: Add getter and setter for Author

    public void addGenre(Genre g){
        genres.add(g);
    }
    public void removeGenre(Genre g){
        genres.remove(g);
        g.setBooks(null);
    }
    // TODO: Add getter and setter for genres collection
    // Also, consider helper methods to add/remove genres to maintain bidirectional consistency
}