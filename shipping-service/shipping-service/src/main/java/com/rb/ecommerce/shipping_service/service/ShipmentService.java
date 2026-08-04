package com.rb.ecommerce.shipping_service.service;


import com.rb.ecommerce.shipping_service.dto.OrderRequestDTO;
import com.rb.ecommerce.shipping_service.dto.ShipmentDTO;
import com.rb.ecommerce.shipping_service.entity.Shipment;
import com.rb.ecommerce.shipping_service.entity.ShippingStatus;
import com.rb.ecommerce.shipping_service.repository.ShipmentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final ModelMapper modelMapper;

    public List<ShipmentDTO> getAllShipment() {
       List<Shipment> shipments=shipmentRepository.findAll();
      return  shipments.stream()
               .map((s)->modelMapper.map(s,ShipmentDTO.class))
               .toList();
    }

    public ShipmentDTO getShipmentById(Long id){
           Shipment shipment= shipmentRepository.findById(id)
                    .orElseThrow(()->new RuntimeException("Shipment not found with id !"));

           return modelMapper.map(shipment,ShipmentDTO.class);
    }

    public ShipmentDTO createNewShipment(OrderRequestDTO orderRequestDTO) {

        Shipment shipment=new Shipment();
        shipment.setCarrier("Fedx");
        shipment.setOriginAddress("India");
        shipment.setDestinationAddress("America");
        shipment.setOrderId(orderRequestDTO.getId());
        shipment.setStatus(ShippingStatus.PENDING);
        shipmentRepository.save(shipment);

        return modelMapper.map(shipment,ShipmentDTO.class);

    }
}
