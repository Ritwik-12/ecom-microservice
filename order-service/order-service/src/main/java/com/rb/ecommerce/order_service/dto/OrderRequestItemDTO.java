package com.rb.ecommerce.order_service.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestItemDTO {

    private Long id;
    private Long productId;
    private Integer quantity;
}
