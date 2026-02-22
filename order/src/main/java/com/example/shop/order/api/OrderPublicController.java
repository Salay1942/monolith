package com.example.shop.order.api;

import com.example.shop.customer.api.CustomerProvider;
import com.example.shop.shared.api.SharedCustomerProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderPublicController {

    private final CustomerProvider customerProvider;
    private final SharedCustomerProvider sharedCustomerProvider;

    public OrderPublicController(CustomerProvider customerProvider, SharedCustomerProvider sharedCustomerProvider) {
        this.customerProvider = customerProvider;
        this.sharedCustomerProvider = sharedCustomerProvider;
    }

    @GetMapping
    public String getOrders() {
        return "List of orders";
    }

    @GetMapping("/with-customers-direct")
    public List<String> getOrdersWithCustomersDirect() {
        return customerProvider.getAllCustomers();
    }

    @GetMapping("/with-customers-shared")
    public List<String> getOrdersWithCustomersShared() {
        return sharedCustomerProvider.getSharedCustomers();
    }
}
