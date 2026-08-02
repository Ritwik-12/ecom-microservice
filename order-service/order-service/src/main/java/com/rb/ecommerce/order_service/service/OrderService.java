package com.rb.ecommerce.order_service.service;


import com.rb.ecommerce.order_service.client.InventoryOpenFeignClient;
import com.rb.ecommerce.order_service.dto.OrderRequestDTO;
import com.rb.ecommerce.order_service.entity.Order;
import com.rb.ecommerce.order_service.entity.OrderItem;
import com.rb.ecommerce.order_service.entity.OrderStatus;
import com.rb.ecommerce.order_service.repository.OrderRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderService {

     private final OrderRepository orderRepository;
     private final ModelMapper modelMapper;
    private final InventoryOpenFeignClient inventoryOpenFeignClient;

     public  List<OrderRequestDTO> getAllOrders(){
       List<Order> orders= orderRepository.findAll();
       return orders.stream()
               .map((o)->modelMapper.map(o,OrderRequestDTO.class))
               .toList();
     }

     public OrderRequestDTO getOrderById(Long orderId){
          Order order=  orderRepository.findById(orderId)
                  .orElseThrow(()->new RuntimeException("Order not found with the id!"));

          return modelMapper.map(order,OrderRequestDTO.class);
     }

     @Transactional
    // @Retry(name="inventoryRetry",fallbackMethod = "createOrderFallback")
    // @RateLimiter(name="inventoryRateLimiter",fallbackMethod = "createOrderFallback")
     @CircuitBreaker(name="inventoryCircuitBreaker",fallbackMethod ="createOrderFallback" )
    public OrderRequestDTO createOrder(OrderRequestDTO orderRequestDTO) {
         log.info("create order method has been called{}");
       Double totalPrice=  inventoryOpenFeignClient.reduceStock(orderRequestDTO);
       Order orders=modelMapper.map(orderRequestDTO, Order.class);
       for(OrderItem item:orders.getOrderItems()){
           item.setOrder(orders);
       }
       orders.setTotalPrice(totalPrice);
       orders.setOrderStatus(OrderStatus.CONFIRMED);
        Order savedOrder=orderRepository.save(orders);
        return modelMapper.map(savedOrder,OrderRequestDTO.class);
    }

    public OrderRequestDTO createOrderFallback(OrderRequestDTO orderRequestDTO,Throwable throwable){
            log.error("Fallback occurred due to : {} ",throwable.getMessage());
            return new OrderRequestDTO();
    }
}
