package com.example.demo.repository;

import com.example.demo.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import com.example.demo.model.Genre;
import java.util.Set;


@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // TODO: Add a custom JPQL query to find books by an author's name.
    @Query("select b from Book b where b.author.name=:authorName")
     List<Book> findBooksByAuthorName(@Param("authorName") String authorName);

    // TODO: Add another custom JPQL query to find books by genre name.
    @Query("select b from Book b joins b.genres g where g.name = :genreName")
     List<Book> findBooksByGenreName(@Param("genreName") String genreName);
}