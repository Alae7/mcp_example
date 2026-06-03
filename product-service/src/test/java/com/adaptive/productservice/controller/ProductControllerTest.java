package com.adaptive.productservice.controller;

import com.adaptive.productservice.dto.ProductRequestDto;
import com.adaptive.productservice.dto.ProductResponseDto;
import com.adaptive.productservice.services.ProductServices;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @org.springframework.test.context.bean.override.mockito.MockitoBean
    private ProductServices productServices;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testCreateProduct() throws Exception {

        ProductRequestDto request = new ProductRequestDto();
        request.setName("iPhone 13");

        ProductResponseDto response = new ProductResponseDto();
        response.setProductId(1L);
        response.setName("iPhone 13");

        when(productServices.createProduct(any(ProductRequestDto.class)))
                .thenReturn(response);

        mockMvc.perform(post("/api/products")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("iPhone 13"));
    }

    @Test
    void testGetByName() throws Exception {

        ProductResponseDto dto = new ProductResponseDto();
        dto.setName("iPhone");

        when(productServices.getProductByName("iPhone")).thenReturn(dto);

        mockMvc.perform(get("/api/products/name/iPhone"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("iPhone"));
    }

    @Test
    void testGetByCategory() throws Exception {

        ProductResponseDto dto = new ProductResponseDto();
        dto.setName("iPhone");

        when(productServices.getProductsByCategory("electronics"))
                .thenReturn(List.of(dto));

        mockMvc.perform(get("/api/products/category/electronics"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("iPhone"));
    }

    @Test
    void testSearchByCategoryAndName() throws Exception {

        ProductResponseDto dto = new ProductResponseDto();
        dto.setName("iPhone");

        when(productServices.getByCategoryAndName("electronics", "iphone"))
                .thenReturn(List.of(dto));

        mockMvc.perform(get("/api/products/search")
                        .param("category", "electronics")
                        .param("name", "iphone"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("iPhone"));
    }

    @Test
    void testGetAllProducts() throws Exception {

        ProductResponseDto dto = new ProductResponseDto();
        dto.setName("iPhone");

        when(productServices.getAllProducts())
                .thenReturn(List.of(dto));

        mockMvc.perform(get("/api/products"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("iPhone"));
    }

    @Test
    void testGetProductById() throws Exception {

        ProductResponseDto dto = new ProductResponseDto();
        dto.setProductId(1L);
        dto.setName("iPhone");

        when(productServices.getProduct(1L)).thenReturn(dto);

        mockMvc.perform(get("/api/products/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.productId").value(1))
                .andExpect(jsonPath("$.name").value("iPhone"));
    }
}
