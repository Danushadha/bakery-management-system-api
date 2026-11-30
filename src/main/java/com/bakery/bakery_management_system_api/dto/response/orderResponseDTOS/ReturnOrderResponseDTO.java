package com.bakery.bakery_management_system_api.dto.response.orderResponseDTOS;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ReturnOrderResponseDTO {

    private Long returnOrderId;
    private BigDecimal grandRtnTotal;
    private Long totalRtnQty;

    private List <ReturnItemsResponseDTO> returnItemsResponseDTOS;
}
