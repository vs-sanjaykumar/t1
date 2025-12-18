package com.example.demo.controller;

import com.example.demo.model.Author;
import com.example.demo.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    // TODO: Implement POST endpoint to create a new Author.
    // Return ResponseEntity with HTTP status 201 (Created) and the created Author.
    // @PostMapping
    // public ResponseEntity<Author> createAuthor(@RequestBody Author author) { ... }

    // TODO: Implement GET endpoint to retrieve all Authors.
    // Return ResponseEntity with HTTP status 200 (OK) and a list of Authors.
    // @GetMapping
    // public ResponseEntity<List<Author>> getAllAuthors() { ... }

    // TODO: Implement GET endpoint to retrieve an Author by ID.
    // Return ResponseEntity with HTTP status 200 (OK) if found, or 404 (Not Found) if not.
    // @GetMapping("/{id}")
    // public ResponseEntity<Author> getAuthorById(@PathVariable Long id) { ... }

    // TODO: Implement PUT endpoint to update an existing Author.
    // Return ResponseEntity with HTTP status 200 (OK) if updated, or 404 (Not Found) if ID not found.
    // @PutMapping("/{id}")
    // public ResponseEntity<Author> updateAuthor(@PathVariable Long id, @RequestBody Author author) { ... }

    // TODO: Implement DELETE endpoint to delete an Author by ID.
    // Return ResponseEntity with HTTP status 204 (No Content) if deleted, or 404 (Not Found) if ID not found.
    // @DeleteMapping("/{id}")
    // public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) { ... }

    // TODO: Implement additional endpoints for managing Author's relationships (AuthorProfile, Books)
    // For example, to assign a profile to an author or add/remove books.
}