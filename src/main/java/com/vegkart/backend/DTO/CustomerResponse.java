
package com.vegkart.backend.DTO;

import com.vegkart.backend.Entity.Customer;

import java.time.LocalDateTime;

public record CustomerResponse(
        Long id,
        String customerId,
        String firstName,
        String lastName,
        String email,
        String phone,
        String address,
        LocalDateTime createdAt
) {
    public static CustomerResponse from(Customer customer) {
        return new CustomerResponse(
                customer.getId(),
                customer.getCustomerId(),
                customer.getFirstName(),
                customer.getLastName(),
                customer.getEmail(),
                customer.getPhone(),
                customer.getAddress(),
                customer.getCreatedAt()
        );
    }
}
