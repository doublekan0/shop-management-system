
package com.yourname.shop.dto;

import java.math.BigDecimal;

// Данные товара, передаваемые через REST API
public record ProductDTO(
        Long id,
        String name,
        String sku,
        BigDecimal price,
        Integer stockQuantity,
        String description,
        Long brandId,
        Long categoryId
) {
}
