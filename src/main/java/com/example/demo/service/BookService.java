package com.example.demo.service;

import com.example.demo.model.Book;
import com.example.demo.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    // TODO: Implement a method to create a new Book
    // public Book createBook(Book book) { ... }

    // TODO: Implement a method to retrieve a Book by ID
    // public Optional<Book> getBookById(Long id) { ... }

    // TODO: Implement a method to retrieve all Books
    // public List<Book> getAllBooks() { ... }

    // TODO: Implement a method to update an existing Book
    // public Book updateBook(Long id, Book updatedBook) { ... }

    // TODO: Implement a method to delete a Book by ID
    // public boolean deleteBook(Long id) { ... }

    // TODO: Implement a method to find books by author name using the custom JPQL query from BookRepository
    // public List<Book> findBooksByAuthor(String authorName) { ... }

    // TODO: Implement a method to find books by genre name using the custom JPQL query from BookRepository
    // public List<Book> findBooksByGenre(String genreName) { ... }

    // TODO: Implement methods to manage Author and Genre relationships for a Book
    // e.g., assignAuthorToBook, addGenreToBook, removeGenreFromBook
}