package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @GetMapping
    public String getAllBorrows() {
        return "Borrow";
    }

    @GetMapping("/{id}")
    public String getBorrowById(@PathVariable Long id) {
        return "Borrow";
    }
}
