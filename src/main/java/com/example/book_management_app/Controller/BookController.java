package com.example.book_management_app.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.book_management_app.Service.BookService;
import com.example.book_management_app.entity.Book;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;




@RestController

@RequestMapping("/book/V1")
public class BookController {
    @GetMapping("/bookmanage")
    public String Hello() {
        return "It's running on server !";
    }
    

    private final BookService bookservice;

    @Autowired
    public BookController(BookService bookservice){
        this.bookservice = bookservice;
    }


    @PostMapping("/addBook")
    public ResponseEntity<Book> addBook (@RequestBody Book book) {
        Book savedBook = bookservice.addBook(book);

        return ResponseEntity.ok(savedBook);
    }
   @GetMapping("/getBook/{name}")
   public ResponseEntity<Book> getBookByName(@PathVariable("bookName")String name) {
       final Book bookByName = bookservice.getBookByName(name);
       return ResponseEntity.ok(bookByName);
   }

    @PutMapping("/updateBook")
    public ResponseEntity<Book> updateBook (@RequestBody Book book) {
        Book savedBook = bookservice.updateBook(book);

        return ResponseEntity.ok(savedBook);
    }
    @DeleteMapping("/deleteBook/{id}")
   public ResponseEntity<Book> deleteBook(@PathVariable("id")Integer id) {
       bookservice.deleteBook(id);
       return ResponseEntity.ok().build();
   }
       
}
