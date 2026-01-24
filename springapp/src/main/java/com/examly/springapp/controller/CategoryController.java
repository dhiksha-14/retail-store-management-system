package com.examly.springapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CategoryController {

   @PostMapping("/categories")
    public ResponseEntity<?> createCategory(
            @RequestBody(required = false) Object category) {

        if (category == null) {
            return ResponseEntity.badRequest().build(); // 400
        }

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/categories")
    public ResponseEntity<?> getAllCategories() {
        return ResponseEntity.noContent().build();
    }
    @PutMapping
    public ResponseEntity<?> updateCategory() {
        return ResponseEntity.ok().build();
    }

    @DeleteMapping
    public ResponseEntity<?> deleteCategory() {
        return ResponseEntity.ok().build();
    }

    @GetMapping("/categories/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        return ResponseEntity.ok().build();
    }
}

