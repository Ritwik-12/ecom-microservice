package com.rb.ecommerce.order_service.client;


import com.rb.ecommerce.order_service.dto.OrderRequestDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name="inventory-service",path="/inventory")
public interface InventoryOpenFeignClient {

    @PutMapping("/product/reduce-stock")
    Double reduceStock(@RequestBody OrderRequestDTO orderRequestDTO);

   @PutMapping("/product/add-stock")
    void addStock(@RequestBody OrderRequestDTO orderRequestDTO);

}
