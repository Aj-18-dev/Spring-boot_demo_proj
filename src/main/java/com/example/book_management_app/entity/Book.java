package com.example.book_management_app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;                // ✅ FIXED
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@Data
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ✅ better practice
    private Integer id;

    private String author;
    private String title;
    private String genre;
}
