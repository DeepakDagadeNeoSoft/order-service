package com.neosoft.order_service.client;


import com.neosoft.order_service.exception.CustomeException;
import com.neosoft.order_service.model.PaymentRequest;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@CircuitBreaker(name = "productServiceCircuitBreaker", fallbackMethod = "productFallback")
@FeignClient(name="product", url="${microservices.product}")
public interface ProductServiceClient {
    @PutMapping("/product/reduce-quantity/{id}")
    public ResponseEntity<Long>
    reduceQuantity(@PathVariable("id")
                   Long productId,
                   @RequestParam Integer quantity);


    // Fallback method (same parameters + Throwable at the end)
    default void productFallback() {
        throw new CustomeException("Product Service not available","INTERNAL SERVICE",500);

    }
}
