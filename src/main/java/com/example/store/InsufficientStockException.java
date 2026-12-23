package com.example.store;
public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String m) { super(m); }
}