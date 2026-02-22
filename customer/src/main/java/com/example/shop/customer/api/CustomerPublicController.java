package com.example.shop.customer.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customers")
public class CustomerPublicController {

    @GetMapping
    public String getCustomers() {
        return "List of customers";
    }
}
