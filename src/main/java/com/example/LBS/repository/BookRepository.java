package com.example.LBS.repository;

import java.util.List;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.LBS.model.Book;

@Repository
public class BookRepository {

    private final JdbcTemplate jdbcTemplate;

    public BookRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int addBook(Book book) {
        String sql = "INSERT INTO books(book_id, book_name, author, price, available) VALUES(?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                book.getBookId(),
                book.getBookName(),
                book.getAuthor(),
                book.getPrice(),
                book.isAvailable());
    }

    public Book getBookById(int id) {
        String sql = "SELECT * FROM books WHERE book_id=?";
        return jdbcTemplate.queryForObject(
                sql,
                new BeanPropertyRowMapper<>(Book.class),
                id);
    }

    public List<Book> getAllBooks() {
        String sql = "SELECT * FROM books";
        return jdbcTemplate.query(
                sql,
                new BeanPropertyRowMapper<>(Book.class));
    }

    public int updateAvailability(int id, boolean available) {
        String sql = "UPDATE books SET available=? WHERE book_id=?";
        return jdbcTemplate.update(sql, available, id);
    }

    public int deleteBook(int id) {
        String sql = "DELETE FROM books WHERE book_id=?";
        return jdbcTemplate.update(sql, id);
    }
}