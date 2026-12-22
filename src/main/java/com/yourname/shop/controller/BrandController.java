
package com.yourname.shop.controller;

import com.yourname.shop.dto.BrandDTO;
import com.yourname.shop.entity.Brand;
import com.yourname.shop.mapper.BrandMapper;
import com.yourname.shop.service.BrandService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize;

import java.util.List;

// Контроллер обрабатывает HTTP-запросы, связанные с брендами.
@RestController
@RequestMapping("/api/brands")
public class BrandController {

    private final BrandService brandService;

    // Внедряем сервис для работы с брендами.
    public BrandController(BrandService brandService) {
        this.brandService = brandService;
    }

    // GET /api/brands — получить все бренды.
    @GetMapping
    public List<BrandDTO> getAllBrands() {
        return brandService.getAllBrands()
                .stream()
                .map(BrandMapper::toDTO)
                .toList();
    }

    // GET /api/brands/{id} — получить бренд по ID.
    @GetMapping("/{id}")
    public ResponseEntity<BrandDTO> getBrandById(@PathVariable Long id) {
        return brandService.getBrandById(id)
                .map(BrandMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/brands — создать новый бренд.
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BrandDTO> createBrand(@RequestBody BrandDTO dto) {
        Brand brand = BrandMapper.toEntity(dto);

        Brand savedBrand = brandService.saveBrand(brand);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(BrandMapper.toDTO(savedBrand));
    }

    // PUT /api/brands/{id} — изменить существующий бренд.
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<BrandDTO> updateBrand(
            @PathVariable Long id,
            @RequestBody BrandDTO dto) {

        return brandService.getBrandById(id)
                .map(existingBrand -> {
                    existingBrand.setName(dto.name());
                    existingBrand.setCountry(dto.country());
                    existingBrand.setDescription(dto.description());

                    Brand updatedBrand = brandService.saveBrand(existingBrand);

                    return ResponseEntity.ok(BrandMapper.toDTO(updatedBrand));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /api/brands/{id} — удалить бренд.
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBrand(@PathVariable Long id) {
        if (brandService.getBrandById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        brandService.deleteBrand(id);

        return ResponseEntity.noContent().build();
    }
}
