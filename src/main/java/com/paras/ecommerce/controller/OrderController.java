package com.paras.ecommerce.controller;

import com.paras.ecommerce.dtos.CreateOrderRequest;
import com.paras.ecommerce.dtos.OrderDto;
import com.paras.ecommerce.entity.Order;
import com.paras.ecommerce.services.OrderService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final ModelMapper modelMapper;

    @GetMapping("/get-all-orders")
    public ResponseEntity<List<OrderDto>> getAllOrders() {
        return ResponseEntity.ok().body(orderService.getAllOrders());
    }

    @PostMapping("/create-order/{userId}")
    public ResponseEntity<OrderDto> createOrder(@RequestBody CreateOrderRequest createOrderRequest, @PathVariable Long userId) {
        return ResponseEntity.ok().body(orderService.createOrder(createOrderRequest, userId));
    }

    @PostMapping("delete-order/{order_id}")
    public ResponseEntity<OrderDto> deleteOrder(@PathVariable Long order_id) {
        return ResponseEntity.ok().body(orderService.cancelOrder(order_id,1L));
    }
}
