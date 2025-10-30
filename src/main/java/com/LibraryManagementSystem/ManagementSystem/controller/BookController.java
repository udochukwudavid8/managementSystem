package com.LibraryManagementSystem.ManagementSystem.controller;

import com.LibraryManagementSystem.ManagementSystem.model.Book;
import com.LibraryManagementSystem.ManagementSystem.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    // Fetch books with pagination and optional search
    @GetMapping
    public Page<Book> getBooks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(required = false) String search
    ) {
        return bookService.getBooks(page, size, search);
    }

    // Fetch all books (without pagination)
    @GetMapping("/all")
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    // Add a new book
    @PostMapping
    public ResponseEntity<Book> addBook(@Valid @RequestBody Book book) {
        return bookService.addBook(book);
    }

    // Update an existing book
    @PutMapping("/{bookId}")
    public ResponseEntity<Book> updateBook(@PathVariable Long bookId, @Valid @RequestBody Book book) {
        return bookService.updateBook(bookId, book);
    }

    // Delete a book
    @DeleteMapping("/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long bookId) {
        return bookService.deleteBookById(bookId);
    }

    // Refresh all books
    @GetMapping("/refresh")
    public ResponseEntity<List<Book>> refreshBooks() {
        return bookService.refreshBooks();
    }

    // Search books (list only, not paginated)
    @GetMapping("/search")
    public List<Book> searchBooks(@RequestParam String query) {
        return bookService.getBooks(0, Integer.MAX_VALUE, query).getContent();
    }

    // Count all books
    @GetMapping("/count")
    public long getTotalCount() {
        return bookService.getTotalCount();
    }

    // Count search results
    @GetMapping("/search/count")
    public long getSearchCount(@RequestParam String query) {
        return bookService.getSearchCount(query);
    }
}
