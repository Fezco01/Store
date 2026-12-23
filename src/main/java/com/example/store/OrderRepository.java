package com.example.store;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
    boolean existsByCustomerEmailIgnoreCaseAndStatus(String customerEmail, OrderStatus status);
}