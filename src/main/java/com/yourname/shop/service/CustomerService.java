
package com.yourname.shop.service;

import com.yourname.shop.entity.Customer;
import java.util.List;
import java.util.Optional;

// Интерфейс сервиса для работы с покупателями
public interface CustomerService {

    List<Customer> getAllCustomers();

    Optional<Customer> getCustomerById(Long id);

    Customer saveCustomer(Customer customer);

    void deleteCustomer(Long id);
}
