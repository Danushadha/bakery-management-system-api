package com.bakery.bakery_management_system_api.serviceImpl;


import com.bakery.bakery_management_system_api.dto.request.ReturnItemsDTO;
import com.bakery.bakery_management_system_api.dto.request.ReturnRequestDTO;
import com.bakery.bakery_management_system_api.dto.response.orderResponseDTOS.ReturnItemsResponseDTO;
import com.bakery.bakery_management_system_api.dto.response.orderResponseDTOS.ReturnOrderResponseDTO;
import com.bakery.bakery_management_system_api.dto.response.orderResponseDTOS.RtnOrdConfmDTO;
import com.bakery.bakery_management_system_api.entity.ItemDetails;
import com.bakery.bakery_management_system_api.entity.Orders.OrderDetails;
import com.bakery.bakery_management_system_api.entity.Orders.OrderedItems;
import com.bakery.bakery_management_system_api.entity.Orders.ReturnOrder;
import com.bakery.bakery_management_system_api.entity.Orders.ReturnOrderItems;
import com.bakery.bakery_management_system_api.entity.Users;
import com.bakery.bakery_management_system_api.repositary.*;
import jakarta.transaction.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReturnOrderService {

    private final OrderRepo orderRepo;
    private final OrderItemsRepo orderItemsRepo;
    private final ItemDetailsRepo itemDetailsRepo;
    private final ReturnOrderRepo returnOrderRepo;
    private final UserRepo userRepo;


    private final RetrunOrderItemsRepo retrunOrderItemsRepo;

    public ReturnOrderService(OrderRepo orderRepo, OrderItemsRepo orderItemsRepo, ItemDetailsRepo itemDetailsRepo, UserRepo userRepo, ReturnOrderRepo returnOrderRepo, RetrunOrderItemsRepo retrunOrderItemsRepo) {
        this.orderRepo = orderRepo;
        this.orderItemsRepo = orderItemsRepo;
        this.itemDetailsRepo = itemDetailsRepo;
        this.returnOrderRepo = returnOrderRepo;
        this.userRepo = userRepo;
        this.retrunOrderItemsRepo = retrunOrderItemsRepo;
    }


    private Users getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        return userRepo.findByUserName(username)
                .orElseThrow(() ->
                        new RuntimeException("Authenticated User Not found"));
    }


    @Transactional
    public ReturnOrderResponseDTO saveReturnOrder(ReturnRequestDTO dto) {


        OrderDetails savedOrder = orderRepo.findById(dto.getOrderId())
                .orElseThrow(()->new RuntimeException("Order Not found"));



        ReturnOrder savedReturnOrder = returnOrderRepo
                .findByOrderDetails(savedOrder)
                .orElseGet(() -> {
                    ReturnOrder newReturnOrder = new ReturnOrder();
                    newReturnOrder.setOrderDetails(savedOrder);
                    newReturnOrder.setUsers(getCurrentUser());

                    return returnOrderRepo.save(newReturnOrder);
                });




        for (ReturnItemsDTO itemsDTO : dto.getReturnItems()){

            ItemDetails savedItem = itemDetailsRepo.findById(itemsDTO.getItemId())
                    .orElseThrow(()-> new RuntimeException("Item Not Found"));

            List<OrderedItems> orderedItems = orderItemsRepo
                    .findByOrderDetailsAndItemDetails(savedOrder, savedItem);

            if (orderedItems.isEmpty()){
                throw new RuntimeException("Items is not belong to this order");
            }

            long totalDeliveredItems = orderedItems.stream()
                    .mapToLong(item-> item.getQty()).sum();



            Integer returnQty = itemsDTO.getReturnQty();

            if (returnQty==null||returnQty<0){
                throw new RuntimeException("Invalid Return Qty... ");
            }

            if (returnQty > totalDeliveredItems){
                throw new RuntimeException("Return Qty cannot be greater than total delivered Qty for " + savedItem.getItemName());
            }



            ReturnOrderItems existingOrder = retrunOrderItemsRepo
                    .findByreturnOrderAndItemDetails(savedReturnOrder , savedItem)
                    .orElse(null);


            if (returnQty==0){

                if(existingOrder!=null){
                    retrunOrderItemsRepo.delete(existingOrder);

                }
                
                continue;
            }

            BigDecimal unitPrice = orderedItems.get(0).getUnitPrice();

            BigDecimal returnValue  = unitPrice.multiply(BigDecimal.valueOf(returnQty));



            ReturnOrderItems returnOrderItems;

            // if there's existing orders update it or create new order

            if (existingOrder!=null){

                returnOrderItems=existingOrder;
            }

            else {

                returnOrderItems=new ReturnOrderItems();
                returnOrderItems.setReturnOrder(savedReturnOrder);
                returnOrderItems.setItemDetails(savedItem);


            }

            returnOrderItems.setReturnedQty(returnQty);
            returnOrderItems.setPrice(unitPrice);
            returnOrderItems.setLinetotal(returnValue);

           retrunOrderItemsRepo.save(returnOrderItems);

        }

        // Retrieve all return items belonging to this parent
        List<ReturnOrderItems> allReturnItems =
                retrunOrderItemsRepo.findByReturnOrder(savedReturnOrder);

        // Calculate parent totals
        long totalRtnQty = 0L;
        BigDecimal grandReturnTotal = BigDecimal.ZERO;

        for (ReturnOrderItems item : allReturnItems) {

            totalRtnQty += item.getReturnedQty();

            grandReturnTotal = grandReturnTotal.add(
                    item.getLinetotal()
            );
        }

        // Update parent
        savedReturnOrder.setTotalReturnQty(totalRtnQty);
        savedReturnOrder.setReturnGarndTotal(grandReturnTotal);

        ReturnOrder savedRtnOrder= returnOrderRepo.save(savedReturnOrder);

        return getReturnOrderDetails(savedRtnOrder);
    }

    // this is seperate helper method


    private ReturnOrderResponseDTO getReturnOrderDetails (ReturnOrder savedRtnOrder){

        ReturnOrder returnOrder = returnOrderRepo
                .findById(savedRtnOrder.getReturnOrderId()).orElseThrow(()->new RuntimeException("order Not found to send back saved in return"));

        if (returnOrder==null){

            return null;
        }

        //checking what searched id with retrieved id what after saved

        if(!returnOrder.getReturnOrderId().equals(savedRtnOrder.getReturnOrderId())){

            throw new RuntimeException("Incorrect Order found in database");

        }

        List <ReturnOrderItems> returnItemsList = retrunOrderItemsRepo
                .findByReturnOrder(returnOrder);

        List <ReturnItemsResponseDTO> returItemResponseList  = new ArrayList<>();


        for (ReturnOrderItems returnItem : returnItemsList){

            ReturnItemsResponseDTO rtnItmResDTO = new ReturnItemsResponseDTO();

            rtnItmResDTO.setItemId(returnItem.getItemDetails().getId());
            rtnItmResDTO.setItemName(returnItem.getItemDetails().getItemName());
            rtnItmResDTO.setPrice(returnItem.getPrice());
            rtnItmResDTO.setLineTotal(returnItem.getLinetotal());
            rtnItmResDTO.setReturnQty(returnItem.getReturnedQty());

            returItemResponseList.add(rtnItmResDTO);

        }

        ReturnOrderResponseDTO rtnResponseDto = new ReturnOrderResponseDTO();

        rtnResponseDto.setReturnOrderId(returnOrder.getReturnOrderId());
        rtnResponseDto.setTotalRtnQty(returnOrder.getTotalReturnQty());
        rtnResponseDto.setGrandRtnTotal(returnOrder.getReturnGarndTotal());
        rtnResponseDto.setReturnItemsResponseDTOS(returItemResponseList);

        return rtnResponseDto;

    }

}
