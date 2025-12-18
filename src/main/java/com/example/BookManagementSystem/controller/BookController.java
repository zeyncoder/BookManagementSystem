package com.example.BookManagementSystem.controller;

import com.example.BookManagementSystem.model.Book;
import com.example.BookManagementSystem.service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class BookController {

    private BookService bookService;
    public BookController(BookService bookService) {
        this.bookService = bookService;

    }
    @PostMapping
    public Book create( @RequestBody Book book) {
        return bookService.save(book);
    }
@GetMapping
    public List<Book> read () {
        return bookService.findAll();

    }

@PutMapping
    public Book update( @RequestBody Book book) {
        return bookService.update(book);
    }

    @DeleteMapping("/{id}")
 public void delete( @PathVariable Long id) {
        bookService.deleteById(id);
 }

}
