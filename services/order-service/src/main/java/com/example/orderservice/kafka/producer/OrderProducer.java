package com.example.orderservice.kafka.producer;

import com.example.avro.OrderEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderProducer {
    private final KafkaTemplate<String, OrderEvent> kafkaTemplate;

    public void send(OrderEvent orderEvent) {
        log.info("Sending order event wit id:: {}", orderEvent.getOrderId());
        kafkaTemplate.send("order-topic", orderEvent.getOrderId(), orderEvent);
        log.info("Order event sent successfully!");
    }
}
