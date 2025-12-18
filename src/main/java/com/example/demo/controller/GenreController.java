package com.example.demo.controller;

import com.example.demo.model.Genre;
import com.example.demo.service.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    @Autowired
    private GenreService genreService;

    // TODO: Implement POST endpoint to create a new Genre.
    // Return ResponseEntity with HTTP status 201 (Created) and the created Genre.
    // @PostMapping
    // public ResponseEntity<Genre> createGenre(@RequestBody Genre genre) { ... }

    // TODO: Implement GET endpoint to retrieve all Genres.
    // Return ResponseEntity with HTTP status 200 (OK) and a list of Genres.
    // @GetMapping
    // public ResponseEntity<List<Genre>> getAllGenres() { ... }

    // TODO: Implement GET endpoint to retrieve a Genre by ID.
    // Return ResponseEntity with HTTP status 200 (OK) if found, or 404 (Not Found) if not.
    // @GetMapping("/{id}")
    // public ResponseEntity<Genre> getGenreById(@PathVariable Long id) { ... }

    // TODO: Implement PUT endpoint to update an existing Genre.
    // Return ResponseEntity with HTTP status 200 (OK) if updated, or 404 (Not Found) if ID not found.
    // @PutMapping("/{id}")
    // public ResponseEntity<Genre> updateGenre(@PathVariable Long id, @RequestBody Genre genre) { ... }

    // TODO: Implement DELETE endpoint to delete a Genre by ID.
    // Return ResponseEntity with HTTP status 204 (No Content) if deleted, or 404 (Not Found) if ID not found.
    // @DeleteMapping("/{id}")
    // public ResponseEntity<Void> deleteGenre(@PathVariable Long id) { ... }

    // TODO: Implement additional endpoints for managing Genre's relationships (Books)
    // For example, to add/remove books to/from a genre.
}