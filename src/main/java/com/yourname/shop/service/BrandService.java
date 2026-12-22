
package com.yourname.shop.service;

import com.yourname.shop.entity.Brand;
import java.util.List;
import java.util.Optional;

// Интерфейс сервиса для работы с брендами
public interface BrandService {

    List<Brand> getAllBrands();

    Optional<Brand> getBrandById(Long id);

    Brand saveBrand(Brand brand);

    void deleteBrand(Long id);
}
