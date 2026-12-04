package com.bakery.bakery_management_system_api.dto.response.orderResponseDTOS;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ReturnItemsResponseDTO {

    private  Long itemId;
    private String itemName;
    private Integer returnQty;
    private BigDecimal price;
    private BigDecimal lineTotal;
}
