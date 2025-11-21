package com.neosoft.order_service.model;

import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    private Long customerId;
    private String email;
    private String mobile;
}