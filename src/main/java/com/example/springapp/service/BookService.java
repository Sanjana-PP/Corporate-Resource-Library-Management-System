package com.example.springapp.service;

import java.util.List;
import com.example.springapp.model.Book;

public interface BookService {

    Book addBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(long id);
    Book updateBook(long id, Book book);
    List<Book> getTitle(String title);
    List<Book> getBooksByCategoryName(String categoryName);

}

