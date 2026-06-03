package com.adaptive.productservice.mapper;

import com.adaptive.productservice.dto.ProductRequestDto;
import com.adaptive.productservice.dto.ProductResponseDto;
import com.adaptive.productservice.entity.Product;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ProductMapperImplTest {


    private final ProductMapperImpl mapper = new ProductMapperImpl();

    // ---------------- TEST: DTO -> ENTITY ----------------
    @Test
    void testToEntity() {

        // 👇 mock data (inside test)
        ProductRequestDto dto = new ProductRequestDto();
        dto.setName("iPhone 13");
        dto.setCategory("electronics");
        dto.setColor("black");
        dto.setSize("M");
        dto.setStock(10);
        dto.setPrice(999.99);
        dto.setType("phone");
        dto.setDescription("smartphone");

        // 👇 call mapper
        Product product = mapper.toEntity(dto);

        // 👇 assertions
        assertNotNull(product);
        assertEquals("iPhone 13", product.getName());
        assertEquals("black", product.getColor());
        assertEquals(999.99, product.getPrice());
    }

    // ---------------- TEST: ENTITY -> DTO ----------------
    @Test
    void testToResponseDto() {

        // 👇 mock data
        Product product = new Product();
        product.setId(1L);
        product.setName("iPhone 13");
        product.setColor("black");
        product.setPrice(999.99);

        // 👇 call mapper
        ProductResponseDto dto = mapper.toResponseDto(product);

        // 👇 assertions
        assertNotNull(dto);
        assertEquals(1L, dto.getProductId());
        assertEquals("iPhone 13", dto.getName());
    }

    // ---------------- TEST: LIST ----------------
    @Test
    void testListMapping() {

        // 👇 mock data
        Product product = new Product();
        product.setId(1L);
        product.setName("iPhone 13");

        List<Product> products = List.of(product);

        // 👇 call mapper
        List<ProductResponseDto> result = mapper.toResponseDto(products);

        // 👇 assertions
        assertEquals(1, result.size());
    }

}
