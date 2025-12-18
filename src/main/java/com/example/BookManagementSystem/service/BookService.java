package com.example.BookManagementSystem.service;

import com.example.BookManagementSystem.model.Book;
import com.example.BookManagementSystem.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {
private BookRepository bookRepository;
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }
public Book save(Book book) {
        return bookRepository.save(book);
    }
    public Book update(Book book) {
        return bookRepository.update(book);
    }

    public void deleteById(Long id) {
        bookRepository.deleteById(id);

    }
}
