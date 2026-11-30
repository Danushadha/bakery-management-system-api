package com.bakery.bakery_management_system_api.entity.Orders;


import com.bakery.bakery_management_system_api.entity.Users;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SecondaryRow;
import org.springframework.security.core.userdetails.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "ReturnOrder")
public class ReturnOrder {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "returnOrderId")
    private Long returnOrderId;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    private OrderDetails orderDetails;

    @ManyToOne
    @JoinColumn(name = "id", nullable = false)
    private Users users;

    @CreationTimestamp
    @Column(name = "createdAt" , nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "totalReturnQty")
    private Long totalReturnQty;

    @Column(name = "returnGarndTotal")
    private BigDecimal returnGarndTotal;
}
