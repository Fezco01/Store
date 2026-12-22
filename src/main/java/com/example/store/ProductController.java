package com.example.store;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductRepository repo;

    public ProductController(ProductRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Product> getAll() {return repo.findAll(); }

    @PostMapping
    public Product create(@RequestBody Product product) { return repo.save(product); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {repo.deleteById(id); }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody Product updated) {
        Product existing = repo.findById(id).orElseThrow();

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setPrice(updated.getPrice());
        existing.setCategory(updated.getCategory());
        existing.setImageUrl(updated.getImageUrl());
        existing.setStock(updated.getStock());

        return repo.save(existing);
    }
}