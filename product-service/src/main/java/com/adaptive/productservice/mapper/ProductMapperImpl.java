package com.adaptive.productservice.mapper;

import com.adaptive.productservice.dto.ProductRequestDto;
import com.adaptive.productservice.dto.ProductResponseDto;
import com.adaptive.productservice.entity.Product;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ProductMapperImpl implements ProductMapper {

    @Override
    public Product toEntity(ProductRequestDto productRequestDto) {

        Product product = new Product();

        product.setName(productRequestDto.getName());
        product.setColor(productRequestDto.getColor());
        product.setSize(productRequestDto.getSize());
        product.setPrice(productRequestDto.getPrice());
        product.setCategory(productRequestDto.getCategory());
        product.setDescription(productRequestDto.getDescription());
        product.setType(productRequestDto.getType());
        product.setStock(productRequestDto.getStock());

        return product;
    }

    @Override
    public ProductResponseDto toResponseDto(Product product) {

        ProductResponseDto productResponseDto = new ProductResponseDto();

        productResponseDto.setProductId(product.getId());
        productResponseDto.setName(product.getName());
        productResponseDto.setColor(product.getColor());
        productResponseDto.setSize(product.getSize());
        productResponseDto.setPrice(product.getPrice());
        productResponseDto.setCategory(product.getCategory());
        productResponseDto.setDescription(product.getDescription());
        productResponseDto.setType(product.getType());
        productResponseDto.setStock(product.getStock());

        return productResponseDto;
    }

    @Override
    public List<ProductResponseDto> toResponseDto(List<Product> products) {


        List<ProductResponseDto> productResponseDtos = new ArrayList<>();

        for (Product product : products) {
            productResponseDtos.add(toResponseDto(product));
        }

        return productResponseDtos;
    }
}
