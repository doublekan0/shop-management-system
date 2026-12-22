
package com.yourname.shop.mapper;

import com.yourname.shop.dto.CustomerDTO;
import com.yourname.shop.entity.Customer;

public class CustomerMapper {

    public static CustomerDTO toDTO(Customer customer) {
        return new CustomerDTO(
                customer.getId(),
                customer.getEmail(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getPhone()
        );
    }

    public static Customer toEntity(CustomerDTO dto) {
        Customer customer = new Customer();

        customer.setId(dto.id());
        customer.setEmail(dto.email());
        customer.setFirstName(dto.firstName());
        customer.setLastName(dto.lastName());
        customer.setPhone(dto.phone());

        // Пароль не переносим, поскольку его нет в DTO.
        return customer;
    }
}
