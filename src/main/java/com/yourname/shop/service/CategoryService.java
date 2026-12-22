
package com.yourname.shop.service;

import com.yourname.shop.entity.Category;
import java.util.List;
import java.util.Optional;

// Интерфейс сервиса для работы с категориями
public interface CategoryService {

    List<Category> getAllCategories();

    Optional<Category> getCategoryById(Long id);

    Category saveCategory(Category category);

    void deleteCategory(Long id);
}
