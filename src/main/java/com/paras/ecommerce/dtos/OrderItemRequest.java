package com.paras.ecommerce.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemRequest {
    @NotNull(message = "Product Id is mandatory")
    private Long productId;

    @NotNull(message = "Quantity must be provided")
    private Integer quantity;
}
