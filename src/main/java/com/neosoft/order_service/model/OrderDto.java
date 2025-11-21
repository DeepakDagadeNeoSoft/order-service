package com.neosoft.order_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class OrderDto {
    private String productName;
    private Integer quantity;
    private BigDecimal totalPrice;
}
