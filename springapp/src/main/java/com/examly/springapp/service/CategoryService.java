package com.examly.springapp.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import com.examly.springapp.model.Category;

public interface CategoryService{
    Category saveCategory(Category category);
    List<Category> getAllCategories();
    Category getCategoryById(int id);
    Category updateCategory(int id, Category category);
    Page<Category> getCategoriesWithPagination(Pageable pageable);
}
