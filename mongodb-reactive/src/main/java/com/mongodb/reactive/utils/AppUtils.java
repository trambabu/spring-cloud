package com.mongodb.reactive.utils;

import org.springframework.beans.BeanUtils;

import com.mongodb.reactive.dto.ProductDto;
import com.mongodb.reactive.model.Product;

import reactor.core.publisher.Mono;

public class AppUtils {


    public static ProductDto entityToDto(Product product) {
        ProductDto productDto = new ProductDto();
        BeanUtils.copyProperties(product, productDto);
        return productDto;
    }

    public static Product dtoToEntity(ProductDto productDto) {
        Product product = new Product();
        BeanUtils.copyProperties(productDto, product);
        return product;
    }
    
    public static Product dtoToEntity(Mono<ProductDto> productDtoMono) {
        Product product = new Product();
        BeanUtils.copyProperties(productDtoMono, product);
        return product;
    }
}
