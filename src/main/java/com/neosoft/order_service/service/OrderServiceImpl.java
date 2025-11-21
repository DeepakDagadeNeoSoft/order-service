package com.neosoft.order_service.service;

import com.neosoft.order_service.client.PaymentServiceClient;
import com.neosoft.order_service.client.ProductServiceClient;
import com.neosoft.order_service.entity.Order;
import com.neosoft.order_service.model.*;
import com.neosoft.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService
{
    @Value("microservices.product")
    private String producService;

   private final ProductServiceClient productServiceClient;
    private final OrderRepository orderRepository;
    private final PaymentServiceClient paymentServiceClient;

    private final RestTemplate restTemplate;
@Override
public Order createOrder(OrderDto dto) {
    productServiceClient.reduceQuantity(1L,1);
    log.info("Order Created");
        Order order = Order.builder()
                .productName(dto.getProductName())
                .quantity(dto.getQuantity())
                .totalPrice(dto.getTotalPrice())
                .build();
        Order dbOrder= orderRepository.save(order);
    PaymentRequest paymentRequest = PaymentRequest.builder()
            .orderId(10L)
            .amount(330.00)
            .currency("Rupees")
            .paymentMethod("Cash")
            .customer(Customer.builder()
                    .customerId(20L)
                    .email("deepak@example.com")
                    .mobile("9359499859")
                    .build())
            .build();
    paymentServiceClient.doPayment(paymentRequest);
       return dbOrder;

    }

    @Override
    public List<OrderResponse> getAllOrders() {
        String url = producService+"order/" + 1;
        ProductResponse productResponse= restTemplate.getForObject(url, ProductResponse.class);
        List<Order> all = orderRepository.findAll();
        List<OrderResponse> orderResponse=all.stream().map(order->{
            OrderResponse res = new OrderResponse();

            res.setProductResponse(productResponse);
            res.setProductName(order.getProductName());
            res.setQuantity(order.getQuantity());
            return res;
        }).collect(Collectors.toList());

        return orderResponse;

    }
}
