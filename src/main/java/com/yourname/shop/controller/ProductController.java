
package com.yourname.shop.controller;

import com.yourname.shop.dto.ProductDTO;
import com.yourname.shop.entity.Product;
import com.yourname.shop.mapper.ProductMapper;
import com.yourname.shop.service.ProductService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

// Контроллер для работы с товарами.
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // Получить все товары.
    @GetMapping
    public List<ProductDTO> getAllProducts() {

        return productService.getAllProducts()
                .stream()
                .map(ProductMapper::toDTO)
                .toList();
    }

    // Получить товар по ID.
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(
            @PathVariable Long id) {

        return productService.getProductById(id)
                .map(ProductMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Создать товар.
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDTO> createProduct(
            @RequestBody ProductDTO dto) {

        Product savedProduct = productService.saveProduct(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(ProductMapper.toDTO(savedProduct));
    }

    // Обновить товар.
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable Long id,
            @RequestBody ProductDTO dto) {

        Product updatedProduct = productService.updateProduct(id, dto);

        return ResponseEntity.ok(ProductMapper.toDTO(updatedProduct));
    }

    // Удалить товар.
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {

        if (productService.getProductById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        productService.deleteProduct(id);

        return ResponseEntity.noContent().build();
    }
}
