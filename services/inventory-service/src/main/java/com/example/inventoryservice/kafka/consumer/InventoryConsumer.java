package com.example.inventoryservice.kafka.consumer;

import com.example.avro.OrderEvent;
import com.example.inventoryservice.dto.InventoryDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@KafkaListener(topics = "order-topic", groupId = "inventory-group")
public class InventoryConsumer {

    @KafkaHandler
    public void consumeOrderEvent(OrderEvent orderEvent) {
        log.info("Received raw Avro event: {}", orderEvent);
        var inventoryDto = new InventoryDto(
                orderEvent.getOrderId(),
                orderEvent.getProductId(),
                orderEvent.getQuantity()
        );
        // Print the DTO using the Lombok @ToString method
        log.info("Mapped to InventoryDto: {}", inventoryDto);
    }
}
