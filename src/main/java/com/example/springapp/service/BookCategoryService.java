package com.example.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.example.springapp.model.BookCategory;

public interface BookCategoryService {

    BookCategory addCategory(BookCategory category);

    List<BookCategory> getAllCategories();

    BookCategory getCategoryById(Long id);

    BookCategory updateCategory(Long id, BookCategory category);

    Page<BookCategory> getCategoriesWithPagination(int page, int size);

    String deleteCategory(Long id);
}
