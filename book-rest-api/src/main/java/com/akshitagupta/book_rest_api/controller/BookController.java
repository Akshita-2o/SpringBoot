package com.akshitagupta.book_rest_api.controller;

import com.akshitagupta.book_rest_api.entity.Book;  // Import the Book entity class
import com.akshitagupta.book_rest_api.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books") // Base URL for the controller
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/")  // Explicitly map the root ("/") under /books if desired
    public List<Book> getAllBooks(){
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}") // To get a book by ID
    public Book getBookById(@PathVariable int id){
        return bookService.getBookById(id);
    }

    @PostMapping("/")
    public Book addBook(@RequestBody Book book){
        return bookService.addBook(book);
    }

    @PutMapping("/{id}")
    public Book updateBook(@PathVariable int id, @RequestBody Book book){
        return bookService.updateBook(id, book);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable int id){
        bookService.deleteBook(id);
    }

}
