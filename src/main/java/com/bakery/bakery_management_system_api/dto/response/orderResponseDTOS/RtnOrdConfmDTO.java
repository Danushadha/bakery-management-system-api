package com.bakery.bakery_management_system_api.dto.response.orderResponseDTOS;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class RtnOrdConfmDTO {

    private Long totalReturnQty;
    private BigDecimal grandReturnTotal;

}
