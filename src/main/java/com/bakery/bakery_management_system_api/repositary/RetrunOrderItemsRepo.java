package com.bakery.bakery_management_system_api.repositary;

import com.bakery.bakery_management_system_api.entity.ItemDetails;
import com.bakery.bakery_management_system_api.entity.Orders.OrderDetails;
import com.bakery.bakery_management_system_api.entity.Orders.ReturnOrder;
import com.bakery.bakery_management_system_api.entity.Orders.ReturnOrderItems;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RetrunOrderItemsRepo extends JpaRepository <ReturnOrderItems, Long> {

    Optional<ReturnOrderItems> findByreturnOrderAndItemDetails(ReturnOrder Rtnorder , ItemDetails item);

    List<ReturnOrderItems> findByReturnOrder(ReturnOrder returnOrder);

}
