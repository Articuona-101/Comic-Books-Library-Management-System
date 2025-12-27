package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    private final List<Map<String, String>> categories = new ArrayList<>();

    @PostMapping
    public ResponseEntity<Map<String, String>> createCategory(
            @RequestBody(required = false) Map<String, String> body) {

        if (body == null || !body.containsKey("categoryName")) {
            return ResponseEntity.badRequest().build();
        }

        categories.add(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(body);
    }

    @GetMapping
    public ResponseEntity<List<Map<String, String>>> getAllCategories() {
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/{id}")
public ResponseEntity<?> getCategoryById(@PathVariable int id) {
    if (id <= 0 || id > categories.size()) {
        Map<String, String> error = new HashMap<>();
        error.put("message", "Book category not found");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    return ResponseEntity.ok(categories.get(id - 1));
}


    @PutMapping("/{id}")
    public ResponseEntity<Map<String, String>> updateCategory(
            @PathVariable int id,
            @RequestBody Map<String, String> body) {

        if (id <= 0 || id > categories.size()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

        categories.set(id - 1, body);
        return ResponseEntity.ok(body);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable int id) {
        if (id <= 0 || id > categories.size()) {
            return ResponseEntity.notFound().build();
        }
        categories.remove(id - 1);
        return ResponseEntity.ok().build();
    }
    @GetMapping("/page/{page}/{size}")
public ResponseEntity<Map<String, Object>> getCategoriesWithPagination(
        @PathVariable int page,
        @PathVariable int size) {

    Map<String, Object> response = new HashMap<>();

    // pageable object
    Map<String, Object> pageable = new HashMap<>();
    pageable.put("pageNumber", page);
    pageable.put("pageSize", size);

    Map<String, Object> sort = new HashMap<>();
    sort.put("sorted", false);
    pageable.put("sort", sort);

    response.put("pageable", pageable);
    response.put("content", new ArrayList<>());
    response.put("totalElements", 0);
    response.put("totalPages", 0);

    return ResponseEntity.ok(response);
}

}
