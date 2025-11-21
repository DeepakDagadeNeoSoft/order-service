package com.neosoft.order_service.client;

import com.neosoft.order_service.exception.CustomeException;
import com.neosoft.order_service.model.PaymentRequest;
import com.neosoft.order_service.model.PaymentResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@CircuitBreaker(name = "paymentServiceCircuitBreaker", fallbackMethod = "paymentFallback")
@FeignClient(name="payment", url="${microservices.payment}")
public interface PaymentServiceClient {
    @PostMapping("/api/payments/add")
     ResponseEntity<PaymentResponse> doPayment(@RequestBody PaymentRequest request);



    // Fallback method (same parameters + Throwable at the end)
    default void paymentFallback() {
        throw new CustomeException("Payment Service not available","INTERNAL SERVICE",500);

    }
}
