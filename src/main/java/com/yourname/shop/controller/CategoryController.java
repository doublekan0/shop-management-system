
package com.yourname.shop.controller;

import com.yourname.shop.dto.CategoryDTO;
import com.yourname.shop.entity.Category;
import com.yourname.shop.mapper.CategoryMapper;
import com.yourname.shop.service.CategoryService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

// Контроллер отвечает за HTTP-запросы, связанные с категориями товаров.
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;

    // Получаем сервис через конструктор.
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // GET /api/categories — получить все категории.
    @GetMapping
    public List<CategoryDTO> getAllCategories() {
        return categoryService.getAllCategories()
                .stream()
                .map(CategoryMapper::toDTO)
                .toList();
    }

    // GET /api/categories/{id} — получить категорию по ID.
    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id)
                .map(CategoryMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/categories — создать категорию.
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO dto) {
        Category category = CategoryMapper.toEntity(dto);

        Category savedCategory = categoryService.saveCategory(category);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(CategoryMapper.toDTO(savedCategory));
    }

    // PUT /api/categories/{id} — изменить категорию.
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<CategoryDTO> updateCategory(
            @PathVariable Long id,
            @RequestBody CategoryDTO dto) {

        return categoryService.getCategoryById(id)
                .map(existingCategory -> {
                    existingCategory.setName(dto.name());
                    existingCategory.setDescription(dto.description());

                    Category updatedCategory =
                            categoryService.saveCategory(existingCategory);

                    return ResponseEntity.ok(CategoryMapper.toDTO(updatedCategory));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/categories/{id} — удалить категорию.
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        if (categoryService.getCategoryById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        categoryService.deleteCategory(id);

        return ResponseEntity.noContent().build();
    }
}
