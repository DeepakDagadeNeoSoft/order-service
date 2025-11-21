package com.neosoft.order_service.model;

import lombok.Data;

import java.math.BigDecimal;
@Data
public class OrderResponse {
    private String productName;
    private Integer quantity;
    private BigDecimal totalPrice;
    private ProductResponse productResponse;
}
