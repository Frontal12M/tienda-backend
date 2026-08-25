package com.tienda.tienda_backend.ServiceImpl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.tienda.tienda_backend.model.Category;
import com.tienda.tienda_backend.repository.CategoryRepository;
import com.tienda.tienda_backend.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public Category createCategory(Category category) {
        if (categoryRepository.existsByName(category.getName())) {
            throw new RuntimeException("Ya existe una categoría con ese nombre");
        }

        return categoryRepository.save(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }

    @Override
    public Category updateCategory(Long id, Category categoryData) {
        Category category = getCategoryById(id);

        if (!category.getName().equalsIgnoreCase(categoryData.getName())
                && categoryRepository.existsByName(categoryData.getName())) {
            throw new RuntimeException("Ya existe una categoría con ese nombre");
        }

        category.setName(categoryData.getName());

        if (categoryData.getActive() != null) {
            category.setActive(categoryData.getActive());
        }

        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = getCategoryById(id);
        categoryRepository.delete(category);
    }

    @Override
    public Category activateCategory(Long id) {
        Category category = getCategoryById(id);
        category.setActive(true);
        return categoryRepository.save(category);
    }

    @Override
    public Category deactivateCategory(Long id) {
        Category category = getCategoryById(id);
        category.setActive(false);
        return categoryRepository.save(category);
    }

    @Override
    public List<Category> getActiveCategories() {
        return categoryRepository.findByActiveTrue();
    }
    
    @Override
    public Category changeCategoryStatus(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con ID: " + id));

        category.setActive(!category.getActive());

        return categoryRepository.save(category);
    }


}
