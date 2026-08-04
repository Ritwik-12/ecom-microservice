package com.rb.ecommerce.inventory_service.service;


import com.rb.ecommerce.inventory_service.dto.OrderRequestDTO;
import com.rb.ecommerce.inventory_service.dto.OrderRequestItemDTO;
import com.rb.ecommerce.inventory_service.dto.ProductDTO;
import com.rb.ecommerce.inventory_service.entity.Product;
import com.rb.ecommerce.inventory_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductService {

    private final ModelMapper modelMapper;
    private final ProductRepository productRepository;


    public List<ProductDTO> getAllProducts(){
        log.info("fetching all inventory items {}");
        List<Product> products=productRepository.findAll();

        List<ProductDTO> allProducts=products.stream()
                .map((p)->modelMapper.map(p,ProductDTO.class))
                .toList();
        return allProducts;
    }

    public ProductDTO getProductById(Long productId){

        log.info("fetching product with specific id {}0");
       Product product= productRepository.findById(productId)
               .orElseThrow(()->new RuntimeException("Product with id not found"));

       return modelMapper.map(product, ProductDTO.class);
    }

    @Transactional
    public Double reduceStock(OrderRequestDTO orderRequestDTO) {
        log.info("reducint the stock {}");
        Double totalAmount=0.0;
       for(OrderRequestItemDTO item: orderRequestDTO.getItems()){
           Long pid=item.getProductId();
           Product product=productRepository.findById(pid)
                   .orElseThrow(()->new RuntimeException("Order with id not found!"));
           if(item.getQuantity()<=product.getStock()){
               totalAmount=totalAmount+(product.getPrice()* item.getQuantity());
               product.setStock(product.getStock()- item.getQuantity());
               productRepository.save(product);
           }
       }

       return totalAmount;
    }

    @Transactional
    public void addStock(OrderRequestDTO orderRequestDTO) {

        log.info("adding back the stock into inventory when order get canclled {}");

         for(OrderRequestItemDTO item:orderRequestDTO.getItems()){
               Long productId=item.getProductId();
               Product product=productRepository.findById(productId)
                       .orElseThrow(()->new RuntimeException("Product not found with the id!"));
               product.setStock(product.getStock()+item.getQuantity());
               productRepository.save(product);
         }
    }
}
