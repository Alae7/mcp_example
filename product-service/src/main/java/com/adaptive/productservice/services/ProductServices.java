package com.adaptive.productservice.services;

import com.adaptive.productservice.dto.ProductRequestDto;
import com.adaptive.productservice.dto.ProductResponseDto;

import java.util.List;

public interface ProductServices {

    ProductResponseDto getProduct(Long id);

    ProductResponseDto getProductByName(String name);

    List<ProductResponseDto> getAllProducts();

    List<ProductResponseDto> getProductsByCategory(String category);

    ProductResponseDto createProduct(ProductRequestDto product);


    List<ProductResponseDto> getByCategoryAndName(String category,String name);

    List<ProductResponseDto> getByNameAndColor(String name,String color);

    List<ProductResponseDto> getByNameAndColorAndModel(String name,String color,String model);

    List<ProductResponseDto> getByNameAndModel(String name,String model);

}
