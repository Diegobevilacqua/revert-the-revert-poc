package com.example.poc.product;

import java.util.Comparator;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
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

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable String id) {
        return PRODUCTS.stream()
                .filter(product -> product.id().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/count")
    public int getProductCount() {
        return PRODUCTS.size();
    }

    @GetMapping("/search")
    public List<Product> searchProducts(@RequestParam String name) {
        return PRODUCTS.stream()
                .filter(product -> product.name().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    @GetMapping("/cheapest")
    public Product getCheapestProduct() {
        return PRODUCTS.stream()
                .min(Comparator.comparingInt(Product::points))
                .orElseThrow();
    }

    @GetMapping("/most-expensive")
    public Product getMostExpensiveProduct() {
        return PRODUCTS.stream()
                .max(Comparator.comparingInt(Product::points))
                .orElseThrow();
    }

    @GetMapping("/total-points")
    public int getTotalPoints() {
        return PRODUCTS.stream()
                .mapToInt(Product::points)
                .sum();
    }
}
