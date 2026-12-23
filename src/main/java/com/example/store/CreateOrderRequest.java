package com.example.store;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record CreateOrderRequest(
        @Email @NotBlank String customerEmail,
        @NotEmpty List<@Valid Item> items,
        String promoCode,
        String deliveryArea
) {
    public record Item(
            @NotNull Long productId,
            @NotNull @Min(1) Integer qty
    ) {}
}