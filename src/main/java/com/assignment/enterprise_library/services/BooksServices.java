package com.assignment.enterprise_library.services;

import com.assignment.enterprise_library.entities.BooksEntity;
import com.assignment.enterprise_library.entities.UsersEntity;
import com.assignment.enterprise_library.repository.BooksRepository;
import com.assignment.enterprise_library.repository.UsersRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BooksServices {

    private final BooksRepository bookRepository;
    private final UsersRepository usersRepository;

    BooksServices(BooksRepository booksRepository, UsersRepository usersRepository){
        this.bookRepository = booksRepository;
        this.usersRepository = usersRepository;
    }
    public List<BooksEntity> getAllBooks() {
        return bookRepository.findAll();
    }

    public BooksEntity createBook(BooksEntity book) {
        return bookRepository.save(book);
    }

    public BooksEntity assignBookToCurrentUser(Long bookId) {
        // 1. Get the current logged-in username
        String username;
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            username = ((UserDetails) principal).getUsername();
        } else {
            username = principal.toString();
        }

        // 2. Find the user
        UsersEntity currentUser = usersRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 3. Find the book
        BooksEntity book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        // 4. Establish the relationship
        book.setUser(currentUser);

        // 5. Save the updated book
        return bookRepository.save(book);
    }
}
