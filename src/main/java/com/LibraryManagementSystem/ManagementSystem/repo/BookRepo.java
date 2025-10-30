package com.LibraryManagementSystem.ManagementSystem.repo;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.LibraryManagementSystem.ManagementSystem.model.Book;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;

import java.util.List;


@Repository
public interface BookRepo extends JpaRepository<Book,Long> {
    Page<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author, Pageable pageable);
    List<Book> findAll();
    long countByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author);
}
