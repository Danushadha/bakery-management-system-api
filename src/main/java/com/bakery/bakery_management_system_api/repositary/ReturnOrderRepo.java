package com.bakery.bakery_management_system_api.repositary;

import com.bakery.bakery_management_system_api.entity.Orders.OrderDetails;
import com.bakery.bakery_management_system_api.entity.Orders.ReturnOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReturnOrderRepo extends JpaRepository <ReturnOrder , Long> {
    Optional<ReturnOrder> findByOrderDetails(OrderDetails savedOrder);
}
