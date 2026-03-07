package com.example.SpringSecurity.Repository;

import com.example.SpringSecurity.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long> {
}
