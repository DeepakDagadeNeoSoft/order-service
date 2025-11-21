package com.neosoft.order_service.model;
import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private Long orderId;
    private String status;
    private double amount;
    private String currency;
    private String paymentMethod;
    private String referenceId;
    private String message;
}