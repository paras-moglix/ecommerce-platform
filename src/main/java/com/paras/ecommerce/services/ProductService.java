package com.paras.ecommerce.services;

import com.opencsv.bean.CsvToBeanBuilder;
import com.paras.ecommerce.Repositories.ProductRepo;
import com.paras.ecommerce.dtos.ProductCSVDto;
import com.paras.ecommerce.dtos.ProductDto;
import com.paras.ecommerce.entity.Product;
import com.paras.ecommerce.exception.DuplicateProductException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepo productRepo;
    private final ModelMapper modelMapper;

    public Product save(ProductDto product) {

        if (productRepo.findByProductCode(product.getProductCode()).isPresent()) {
            throw new DuplicateProductException(
                    "Product already exists with code: " + product.getProductCode()
            );
        }

        Product savedProduct = modelMapper.map(product, Product.class);
        savedProduct.setActive(true);

        return productRepo.save(savedProduct);
    }
    public Product update(Long id, ProductDto product) {

        Product oldProduct = productRepo.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "No product found with id " + id));

        if (!oldProduct.isActive()) {
            throw new RuntimeException("Product is inactive");
        }

        if (!oldProduct.getProductCode().equals(product.getProductCode())) {
            log.info("Can't change the product code");
            return oldProduct;
        }

        oldProduct.setName(product.getName());
        oldProduct.setDescription(product.getDescription());
        oldProduct.setPrice(product.getPrice());
        oldProduct.setStock(product.getStock());

        return productRepo.save(oldProduct);
    }

    public Product delete(Long id) {

        Product product = productRepo.findById(id).orElseThrow(() -> new RuntimeException(
                        "No product found with id " + id));
        if (!product.isActive()) {
            throw new RuntimeException("Product is already deleted");
        }
        product.setActive(false);

        return productRepo.save(product);
    }

    public List<Product> getAllProducts() {
        return  productRepo.findAll();
    }
    public List<ProductCSVDto> uploadProducts(MultipartFile file) throws IOException {

        try (Reader reader = new InputStreamReader(file.getInputStream())) {

            List<ProductCSVDto> productsCSVDto = (new CsvToBeanBuilder<ProductCSVDto>(reader)
                    .withType(ProductCSVDto.class)
                    .withIgnoreLeadingWhiteSpace(true)
                    .build()
                    .parse());
            List<Product> list = productsCSVDto.stream().map(productCSVDto ->  modelMapper.map(productCSVDto, Product.class)).toList();
            productRepo.saveAll(list);
            return productsCSVDto;
        }
        catch (Exception e) {
            throw new IOException(e);
        }

    }
}

