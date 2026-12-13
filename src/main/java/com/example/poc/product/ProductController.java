package com.example.poc.product;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private static final List<Product> PRODUCTS = List.of(
            new Product("1", "Coffee mug", 500),
            new Product("2", "Movie ticket", 1200),
            new Product("3", "Gift card", 2500));

    @GetMapping
    public List<Product> getProducts() {
        return PRODUCTS;
    }
}
