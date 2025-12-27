// package com.examly.springapp.service;

// public interface BookCategoryService {
// }
package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;

import java.util.List;

public interface BookCategoryService {

    BookCategory addBookCategory(BookCategory bookCategory);

    List<BookCategory> getAllBookCategories();

    BookCategory getBookCategoryById(Long id);

    BookCategory updateBookCategory(Long id, BookCategory bookCategory);

    void deleteBookCategory(Long id);
}

