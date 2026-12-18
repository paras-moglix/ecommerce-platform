package com.paras.ecommerce.dtos;

import com.opencsv.bean.CsvBindByName;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductCSVDto {

        @CsvBindByName(column = "product_code")
        @NotBlank(message = "Product code cannot be null")
        private String productCode;

        @CsvBindByName(column = "name")
        @NotBlank(message = "Name cannot be null")
        private String name;

        @CsvBindByName(column = "description")
        private String description;

        @CsvBindByName(column = "price")
        @NotNull
        @Min(1)
        private Double price;

        @CsvBindByName(column = "stock")
        @NotNull
        @Min(0)
        private Integer stock;

        @CsvBindByName(column = "category_id")
        @NotNull
        private Long categoryId;
}
