package com.paras.ecommerce.dtos;

import com.paras.ecommerce.entity.Category;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {
    private String productCode;
    private String name;
    private String description;
    private Double price;
    private Category category;
    private Integer stock;
}
