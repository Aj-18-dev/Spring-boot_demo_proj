package com.example.book_management_app.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.support.Repositories;
import org.springframework.stereotype.Service;

import com.example.book_management_app.Repository.BookRepository;
import com.example.book_management_app.entity.Book;

@Service
public class BookService {
//nothis this for staged
    @Autowired
    BookRepository bookRepository;

    public Book addBook(Book book) {
        return bookRepository.save(book);
       
    }
    public Book getBookByName(String name){
        return bookRepository.findBookByTitle(name);
    }
    public Book updateBook(Book book) {
        // TODO Auto-generated method stub
        return bookRepository.updateBook(book);
    }
    public  void deleteBook(Integer id) {
        // TODO Auto-generated method stub
        bookRepository.deleteById(id);
    }

}
