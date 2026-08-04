package com.rb.ecommerce.inventory_service.controller;



import com.rb.ecommerce.inventory_service.clients.OrderFeignClient;
import com.rb.ecommerce.inventory_service.dto.OrderRequestDTO;
import com.rb.ecommerce.inventory_service.dto.ProductDTO;
import com.rb.ecommerce.inventory_service.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;

    private final OrderFeignClient orderFeignClient;


    @GetMapping("/fetchOrders")
    public String fetchOrderFromOrderService(){
      //  ServiceInstance orderService= discoveryClient.getInstances("order-service").getFirst();
//        return restClient.get()
//                .uri(orderService.getUri()+"/orders/core/helloOrder")
//                .retrieve()
//                .body(String.class);

        return orderFeignClient.helloOrders();
    }


    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts(){

        List<ProductDTO> products=productService.getAllProducts();
        return new ResponseEntity<>(products, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long productId){
           ProductDTO product= productService.getProductById(productId);
           return new ResponseEntity<>(product,HttpStatus.OK);
    }

    @PutMapping("/reduce-stock")
    public ResponseEntity<Double> reduceStock(@RequestBody OrderRequestDTO orderRequestDTO){
             Double totalAmount=  productService.reduceStock(orderRequestDTO);
             return new ResponseEntity<>(totalAmount,HttpStatus.OK);
    }

    @PutMapping("/add-stock")
    public ResponseEntity<Void> addStock(@RequestBody OrderRequestDTO orderRequestDTO){

        productService.addStock(orderRequestDTO);
        return new ResponseEntity<>(HttpStatus.OK);

    }



}
