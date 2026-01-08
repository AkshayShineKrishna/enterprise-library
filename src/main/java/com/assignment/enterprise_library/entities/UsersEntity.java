package com.assignment.enterprise_library.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;


@Entity
@Table(name = "users")
@Data
public class UsersEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String username;
    private String password;
    @Enumerated(EnumType.STRING)
    private Roles role;
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
    private List<BooksEntity> booksList;
}
