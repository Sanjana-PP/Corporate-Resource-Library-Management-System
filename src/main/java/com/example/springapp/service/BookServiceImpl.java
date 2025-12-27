package com.example.springapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springapp.exception.ResourceNotFoundException;
import com.example.springapp.model.Book;
import com.example.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService {

    @Autowired
    private BookRepo repo;

    @Override
    public Book addBook(Book book) {
        return repo.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return repo.findAll();
    }

    @Override
    public Book getBookById(long id) {
        return repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Book is not found with respective id to update.."));
    }

    @Override
    public Book updateBook(long id, Book updated) {
        Book existing = repo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setTitle(updated.getTitle());
        existing.setAuthor(updated.getAuthor());
        existing.setAvailable(updated.getAvailable());
        existing.setBookCategory(updated.getBookCategory());
        return repo.save(existing);
    }

    @Override
    public List<Book> getTitle(String title) 
    {
        return repo.findByTitle(title);
    }

    @Override
    public List<Book> getBooksByCategoryName(String categoryName) {
        return repo.findByBookCategory_CategoryName(categoryName);
    }
}
