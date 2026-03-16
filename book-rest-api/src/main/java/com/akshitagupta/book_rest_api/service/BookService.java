package com.akshitagupta.book_rest_api.service;

import com.akshitagupta.book_rest_api.entity.Book;
import java.util.List;

public interface BookService {
    List<Book> getAllBooks();     // Return all books
    Book getBookById(int id);     // Get book by ID
    Book addBook(Book book);      // Add a new book
    Book updateBook(int id, Book book);  // Update book by ID
    void deleteBook(int id);      // Delete a book by ID
}
