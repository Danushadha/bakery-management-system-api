package com.bakery.bakery_management_system_api.entity.Orders;

import com.bakery.bakery_management_system_api.entity.ItemDetails;
import com.bakery.bakery_management_system_api.entity.Users;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.extern.apachecommons.CommonsLog;
import org.hibernate.annotations.Fetch;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "return_order_items",
        uniqueConstraints = {
            @UniqueConstraint(
                    columnNames = {"returnOrderItems_Id", "item_id"}
            )
        })

// here making unique orderid coloumn and itemid coloumn not to have duplicate same order id
// if user clicks same item in the same order which means if same item update that item
public class ReturnOrderItems {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "returnOrderItems_Id")
    private Long returnOrderItems_Id;

    @ManyToOne
    @JoinColumn(name = "returnOrderId")
    private ReturnOrder returnOrder;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id")
    private ItemDetails itemDetails;

    @Column(name = "returnedQty" , nullable = false )
    private Integer returnedQty;


    @Column(name = "price" , nullable = false, precision = 10, scale =  2)
    private BigDecimal price;


    @Column(name = "linetotal" , nullable = false, precision = 10, scale =  2)
    private BigDecimal linetotal;



}
