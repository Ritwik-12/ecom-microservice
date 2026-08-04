package com.rb.ecommerce.shipping_service.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestItemDTO {

    private Long productID;
    private Integer quantity;
}
