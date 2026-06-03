package com.adaptive.productservice.services;

import com.adaptive.productservice.dto.ProductRequestDto;
import com.adaptive.productservice.dto.ProductResponseDto;
import com.adaptive.productservice.entity.Product;
import com.adaptive.productservice.mapper.ProductMapper;
import com.adaptive.productservice.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServicesImplTest {

    @Mock
    private ProductRepository productRepository;

    @Mock
    private ProductMapper productMapper;

    @InjectMocks
    private ProductServicesImpl productServices;

    // ---------------- TEST 1: getProductByName ----------------

    @Test
    void testGetProductByName() {

        Product product = new Product();
        product.setId(1L);
        product.setName("iPhone 13");

        ProductResponseDto dto = new ProductResponseDto();
        dto.setProductId(1L);
        dto.setName("iPhone 13");

        when(productRepository.findByName("iPhone 13")).thenReturn(product);
        when(productMapper.toResponseDto(product)).thenReturn(dto);

        ProductResponseDto result = productServices.getProductByName("iPhone 13");

        assertNotNull(result);
        assertEquals("iPhone 13", result.getName());

        verify(productRepository).findByName("iPhone 13");
        verify(productMapper).toResponseDto(product);
    }

    // ---------------- TEST 2: getProductsByCategory ----------------
    @Test
    void testGetProductsByCategory() {

        List<Product> products = List.of(new Product());
        List<ProductResponseDto> dtos = List.of(new ProductResponseDto());

        when(productRepository.findByCategory("electronics")).thenReturn(products);
        when(productMapper.toResponseDto(products)).thenReturn(dtos);

        List<ProductResponseDto> result =
                productServices.getProductsByCategory("electronics");

        assertEquals(1, result.size());
        verify(productRepository).findByCategory("electronics");
        verify(productMapper).toResponseDto(products);
    }

    // ---------------- TEST 3: getByCategoryAndName ----------------
    @Test
    void testGetByCategoryAndName() {

        List<Product> products = List.of(new Product());
        List<ProductResponseDto> dtos = List.of(new ProductResponseDto());

        when(productRepository.findByCategoryAndName("electronics", "iphone"))
                .thenReturn(products);

        when(productMapper.toResponseDto(products)).thenReturn(dtos);

        List<ProductResponseDto> result =
                productServices.getByCategoryAndName("electronics", "iphone");

        assertFalse(result.isEmpty());
    }

    // ---------------- TEST 4: getByNameAndColor ----------------
    @Test
    void testGetByNameAndColor() {

        List<Product> products = List.of(new Product());
        List<ProductResponseDto> dtos = List.of(new ProductResponseDto());

        when(productRepository.findByNameAndColor("iphone", "black"))
                .thenReturn(products);

        when(productMapper.toResponseDto(products)).thenReturn(dtos);

        List<ProductResponseDto> result =
                productServices.getByNameAndColor("iphone", "black");

        assertEquals(1, result.size());
    }

    // ---------------- TEST 5: getByNameAndModel ----------------
    @Test
    void testGetByNameAndModel() {

        List<Product> products = List.of(new Product());
        List<ProductResponseDto> dtos = List.of(new ProductResponseDto());

        when(productRepository.findByNameAndModel("iphone", "pro"))
                .thenReturn(products);

        when(productMapper.toResponseDto(products)).thenReturn(dtos);

        List<ProductResponseDto> result =
                productServices.getByNameAndModel("iphone", "pro");

        assertEquals(1, result.size());
    }

    // ---------------- TEST 6: getByNameAndColorAndModel ----------------
    @Test
    void testGetByNameColorAndModel() {

        List<Product> products = List.of(new Product());
        List<ProductResponseDto> dtos = List.of(new ProductResponseDto());

        when(productRepository.findByNameAndColorAndModel("iphone", "black", "pro"))
                .thenReturn(products);

        when(productMapper.toResponseDto(products)).thenReturn(dtos);

        List<ProductResponseDto> result =
                productServices.getByNameAndColorAndModel("iphone", "black", "pro");

        assertEquals(1, result.size());
    }

    // ---------------- TEST 7: CreateProduct ----------------

    @Test
    void testCreateProduct() {

        ProductRequestDto request = new ProductRequestDto();
        request.setName("iPhone 13");
        request.setCategory("electronics");
        request.setColor("black");
        request.setPrice(999.99);

        Product product = new Product();
        product.setId(1L);
        product.setName("iPhone 13");

        ProductResponseDto response = new ProductResponseDto();
        response.setProductId(1L);
        response.setName("iPhone 13");

        when(productMapper.toEntity(request)).thenReturn(product);
        when(productRepository.save(product)).thenReturn(product);
        when(productMapper.toResponseDto(product)).thenReturn(response);

        ProductResponseDto result = productServices.createProduct(request);

        assertNotNull(result);
        assertEquals("iPhone 13", result.getName());

        verify(productRepository).save(product);
    }


    // ---------------- TEST 8: GetAllProducts ----------------

    @Test
    void testGetAllProducts() {

        // mock data
        List<Product> products = List.of(
                new Product(),
                new Product()
        );

        List<ProductResponseDto> dtos = List.of(
                new ProductResponseDto(),
                new ProductResponseDto()
        );

        // mocks
        when(productRepository.findAll()).thenReturn(products);
        when(productMapper.toResponseDto(products)).thenReturn(dtos);

        // call service
        List<ProductResponseDto> result = productServices.getAllProducts();

        // assertions
        assertNotNull(result);
        assertEquals(2, result.size());

        verify(productRepository).findAll();
        verify(productMapper).toResponseDto(products);
    }

    // ---------------- TEST 9: GetProductById ----------------

    @Test
    void testGetProductById() {

        // mock entity
        Product product = new Product();
        product.setId(1L);
        product.setName("iPhone 13");

        // mock dto
        ProductResponseDto dto = new ProductResponseDto();
        dto.setProductId(1L);
        dto.setName("iPhone 13");

        // mocks
        when(productRepository.findById(1L)).thenReturn(java.util.Optional.of(product));
        when(productMapper.toResponseDto(product)).thenReturn(dto);

        // call service
        ProductResponseDto result = productServices.getProduct(1L);

        // assertions
        assertNotNull(result);
        assertEquals(1L, result.getProductId());
        assertEquals("iPhone 13", result.getName());

        verify(productRepository).findById(1L);
        verify(productMapper).toResponseDto(product);
    }


    // ---------------- TEST 10: GetProductNotFound ----------------

    @Test
    void testGetProductNotFound() {

        when(productRepository.findById(1L)).thenReturn(java.util.Optional.empty());

        RuntimeException exception = assertThrows(RuntimeException.class, () -> {
            productServices.getProduct(1L);
        });

        assertTrue(exception.getMessage().contains("Product not found"));
    }




}
