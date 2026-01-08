package com.assignment.enterprise_library.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "books")
@Data
public class BooksEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookId;
    private String title;
    private String category;
    private String author;
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "user_id")
    private UsersEntity user;
}
