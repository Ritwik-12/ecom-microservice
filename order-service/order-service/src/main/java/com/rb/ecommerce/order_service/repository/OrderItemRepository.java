package com.rb.ecommerce.order_service.repository;

import com.rb.ecommerce.order_service.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {

    @Modifying
    @Transactional
    @Query("DELETE FROM OrderItem i WHERE i.order.id = ?1")
    void deleteBYOrderId(Long orderID);
}
