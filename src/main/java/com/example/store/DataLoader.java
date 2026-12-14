package com.example.store;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository repo;

    public DataLoader(ProductRepository repo) {
        this.repo = repo;
    }

    @Override
    public void run(String... args) {
        if (repo.count() == 0) {
            repo.save(new Product("Oracle Air Max", "Shoes", 85000, 20));
            repo.save(new Product("iPhone 14 Case", "Accessories", 15000, 50));
            repo.save(new Product("Ankara By Fez Gown", "Fashion", 45000, 10));
            repo.save(new Product("50cl Bottle Water Pack", "Groceries", 5000, 100));
        }
    }
}
