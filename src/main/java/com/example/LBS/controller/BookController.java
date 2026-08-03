package com.example.LBS.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.example.LBS.model.Book;
import com.example.LBS.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/books")
@Validated
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public String addBook(@Valid @RequestBody Book book) {
        service.addBook(book);
        return "Book Added Successfully";
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable int id) {
        return service.getBookById(id);
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return service.getAllBooks();
    }

    @PutMapping("/{id}/{available}")
    public String updateAvailability(@PathVariable int id,
                                     @PathVariable boolean available) {
        service.updateAvailability(id, available);
        return "Availability Updated";
    }

    @DeleteMapping("/{id}")
    public String deleteBook(@PathVariable int id) {
        service.deleteBook(id);
        return "Book Deleted";
    }
}	