package com.saraswathi.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class OrderDto {
    private String userName;

    private Long productId;

    private String productName;

    private int quantity;

    private double price;

    private String status;
}
