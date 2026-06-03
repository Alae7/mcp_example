package com.adaptive.productservice.mapper;

import com.adaptive.productservice.dto.ProductRequestDto;
import com.adaptive.productservice.dto.ProductResponseDto;
import com.adaptive.productservice.entity.Product;

import java.util.List;

public interface ProductMapper {

    Product toEntity(ProductRequestDto productRequestDto);

    ProductResponseDto toResponseDto(Product product);

    List<ProductResponseDto> toResponseDto(List<Product> products);

}
