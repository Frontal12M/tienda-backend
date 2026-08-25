package com.tienda.tienda_backend.service;

import com.tienda.tienda_backend.model.Category;

import java.util.List;

public interface CategoryService {

    Category createCategory(Category category);

    List<Category> getAllCategories();

    Category getCategoryById(Long id);

    Category updateCategory(Long id, Category category);

    void deleteCategory(Long id);

    Category activateCategory(Long id);

    Category deactivateCategory(Long id);

    List<Category> getActiveCategories();
    
    Category changeCategoryStatus(Long id);

}
