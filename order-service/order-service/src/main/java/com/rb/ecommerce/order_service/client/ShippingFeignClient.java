package com.rb.ecommerce.order_service.client;


import com.rb.ecommerce.order_service.dto.OrderRequestDTO;
import com.rb.ecommerce.order_service.dto.ShipmentDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name="shipping-service",path="/shipping")
public interface ShippingFeignClient {

    @PostMapping("/ship/add-shipment")
    ShipmentDTO addShipment(@RequestBody OrderRequestDTO orderRequestDTO);
}
