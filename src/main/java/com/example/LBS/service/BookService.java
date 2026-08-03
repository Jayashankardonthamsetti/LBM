package com.example.LBS.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.LBS.model.Book;
import com.example.LBS.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public int addBook(Book book) {
        return repository.addBook(book);
    }

    public Book getBookById(int id) {
        return repository.getBookById(id);
    }

    public List<Book> getAllBooks() {
        return repository.getAllBooks();
    }

    public int updateAvailability(int id, boolean available) {
        return repository.updateAvailability(id, available);
    }

    public int deleteBook(int id) {
        return repository.deleteBook(id);
    }
}