package com.example.BookManagementSystem.repository;
import com.example.BookManagementSystem.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookRepository {

    List<Book> books = new ArrayList<>();

    public List<Book> findAll() {
        return books;
    }

    public Book save(Book book) {
        books.add(book);
        return book;
    }

    public Book update(Book updatedBook) {
        for (Book book : books) {
            if (book.getId().equals(updatedBook.getId())) {
                book.setTitle(updatedBook.getTitle());
                book.setAuthor(updatedBook.getAuthor());
                return book;
            }
        }
            return null;


    }
    public void deleteById(Long id) {
        books.removeIf(book -> book.getId().equals(id));
    }

    }



