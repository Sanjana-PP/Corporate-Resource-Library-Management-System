package com.example.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.springapp.exception.NoContentException;
import com.example.springapp.exception.ResourceNotFoundException;
import com.example.springapp.model.BookCategory;
import com.example.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    @Autowired
    private BookCategoryRepo bookCategoryRepo;

    @Override
    public BookCategory addCategory(BookCategory category) {
    return bookCategoryRepo.save(category);
    }

    @Override
    public List<BookCategory> getAllCategories() 
    {
        List<BookCategory> r= bookCategoryRepo.findAll();
        if(r.isEmpty())
            {
                throw new NoContentException("No Category Available");
            }
            return r;
    }


    @Override
    public BookCategory getCategoryById(Long id) {
    return bookCategoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category is not found with respective id to update.."));
    }

    @Override
    public BookCategory updateCategory(Long id, BookCategory category) {
    BookCategory existing = bookCategoryRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Category is not found with respective id to update.."));
    
    existing.setCategoryName(category.getCategoryName());
    return bookCategoryRepo.save(existing);
    }

    @Override
    public Page<BookCategory> getCategoriesWithPagination(int page, int size) {
    Pageable pageable = PageRequest.of(page, size);
    return bookCategoryRepo.findAll(pageable);
    }

    @Override
    public String deleteCategory(Long id) 
    {

        if(bookCategoryRepo.existsById(id))
        {
            bookCategoryRepo.deleteById(id);
            return "Delete Successfully";
        }
        return "Not found";
    }
}

