package com.rb.ecommerce.inventory_service.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestItemDTO {

    private Long productId;
    private Integer quantity;
}
