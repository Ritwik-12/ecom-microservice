package com.rb.ecommerce.shipping_service.controller;


import com.rb.ecommerce.shipping_service.dto.OrderRequestDTO;
import com.rb.ecommerce.shipping_service.dto.ShipmentDTO;
import com.rb.ecommerce.shipping_service.service.ShipmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ship")
@Slf4j
@RequiredArgsConstructor
public class ShippingController {

    private final ShipmentService shipmentService;

    @GetMapping
    public ResponseEntity<List<ShipmentDTO>> getAllShipment(){
         List<ShipmentDTO>  allShipment= shipmentService.getAllShipment();
         return new ResponseEntity<>(allShipment, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShipmentDTO>  getShipmentById(@PathVariable Long id){
          ShipmentDTO shipmentDTO=  shipmentService.getShipmentById(id);
          return new ResponseEntity<>(shipmentDTO,HttpStatus.OK);
    }
    @PostMapping("/add-shipment")
    public ResponseEntity<ShipmentDTO> createNewShipment(@RequestBody OrderRequestDTO orderRequestDTO){

        ShipmentDTO shipmentDTO=shipmentService.createNewShipment(orderRequestDTO);
        return new ResponseEntity<>(shipmentDTO,HttpStatus.OK);

    }
}
