package com.example.store;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins="*")
@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;

    public OrderController(OrderRepository orderRepo, ProductRepository productRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }

    @GetMapping
    public List<Order> getAll() {
        return orderRepo.findAll();
    }

    @PostMapping
    public Order create(@RequestBody Order order) {
        Product p = productRepo.findById(order.getProductId()).orElseThrow();
        order.setTotalPrice(p.getPrice() * order.getQuantity());
        order.setStatus("PENDING");
        return orderRepo.save(order);
    }

    @PutMapping("/{id}/status")
    public Order updateStatus(@PathVariable Long id, @RequestParam String status) {
        Order order = orderRepo.findById(id).orElseThrow();
        order.setStatus(status);
        return orderRepo.save(order);
    }

}
