package com.example.demo.model;

import jakarta.persistence.*;

@Entity
public class AuthorProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String bio;

    // TODO: Implement One-to-One relationship with Author
    // This should be the owning side (AuthorProfile owns the foreign key).
    // Ensure proper cascade types and @JoinColumn are set.
    // private Author author;

    @OneToOne()
    @JoinColumn(name="author_id")
    private Author author;

    public AuthorProfile() {}

    public AuthorProfile(String bio) {
        this.bio = bio;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    
    // TODO: Add getter and setter for Author
}