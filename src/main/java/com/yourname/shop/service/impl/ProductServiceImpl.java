
package com.yourname.shop.service.impl;

import com.yourname.shop.dto.ProductDTO;
import com.yourname.shop.entity.Product;
import com.yourname.shop.entity.Brand;
import com.yourname.shop.entity.Category;

import com.yourname.shop.repository.ProductRepository;
import com.yourname.shop.repository.BrandRepository;
import com.yourname.shop.repository.CategoryRepository;

import com.yourname.shop.service.ProductService;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

// Реализация бизнес-логики товаров.
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final BrandRepository brandRepository;
    private final CategoryRepository categoryRepository;

    // Получаем три репозитория через конструктор.
    public ProductServiceImpl(
            ProductRepository productRepository,
            BrandRepository brandRepository,
            CategoryRepository categoryRepository) {

        this.productRepository = productRepository;
        this.brandRepository = brandRepository;
        this.categoryRepository = categoryRepository;
    }

    // Получаем все товары.
    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Получаем товар по ID.
    @Override
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }

    // Создаём или сохраняем товар.
    @Override
    public Product saveProduct(ProductDTO dto) {

        Product product = new Product();

        product.setName(dto.name());
        product.setSku(dto.sku());
        product.setPrice(dto.price());
        product.setStockQuantity(dto.stockQuantity());
        product.setDescription(dto.description());

        // Находим бренд по переданному ID.
        if (dto.brandId() != null) {
            Brand brand = brandRepository.findById(dto.brandId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Бренд не найден"));

            product.setBrand(brand);
        }

        // Находим категорию по переданному ID.
        if (dto.categoryId() != null) {
            Category category = categoryRepository.findById(dto.categoryId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Категория не найдена"));

            product.setCategory(category);
        }

        return productRepository.save(product);
    }

    // Обновляем существующий товар.
    @Override
    public Product updateProduct(Long id, ProductDTO dto) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Товар не найден"));

        product.setName(dto.name());
        product.setSku(dto.sku());
        product.setPrice(dto.price());
        product.setStockQuantity(dto.stockQuantity());
        product.setDescription(dto.description());

        // Обновляем бренд.
        if (dto.brandId() != null) {
            Brand brand = brandRepository.findById(dto.brandId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Бренд не найден"));

            product.setBrand(brand);
        } else {
            product.setBrand(null);
        }

        // Обновляем категорию.
        if (dto.categoryId() != null) {
            Category category = categoryRepository.findById(dto.categoryId())
                    .orElseThrow(() ->
                            new IllegalArgumentException("Категория не найдена"));

            product.setCategory(category);
        } else {
            product.setCategory(null);
        }

        return productRepository.save(product);
    }

    // Удаляем товар.
    @Override
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}
