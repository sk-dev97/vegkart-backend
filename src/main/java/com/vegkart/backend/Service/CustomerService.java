
package com.vegkart.backend.Service;

import com.vegkart.backend.DTO.SignupRequest;
import com.vegkart.backend.Entity.Customer;
import com.vegkart.backend.Repository.CustomerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Locale;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;

    public CustomerService(
            CustomerRepository customerRepository,
            PasswordEncoder passwordEncoder) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Customer register(SignupRequest request) {
        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (customerRepository.existsByEmail(email)) {
            throw new IllegalArgumentException(
                    "An account with this email already exists."
            );
        }

        Customer customer = new Customer();
        customer.setFirstName(request.firstName().trim());
        customer.setLastName(request.lastName().trim());
        customer.setEmail(email);
        customer.setPassword(
                passwordEncoder.encode(request.password())
        );
        customer.setPhone(
                request.phone() == null ||
                        request.phone().isBlank()
                        ? null
                        : request.phone().trim()
        );

        return customerRepository.save(customer);
    }
}
