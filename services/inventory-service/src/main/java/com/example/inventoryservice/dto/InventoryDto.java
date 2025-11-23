package com.example.inventoryservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString // Lombok generates a nice toString() for printing
public class InventoryDto {
    private String orderId;
    private String productId;
    private int quantity;
}
