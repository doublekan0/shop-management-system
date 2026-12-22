
package com.yourname.shop.repository;

import com.yourname.shop.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// Репозиторий для работы с брендами
@Repository
public interface BrandRepository extends JpaRepository<Brand, Long> {

}
