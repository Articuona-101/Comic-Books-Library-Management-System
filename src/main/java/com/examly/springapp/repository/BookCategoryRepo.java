// package com.examly.springapp.repository;

// import org.springframework.stereotype.Repository;



// @Repository
// public class BookCategoryRepo {
    
// }
package com.examly.springapp.repository;

import com.examly.springapp.model.BookCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookCategoryRepo extends JpaRepository<BookCategory, Long> {

    Optional<BookCategory> findByCategoryName(String categoryName);
}

