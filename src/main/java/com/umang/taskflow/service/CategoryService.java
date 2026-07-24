package com.umang.taskflow.service;

import com.umang.taskflow.model.Category;
import com.umang.taskflow.repository.CategoryRepository;

import java.util.List;

public class CategoryService {

    private final CategoryRepository repository = new CategoryRepository();

    public boolean createCategory(Category category) {
        return repository.createCategory(category);
    }

    public List<Category> getAllCategories() {
        return repository.getAllCategories();
    }

}