package com.paras.ecommerce.dtos;

import com.paras.ecommerce.entity.OrderItem;
import com.paras.ecommerce.enums.OrderStatus;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderDto {
    private Long userId;
    private Long orderId;
    private Double totalPrice;
    private OrderStatus orderStatus = OrderStatus.PENDING;
    private List<OrderItemRequest> orderItemRequests;

}
