package com.bakery.bakery_management_system_api.api;


import com.bakery.bakery_management_system_api.dto.request.ReturnRequestDTO;
import com.bakery.bakery_management_system_api.dto.response.orderResponseDTOS.RtnOrdConfmDTO;
import com.bakery.bakery_management_system_api.serviceImpl.ReturnOrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/returnItemControler")
@CrossOrigin(origins = "http:/localhost:5173")
public class ReturnOrderController {

    private final ReturnOrderService returnOrderService;

    public ReturnOrderController(ReturnOrderService returnOrderService) {
        this.returnOrderService = returnOrderService;
    }


    @PostMapping
    public RtnOrdConfmDTO saveReturns (@RequestBody ReturnRequestDTO dto){


        return returnOrderService.saveReturnOrder(dto);

    }
}