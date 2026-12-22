
package com.yourname.shop.controller;

import com.yourname.shop.dto.CustomerDTO;
import com.yourname.shop.entity.Customer;
import com.yourname.shop.mapper.CustomerMapper;
import com.yourname.shop.service.CustomerService;
import com.yourname.shop.service.CustomerSecurityService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Контроллер для работы с покупателями.
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final CustomerSecurityService customerSecurityService;

    // Получаем необходимые сервисы.
    public CustomerController(
            CustomerService customerService,
            CustomerSecurityService customerSecurityService) {

        this.customerService = customerService;
        this.customerSecurityService = customerSecurityService;
    }

    // Получить всех покупателей.
    // Доступ к этому методу пока ограничен.
    @GetMapping
    public ResponseEntity<List<CustomerDTO>> getAllCustomers() {

        return ResponseEntity.status(403).build();
    }

    // Получить профиль по ID.
    @GetMapping("/{id}")
    public ResponseEntity<CustomerDTO> getCustomerById(
            @PathVariable Long id) {

        // Проверяем, принадлежит ли профиль текущему пользователю.
        if (!customerSecurityService.isCurrentCustomer(id)) {
            return ResponseEntity.status(403).build();
        }

        return customerService.getCustomerById(id)
                .map(CustomerMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Изменить собственный профиль.
    @PutMapping("/{id}")
    public ResponseEntity<CustomerDTO> updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerDTO dto) {

        if (!customerSecurityService.isCurrentCustomer(id)) {
            return ResponseEntity.status(403).build();
        }

        return customerService.getCustomerById(id)
                .map(existingCustomer -> {

                    existingCustomer.setEmail(dto.email());
                    existingCustomer.setFirstName(dto.firstName());
                    existingCustomer.setLastName(dto.lastName());
                    existingCustomer.setPhone(dto.phone());

                    Customer updatedCustomer =
                            customerService.saveCustomer(existingCustomer);

                    return ResponseEntity.ok(
                            CustomerMapper.toDTO(updatedCustomer)
                    );
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Удалить собственный профиль.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {

        if (!customerSecurityService.isCurrentCustomer(id)) {
            return ResponseEntity.status(403).build();
        }

        if (customerService.getCustomerById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        customerService.deleteCustomer(id);

        return ResponseEntity.noContent().build();
    }
}
