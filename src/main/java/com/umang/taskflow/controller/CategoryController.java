package com.umang.taskflow.controller;

import com.umang.taskflow.model.Category;
import com.umang.taskflow.service.CategoryService;

import java.util.List;

public class CategoryController {

    private final CategoryService service = new CategoryService();

    public boolean createCategory(Category category) {
        return service.createCategory(category);
    }

    public List<Category> getAllCategories() {
        return service.getAllCategories();
    }

}