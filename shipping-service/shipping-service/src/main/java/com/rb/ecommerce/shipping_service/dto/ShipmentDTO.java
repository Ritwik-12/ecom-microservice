package com.rb.ecommerce.shipping_service.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentDTO {

    private String carrier;
    private String status;
    private String originAddress;
    private String destinationAddress;
}
