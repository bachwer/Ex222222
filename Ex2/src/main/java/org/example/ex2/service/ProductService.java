package org.example.ex2.service;

import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    public String addProduct(String laptop) {
        return "Product added successfully";
    }

    public @Nullable Object getProduct(String laptop) {
        return null; // Simulating a case where the product is not found
    }
}
