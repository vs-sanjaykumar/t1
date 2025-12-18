package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    // TODO: Implement POST endpoint to create a new Book.
    // Return ResponseEntity with HTTP status 201 (Created) and the created Book.
    // @PostMapping
    // public ResponseEntity<Book> createBook(@RequestBody Book book) { ... }

    // TODO: Implement GET endpoint to retrieve all Books.
    // Return ResponseEntity with HTTP status 200 (OK) and a list of Books.
    // @GetMapping
    // public ResponseEntity<List<Book>> getAllBooks() { ... }

    // TODO: Implement GET endpoint to retrieve a Book by ID.
    // Return ResponseEntity with HTTP status 200 (OK) if found, or 404 (Not Found) if not.
    // @GetMapping("/{id}")
    // public ResponseEntity<Book> getBookById(@PathVariable Long id) { ... }

    // TODO: Implement PUT endpoint to update an existing Book.
    // Return ResponseEntity with HTTP status 200 (OK) if updated, or 404 (Not Found) if ID not found.
    // @PutMapping("/{id}")
    // public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book book) { ... }

    // TODO: Implement DELETE endpoint to delete a Book by ID.
    // Return ResponseEntity with HTTP status 204 (No Content) if deleted, or 404 (Not Found) if ID not found.
    // @DeleteMapping("/{id}")
    // public ResponseEntity<Void> deleteBook(@PathVariable Long id) { ... }

    // TODO: Implement GET endpoint to find books by author's name using the service layer.
    // Return ResponseEntity with HTTP status 200 (OK).
    // @GetMapping("/byAuthorName")
    // public ResponseEntity<List<Book>> getBooksByAuthorName(@RequestParam String authorName) { ... }

    // TODO: Implement GET endpoint to find books by genre name using the service layer.
    // Return ResponseEntity with HTTP status 200 (OK).
    // @GetMapping("/byGenreName")
    // public ResponseEntity<List<Book>> getBooksByGenreName(@RequestParam String genreName) { ... }

    // TODO: Implement additional endpoints for managing Book's relationships (Author, Genres)
    // For example, to assign an author to a book or add/remove genres.
}