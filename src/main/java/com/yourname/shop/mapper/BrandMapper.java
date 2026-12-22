
package com.yourname.shop.mapper;

import com.yourname.shop.dto.BrandDTO;
import com.yourname.shop.entity.Brand;

public class BrandMapper {

    // Преобразование бренда в DTO.
    public static BrandDTO toDTO(Brand brand) {
        return new BrandDTO(
                brand.getId(),
                brand.getName(),
                brand.getCountry(),
                brand.getDescription()
        );
    }

    // Преобразование DTO в сущность.
    public static Brand toEntity(BrandDTO dto) {
        Brand brand = new Brand();

        brand.setId(dto.id());
        brand.setName(dto.name());
        brand.setCountry(dto.country());
        brand.setDescription(dto.description());

        return brand;
    }
}
