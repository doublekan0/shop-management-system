
package com.yourname.shop.mapper;

import com.yourname.shop.dto.CategoryDTO;
import com.yourname.shop.entity.Category;

public class CategoryMapper {

    public static CategoryDTO toDTO(Category category) {
        return new CategoryDTO(
                category.getId(),
                category.getName(),
                category.getDescription()
        );
    }

    public static Category toEntity(CategoryDTO dto) {
        Category category = new Category();

        category.setId(dto.id());
        category.setName(dto.name());
        category.setDescription(dto.description());

        return category;
    }
}
