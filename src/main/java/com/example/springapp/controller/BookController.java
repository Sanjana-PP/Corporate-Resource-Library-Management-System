package com.example.springapp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import com.example.springapp.model.Book;
import com.example.springapp.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService service;

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return new ResponseEntity<>(service.addBook(book), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(service.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable int id) {
        return ResponseEntity.ok(service.getBookById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable int id,
                                           @RequestBody Book book) {
        return ResponseEntity.ok(service.updateBook(id, book));
    }

    @GetMapping("/title/{title}")
    public ResponseEntity<?> getTitle(@PathVariable String title)
    {
        List<Book> b= service.getTitle(title);
        if(b.isEmpty())
        {
            return new ResponseEntity<>("No book found with title: "+title,HttpStatus.NOT_FOUND);
        } 
        return new ResponseEntity<>(b,HttpStatus.OK);
    }

    @GetMapping("/category/{categoryName}")
public ResponseEntity<List<Book>> getBooksByCategoryName(
        @PathVariable String categoryName) {

    List<Book> books = service.getBooksByCategoryName(categoryName);

    if (books.isEmpty()) {
        return ResponseEntity.noContent().build();
    }

    return ResponseEntity.ok(books);
}

}
