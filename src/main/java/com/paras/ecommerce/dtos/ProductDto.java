package com.paras.ecommerce.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {
    private String productCode;
    private String name;
    private String description;
    private Integer price;
    private Integer stock;
}
