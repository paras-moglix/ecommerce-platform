package com.paras.ecommerce.services;

import com.paras.ecommerce.Repositories.OrderRepo;
import com.paras.ecommerce.Repositories.ProductRepo;
import com.paras.ecommerce.Repositories.UserRepository;
import com.paras.ecommerce.dtos.CreateOrderRequest;
import com.paras.ecommerce.dtos.OrderDto;
import com.paras.ecommerce.dtos.OrderItemRequest;
import com.paras.ecommerce.entity.Order;
import com.paras.ecommerce.entity.OrderItem;
import com.paras.ecommerce.entity.Product;
import com.paras.ecommerce.entity.User;
import com.paras.ecommerce.enums.OrderStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final ProductRepo productRepository;
    private final OrderRepo orderRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Transactional
    public OrderDto createOrder(CreateOrderRequest request, Long userId) {

        if (request.getOrderItems() == null ||
                request.getOrderItems().isEmpty()) {
            throw new IllegalArgumentException(
                    "Order must contain at least one item");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setOrderStatus(OrderStatus.PENDING);

        Double totalPrice = 0.0;

        for (OrderItemRequest itemRequest : request.getOrderItems()) {

            if (itemRequest.getProductId() == null ||
                    itemRequest.getQuantity() == null ||
                    itemRequest.getQuantity() <= 0) {
                throw new IllegalArgumentException("Invalid order item");
            }

            Product product = productRepository
                    .findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            if (product.getStock() < itemRequest.getQuantity()) {
                throw new RuntimeException(
                        "Insufficient stock for " + product.getName()
                                + ". Available stock: " + product.getStock());
            }

            product.setStock(
                    product.getStock() - itemRequest.getQuantity());

            Double itemPrice = product.getPrice() * itemRequest.getQuantity();

            totalPrice += itemPrice;

            OrderItem orderItem = new OrderItem();
            orderItem.setProduct(product);
            orderItem.setQuantity(itemRequest.getQuantity());

            order.addOrderItem(orderItem);
        }

        orderRepository.save(order);       order.setTotalPrice(totalPrice);
        Order savedOrder = orderRepository.save(order);
        OrderDto orderDto = new OrderDto();
        orderDto.setOrderId(savedOrder.getId());
        orderDto.setOrderItemRequests(request.getOrderItems());
        orderDto.setOrderStatus(savedOrder.getOrderStatus());
        orderDto.setTotalPrice(savedOrder.getTotalPrice());


        return orderDto;
    }

    @Transactional
    public OrderDto cancelOrder(Long orderId, Long userId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        if (!order.getUser().getId().equals(userId)) {
            throw new RuntimeException("You are not authorized to cancel this order");
        }

        if (order.getOrderStatus() == OrderStatus.CANCELLED) {
            throw new RuntimeException("Order is already cancelled");
        }

        if (order.getOrderStatus() != OrderStatus.PENDING) {
            throw new RuntimeException("Only pending orders can be cancelled");
        }

        for (OrderItem orderItem : order.getOrderItems()) {

            Product product = orderItem.getProduct();

            product.setStock(
                    product.getStock() + orderItem.getQuantity()
            );
        }

        order.setOrderStatus(OrderStatus.CANCELLED);

        Order savedOrder = orderRepository.save(order);

        OrderDto orderDto = new OrderDto();
        orderDto.setOrderId(savedOrder.getId());
        orderDto.setOrderStatus(savedOrder.getOrderStatus());
        orderDto.setTotalPrice(savedOrder.getTotalPrice());

        return orderDto;
    }


    public List<OrderDto> getAllOrders() {
        List<Order> orders = orderRepository.findAll();
        return orders.stream().map(x -> modelMapper.map(x,OrderDto.class)).toList();
    }
}
