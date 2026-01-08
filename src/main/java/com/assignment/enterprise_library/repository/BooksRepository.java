package com.assignment.enterprise_library.repository;

import com.assignment.enterprise_library.entities.BooksEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;



@Repository
public interface BooksRepository extends JpaRepository<BooksEntity,Long> {
}
