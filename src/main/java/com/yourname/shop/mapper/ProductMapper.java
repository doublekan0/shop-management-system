
package com.yourname.shop.mapper;

import com.yourname.shop.dto.ProductDTO;
import com.yourname.shop.entity.Product;

// Преобразование товара между Entity и DTO.
public class ProductMapper {

    // Преобразуем Product в ProductDTO.
    public static ProductDTO toDTO(Product product) {

        return new ProductDTO(
                product.getId(),
                product.getName(),
                product.getSku(),
                product.getPrice(),
                product.getStockQuantity(),
                product.getDescription(),

                // Получаем ID бренда.
                product.getBrand() != null
                        ? product.getBrand().getId()
                        : null,

                // Получаем ID категории.
                product.getCategory() != null
                        ? product.getCategory().getId()
                        : null
        );
    }
}
