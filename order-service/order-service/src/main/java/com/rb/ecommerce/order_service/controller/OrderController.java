package com.rb.ecommerce.order_service.controller;


import com.rb.ecommerce.order_service.client.InventoryOpenFeignClient;
import com.rb.ecommerce.order_service.dto.OrderRequestDTO;
import com.rb.ecommerce.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/core")
public class OrderController {

    private final OrderService orderService;



    @GetMapping("/helloOrders")
    public String helloOrder(){
        return "Hello form order service!";
    }

    @GetMapping
    public ResponseEntity<List<OrderRequestDTO>> getAllOrders(){
        List<OrderRequestDTO> allOrders=orderService.getAllOrders();
        return new ResponseEntity<>(allOrders, HttpStatus.OK);
    }

    @GetMapping("/{orderId}")
    public ResponseEntity<OrderRequestDTO> getOrderById(@PathVariable Long orderId){
           OrderRequestDTO order= orderService.getOrderById(orderId);
           return new ResponseEntity<>(order,HttpStatus.OK);
    }

    @PostMapping("/create-order")
    public ResponseEntity<OrderRequestDTO> createOrder(@RequestBody OrderRequestDTO orderRequestDTO){
      OrderRequestDTO orderRequestDTO1=  orderService.createOrder(orderRequestDTO);
      return new ResponseEntity<>(orderRequestDTO1,HttpStatus.OK);
    }

    @PostMapping("/cancel-order/{orderId}")
    public ResponseEntity<OrderRequestDTO> cancelOrder(@PathVariable Long orderId){
        OrderRequestDTO orderRequestDTO1= orderService.cancelOrder(orderId);
        return new ResponseEntity<>(orderRequestDTO1,HttpStatus.OK);
    }
}
