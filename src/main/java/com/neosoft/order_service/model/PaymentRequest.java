package com.neosoft.order_service.model;

import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequest {
    private Long orderId;
    private double amount;
    private String currency;
    private String paymentMethod;
    private Customer customer;
}