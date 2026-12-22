
package com.yourname.shop.repository;

import com.yourname.shop.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Репозиторий для работы с категориями
@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

}
