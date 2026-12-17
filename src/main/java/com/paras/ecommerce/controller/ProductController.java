package com.paras.ecommerce.controller;

import com.opencsv.bean.CsvToBeanBuilder;
import com.paras.ecommerce.dtos.ProductCSVDto;
import com.paras.ecommerce.dtos.ProductDto;
import com.paras.ecommerce.entity.Product;
import com.paras.ecommerce.services.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.List;

@RestController
@RequestMapping(path = "/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;
    private final ModelMapper modelMapper;

    @GetMapping(path = "/health")
    public String health() {
        log.info("Checking health");
        return "health";
    }

    @GetMapping("/get-all-products")
    public ResponseEntity<List<Product>> getAllProducts() {
        log.info("Getting all products");
        List<Product> products = productService.getAllProducts();
        return ResponseEntity.ok().body(products);
    }

    @PostMapping("/add")
    public ResponseEntity<ProductDto> addProduct
            (@RequestBody ProductDto product) {
        Product savedProduct = productService.save(product);
        return ResponseEntity.ok(modelMapper.map(product, ProductDto.class));
//        return ResponseEntity.ok(savedProduct);
    }


    @PutMapping("/update/{id}")
    public ResponseEntity<ProductDto> updateProduct
            (@PathVariable Long id, @RequestBody ProductDto product) {
        Product updatedProduct = productService.update(id,product);
        return ResponseEntity.ok(modelMapper.map(product, ProductDto.class));
    }

    @PutMapping("/delete/{id}")
    public ResponseEntity<Product> deleteProduct
            (@PathVariable Long id) {
        Product deletedProduct = productService.delete(id);
        return ResponseEntity.ok(deletedProduct);
    }

    @PostMapping("/upload")
    public ResponseEntity<List<ProductCSVDto>> uploadCsv(@RequestParam("file") MultipartFile file)
            throws Exception {

        return ResponseEntity.ok().body(productService.uploadProducts(file));
    }
}
