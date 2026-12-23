package com.example.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class OrderService {
    private final OrderRepository orderRepo;
    private final ProductRepository productRepo;
    private final String paystackSecret;

    public OrderService(OrderRepository orderRepo, ProductRepository productRepo,
                        @Value("${paystack.secret-key}") String paystackSecret) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
        this.paystackSecret = paystackSecret;
    }

    @Transactional
    public Order createOrder(CreateOrderRequest req) {
        double total = 0;
        StringBuilder summary = new StringBuilder();

        for (var item : req.items()) {
            Product p = productRepo.findById(item.productId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + item.productId()));
            if (p.getStock() < item.qty()) {
                throw new InsufficientStockException(
                        "Only " + p.getStock() + " left for " + p.getName());
            }
            total += p.getPrice() * item.qty();
            summary.append(p.getName()).append(" x").append(item.qty()).append(", ");
        }

        Order o = new Order();
        o.setCustomerEmail(req.customerEmail());
        o.setItems(summary.toString());
        o.setTotal(total);
        o.setStatus(OrderStatus.PENDING);
        return orderRepo.save(o);
    }

    @Transactional
    public Order markPaidAndDeductStock(Long orderId, String paystackRef, CreateOrderRequest req) {
        Order o = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderId));
        if (o.getStatus() == OrderStatus.PAID) return o;

        for (var item : req.items()) {
            Product p = productRepo.findById(item.productId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + item.productId()));
            if (p.getStock() < item.qty()) {
                o.setStatus(OrderStatus.FAILED);
                orderRepo.save(o);
                throw new InsufficientStockException("Only " + p.getStock() + " left for " + p.getName());
            }
            p.setStock(p.getStock() - item.qty());
            productRepo.save(p);
        }
        o.setPaystackRef(paystackRef);
        o.setStatus(OrderStatus.PAID);
        return orderRepo.save(o);
    }

    @Transactional
    public Order verifyAndMarkPaid(Long orderId, VerifyPaymentRequest req) {
        Order o = orderRepo.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderId));
        if (o.getStatus() == OrderStatus.PAID) return o;

        Map response = RestClient.create()
                .get()
                .uri("https://api.paystack.co/transaction/verify/" + req.reference())
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + paystackSecret)
                .retrieve()
                .body(Map.class);

        Map data = response == null ? null : (Map) response.get("data");
        if (data == null || data.get("status") == null || data.get("amount") == null) {
            throw new InsufficientStockException("Could not verify payment with Paystack");
        }

        String status = (String) data.get("status");
        long amountKobo = ((Number) data.get("amount")).longValue();
        long expectedKobo = Math.round(o.getTotal() * 100);

        if (!"success".equals(status) || amountKobo != expectedKobo) {
            o.setStatus(OrderStatus.FAILED);
            o.setPaystackRef(req.reference());
            orderRepo.save(o);
            throw new InsufficientStockException("Payment verification failed");
        }

        CreateOrderRequest createReq = new CreateOrderRequest(o.getCustomerEmail(), req.items());
        return markPaidAndDeductStock(orderId, req.reference(), createReq);
    }
}