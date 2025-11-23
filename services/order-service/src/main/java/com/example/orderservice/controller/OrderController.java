package com.example.orderservice.controller;

import com.example.avro.OrderEvent;
import com.example.orderservice.dto.OrderDto;
import com.example.orderservice.kafka.producer.OrderProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderProducer orderProducer;

    @PostMapping
    public ResponseEntity<Map<String, String>> placeOrder (@RequestBody OrderDto orderDto) {
        var orderEvent = OrderEvent.newBuilder()
                .setOrderId(orderDto.getOrderId())
                .setProductId(orderDto.getProductId())
                .setQuantity(orderDto.getQuantity())
                .build();
        orderProducer.send(orderEvent);
        Map<String, String> response = Map.of(
                "message", "Order placed successfully!",
                "orderId", orderDto.getOrderId()
        );
        return ResponseEntity.ok(response);
    }
}
