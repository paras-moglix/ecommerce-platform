package com.paras.ecommerce.dtos;

import com.opencsv.bean.CsvBindByName;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NegativeOrZero;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NonNull;

@Data
public class ProductCSVDto {

        @CsvBindByName(column = "productCode")
        @NotBlank(message = "Product code cant be null")
        private String productCode;

        @CsvBindByName(column = "name")
        @NotBlank(message = "Name can not be null")
        private String name;

        @CsvBindByName(column = "description")
        private String description;

        @CsvBindByName(column = "price")
        @Min(1)
        private Integer price;

        @CsvBindByName(column = "stock")
        private Integer stock;

}
