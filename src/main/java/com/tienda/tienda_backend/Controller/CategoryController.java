package com.tienda.tienda_backend.Controller;

import com.tienda.tienda_backend.dto.CategoryResponse;
import com.tienda.tienda_backend.model.Category;
import com.tienda.tienda_backend.service.CategoryService;
import com.tienda.tienda_backend.util.JSONResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    private CategoryResponse mapToCategoryResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName(),
                category.getActive(),
                category.getCreatedAt()
        );
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> createCategory(@Valid @RequestBody Category category) {

        Category savedCategory = categoryService.createCategory(category);

        JSONResponse response = new JSONResponse(
                "Categoría registrada correctamente",
                mapToCategoryResponse(savedCategory),
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getAllCategories() {

        List<CategoryResponse> categories = categoryService.getAllCategories()
                .stream()
                .map(this::mapToCategoryResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Listado de categorías",
                categories,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/active")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getActiveCategories() {

        List<CategoryResponse> categories = categoryService.getActiveCategories()
                .stream()
                .map(this::mapToCategoryResponse)
                .collect(Collectors.toList());

        JSONResponse response = new JSONResponse(
                "Listado de categorías activas",
                categories,
                true
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN', 'CASHIER')")
    public ResponseEntity<JSONResponse> getCategoryById(@PathVariable Long id) {

        Category category = categoryService.getCategoryById(id);

        JSONResponse response = new JSONResponse(
                "Categoría encontrada",
                mapToCategoryResponse(category),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> updateCategory(
            @PathVariable Long id,
            @Valid @RequestBody Category category
    ) {

        Category updatedCategory = categoryService.updateCategory(id, category);

        JSONResponse response = new JSONResponse(
                "Categoría actualizada correctamente",
                mapToCategoryResponse(updatedCategory),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/activate")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> activateCategory(@PathVariable Long id) {

        Category category = categoryService.activateCategory(id);

        JSONResponse response = new JSONResponse(
                "Categoría activada correctamente",
                mapToCategoryResponse(category),
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/deactivate")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> deactivateCategory(@PathVariable Long id) {

        Category category = categoryService.deactivateCategory(id);

        JSONResponse response = new JSONResponse(
                "Categoría desactivada correctamente",
                mapToCategoryResponse(category),
                true
        );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> deleteCategory(@PathVariable Long id) {

        categoryService.deleteCategory(id);

        JSONResponse response = new JSONResponse(
                "Categoría eliminada correctamente",
                null,
                true
        );

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasAnyRole('OWNER', 'ADMIN')")
    public ResponseEntity<JSONResponse> changeCategoryStatus(@PathVariable Long id) {

        Category updatedCategory = categoryService.changeCategoryStatus(id);

        CategoryResponse categoryResponse = new CategoryResponse(
                updatedCategory.getId(),
                updatedCategory.getName(),
                updatedCategory.getActive(),
                updatedCategory.getCreatedAt()
        );

        JSONResponse response = new JSONResponse(
                "Estado de la categoría actualizado correctamente",
                categoryResponse,
                true
        );

        return ResponseEntity.ok(response);
    }
}