package com.example.shop.customer.internal;

import com.example.shop.customer.api.CustomerProvider;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
class DefaultCustomerProvider implements CustomerProvider {

    private final CustomerRepository customerRepository;

    public DefaultCustomerProvider(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public List<String> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(Customer::getName)
                .collect(Collectors.toList());
    }
}
