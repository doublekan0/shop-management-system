
package com.yourname.shop.service;

import com.yourname.shop.dto.ProductDTO;
import com.yourname.shop.entity.Product;

import java.util.List;
import java.util.Optional;

// Интерфейс сервиса товаров.
public interface ProductService {

    List<Product> getAllProducts();

    Optional<Product> getProductById(Long id);

    // Создание товара с привязкой бренда и категории.
    Product saveProduct(ProductDTO productDTO);

    // Обновление существующего товара.
    Product updateProduct(Long id, ProductDTO productDTO);

    void deleteProduct(Long id);
}
