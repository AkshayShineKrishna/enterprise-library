package com.assignment.enterprise_library.controller;

import com.assignment.enterprise_library.entities.BooksEntity;
import com.assignment.enterprise_library.services.BooksServices;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BooksController {

    private final BooksServices bookService;

    public BooksController(BooksServices bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public List<BooksEntity> fetchAllBooks() {
        return bookService.getAllBooks();
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public BooksEntity addBook(@RequestBody BooksEntity book) {
        return bookService.createBook(book);
    }

    @PatchMapping("/{bookId}/assign")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public BooksEntity assignToCurrentUser(@PathVariable Long bookId) {
        return bookService.assignBookToCurrentUser(bookId);
    }
}

