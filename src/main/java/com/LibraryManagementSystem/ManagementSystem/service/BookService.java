package com.LibraryManagementSystem.ManagementSystem.service;

import com.LibraryManagementSystem.ManagementSystem.model.Book;
import com.LibraryManagementSystem.ManagementSystem.repo.BookRepo;
import com.LibraryManagementSystem.ManagementSystem.exceptionHandling.BadRequestHandling;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.*;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class BookService {

    @Autowired
    private BookRepo bookRepo;
//get books
    public Page<Book> getBooks(int page, int size, String search) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Book> booksPage;

        if (search != null && !search.trim().isEmpty()) {
            booksPage = bookRepo.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(search, search, pageable);
        } else {
            booksPage = bookRepo.findAll(pageable);
        }

        log.info("getBooks/Fetched {} books", booksPage.getContent().size());
        return booksPage;
    }

    // add book
    public ResponseEntity<Book> addBook(Book book) {
        if (book == null) throw new BadRequestHandling("Book cannot be null");
        Book savedBook = bookRepo.save(book);
        log.info("addBooks/Added book '{}'", savedBook.getTitle());
        return new ResponseEntity<>(savedBook, HttpStatus.CREATED);
    }

    //Update book by book Id
    public ResponseEntity<Book> updateBook(Long bookId, Book updatedBook) {
        Book existingBook = bookRepo.findById(bookId)
                .orElseThrow(() -> new BadRequestHandling("Book with ID " + bookId + " not found"));

        existingBook.setTitle(updatedBook.getTitle());
        existingBook.setAuthor(updatedBook.getAuthor());
        existingBook.setIsbn(updatedBook.getIsbn());
        existingBook.setPublishDate(updatedBook.getPublishDate());

        Book savedBook = bookRepo.save(existingBook);
        log.info("Updated book '{}'", savedBook.getTitle());
        return new ResponseEntity<>(savedBook, HttpStatus.OK);
    }

    //delete book by book Id
    public ResponseEntity<Void> deleteBookById(Long bookId) {
        if (!bookRepo.existsById(bookId))
            throw new BadRequestHandling("Book with ID " + bookId + " not found");

        bookRepo.deleteById(bookId);
        log.info("deleteBookById/ Deleted book with ID {}", bookId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    //refresh books
    public ResponseEntity<List<Book>> refreshBooks() {
        List<Book> allBooks = bookRepo.findAll();
        log.info("refreshBook/ Refreshed books, total {}", allBooks.size());
        return new ResponseEntity<>(allBooks, HttpStatus.OK);
    }

    //get all books
    public List<Book> getAllBooks() {
        List<Book> allBooks = bookRepo.findAll();
        log.info("getAllBooks/ Fetched {} books", allBooks.size());
        return allBooks;
    }

    // get total count
    public long getTotalCount() {
        long count = bookRepo.count();
        log.info("getTotalCount/ Total books: {}", count);
        return count;
    }

    //get search count
    public long getSearchCount(String query) {
        long count = bookRepo.countByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(query, query);
        log.info("getSearchCount/ Total matching '{}': {}", query, count);
        return count;
    }
}
