package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    private final BookCategoryRepo bookCategoryRepo;

    public BookCategoryServiceImpl(BookCategoryRepo bookCategoryRepo) {
        this.bookCategoryRepo = bookCategoryRepo;
    }

    @Override
    public BookCategory addBookCategory(BookCategory bookCategory) {
        return bookCategoryRepo.save(bookCategory);
    }

    @Override
    public List<BookCategory> getAllBookCategories() {
        return bookCategoryRepo.findAll();
    }

    @Override
    public BookCategory getBookCategoryById(Long id) {
        return bookCategoryRepo.findById(id).orElse(null);
    }

    @Override
    public BookCategory updateBookCategory(Long id, BookCategory bookCategory) {
        bookCategory.setCategoryId(id);
        return bookCategoryRepo.save(bookCategory);
    }

    @Override
    public void deleteBookCategory(Long id) {
        bookCategoryRepo.deleteById(id);
    }
}
