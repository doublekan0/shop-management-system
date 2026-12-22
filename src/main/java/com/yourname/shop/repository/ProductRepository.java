
package com.yourname.shop.repository;

import com.yourname.shop.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Репозиторий для работы с таблицей products.
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
