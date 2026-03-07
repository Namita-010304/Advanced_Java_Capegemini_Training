package com.example.SpringSecurity.Entity;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="books")

public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
}
