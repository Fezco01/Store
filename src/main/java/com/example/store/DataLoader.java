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
        if (repo.count() > 0) return;

        Product p1 = new Product();
        p1.setName("Nike Air Shoe");
        p1.setPrice(85000);
        p1.setCategory("Shoes");
        p1.setImageUrl("https://images.unsplash.com/photo-1542291026-7eec264c27ff?w=600");
        p1.setDescription("Quality product from Fez Store. Fast delivery in Lagos.");
        p1.setStock(10);
        repo.save(p1);

        Product p2 = new Product();
        p2.setName("iPhone Case");
        p2.setPrice(15000);
        p2.setCategory("Accessories");
        p2.setImageUrl("https://images.unsplash.com/photo-1601593346740-925612772716?w=600");
        p2.setDescription("Quality product from Fez Store. Fast delivery in Lagos.");
        p2.setStock(10);
        repo.save(p2);

        Product p3 = new Product();
        p3.setName("Ankara Gown");
        p3.setPrice(45000);
        p3.setCategory("Fashion");
        p3.setImageUrl("https://images.unsplash.com/photo-1594938298603-c8148c4dae35?w=600");
        p3.setDescription("Quality product from Fez Store. Fast delivery in Lagos.");
        p3.setStock(10);
        repo.save(p3);

        Product p4 = new Product();
        p4.setName("Water Bottle");
        p4.setPrice(8000);
        p4.setCategory("Accessories");
        p4.setImageUrl("https://images.unsplash.com/photo-1523362628745-0c100150b504?w=600");
        p4.setDescription("Quality product from Fez Store. Fast delivery in Lagos.");
        p4.setStock(10);
        repo.save(p4);
    }
}