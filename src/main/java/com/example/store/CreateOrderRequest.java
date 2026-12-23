package com.example.store;
import jakarta.validation.constraints.*;
import java.util.List;

public record CreateOrderRequest(
        @Email @NotBlank String customerEmail,
        @NotEmpty List<Item> items
) {
    public record Item(@NotNull Long productId, @Min(1) int qty) {}
}