package com.example.shop.customer.internal;

import com.example.shop.shared.api.SharedCustomerProvider;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
class DefaultSharedCustomerProvider implements SharedCustomerProvider {
    @Override
    public List<String> getSharedCustomers() {
        return List.of("Charlie", "Dave");
    }
}
