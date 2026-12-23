package com.example.store;
import jakarta.validation.constraints.*;
import java.util.List;

public record VerifyPaymentRequest(
        @NotBlank String reference,
        @NotEmpty List<CreateOrderRequest.Item> items
) {}