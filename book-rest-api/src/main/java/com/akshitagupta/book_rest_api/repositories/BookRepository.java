package com.akshitagupta.book_rest_api.repositories;
import com.akshitagupta.book_rest_api.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {
}
