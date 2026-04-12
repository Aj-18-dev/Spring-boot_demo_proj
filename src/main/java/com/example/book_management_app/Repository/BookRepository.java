package com.example.book_management_app.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.book_management_app.entity.Book;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    public Book findBookByTitle(String title);
    Book save(Book book);
    public Book updateBook(Book book);

}