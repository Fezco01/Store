package com.example.store;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity @Table(name="orders")
public class Order {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String customerEmail;
    private String items;
    private double total;
    private String paystackRef;
    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String e) { this.customerEmail = e; }
    public String getItems() { return items; }
    public void setItems(String i) { this.items = i; }
    public double getTotal() { return total; }
    public void setTotal(double t) { this.total = t; }
    public String getPaystackRef() { return paystackRef; }
    public void setPaystackRef(String r) { this.paystackRef = r; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}