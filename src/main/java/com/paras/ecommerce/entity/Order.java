package com.paras.ecommerce.entity;

import com.paras.ecommerce.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    @OneToMany
    private List<OrderItem> products = new ArrayList<>();

    @OneToOne(cascade = CascadeType.ALL)
    private User user;

    private Double totalPrice;

    private OrderStatus orderStatus;


}
