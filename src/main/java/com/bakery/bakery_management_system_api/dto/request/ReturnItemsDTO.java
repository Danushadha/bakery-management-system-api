package com.bakery.bakery_management_system_api.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ReturnItemsDTO {

    private long itemId;
    private Integer returnQty;
}
