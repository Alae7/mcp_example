package com.adaptive.productservice.services;

import com.adaptive.productservice.dto.ProductRequestDto;
import com.adaptive.productservice.dto.ProductResponseDto;
import com.adaptive.productservice.entity.Product;
import com.adaptive.productservice.mapper.ProductMapper;
import com.adaptive.productservice.repository.ProductRepository;
import org.springaicommunity.mcp.annotation.McpTool;
import org.springaicommunity.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServicesImpl implements ProductServices {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public ProductServicesImpl(ProductRepository productRepository , ProductMapper productMapper) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    @Override
    public ProductResponseDto getProduct(Long id) {
        return productMapper.toResponseDto(productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found with id: " + id)));
    }

    @Override
    @McpTool(description = "Retrieve detailed information about a product using its exact name. Use this tool when the customer provides a specific product name and wants details such as price, availability, specifications, or product link. If the product is not found or out of stock, politely inform the user and suggest similar alternatives." )
    public ProductResponseDto getProductByName(@McpToolParam(description = "The exact or most specific name of the product the customer is looking for, such as a brand name and model (e.g., 'iPhone 13 Pro', 'Samsung Galaxy S22', 'Sony WH-1000XM5').") String name) {

        return productMapper.toResponseDto(productRepository.findByName(name));
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {

        return productMapper.toResponseDto(productRepository.findAll());
    }

    @Override
    @McpTool(description = " Retrieve a list of available products belonging to a specific category. Use this tool when the customer asks to browse, explore, or discover products within a given category such as electronics, food, home appliances, gaming, fashion, or similar. Return only products that are currently available in stock. ")
    public List<ProductResponseDto> getProductsByCategory(@McpToolParam(description = " The product category to search in, such as electronics, food, home appliances, gaming, smartphones, fashion, or similar. ") String category) {
        return productMapper.toResponseDto(productRepository.findByCategory(category));
    }


    @Override
    public ProductResponseDto createProduct(ProductRequestDto productRequestDto) {

        Product product = productMapper.toEntity(productRequestDto);

        Product savedProduct = productRepository.save(product);

        return productMapper.toResponseDto(savedProduct);
    }

    @Override
    @McpTool(description = "Search for products by combining a product category and a product name. Use this tool when the customer specifies both a category and a product name to narrow down search results and improve accuracy.")
    public List<ProductResponseDto> getByCategoryAndName(@McpToolParam(description = "The product category to search in, such as electronics, gaming, food, home appliances, smartphones, fashion, or similar.") String category,  @McpToolParam(description = "The product name or keyword provided by the customer, such as a brand or model name.") String name) {
        return productMapper.toResponseDto(productRepository.findByCategoryAndName(category,name));
    }

    @Override
    @McpTool(description = "Search for products using the product name and a specific color. Use this tool when the customer specifies both a product name and a desired color.")
    public List<ProductResponseDto> getByNameAndColor(@McpToolParam(description = "The product name or keyword provided by the customer, such as a brand or model name.") String name, @McpToolParam(description = "The desired product color specified by the customer, such as black, white, red, blue, or similar.") String color) {
        return productMapper.toResponseDto(productRepository.findByNameAndColor(name,color));
    }

    @Override
    @McpTool(description = "Search for products using a precise combination of product name, color, and model. Use this tool when the customer provides very specific product details to retrieve the most accurate match.")
    public List<ProductResponseDto> getByNameAndColorAndModel(@McpToolParam(description = "The product name or brand provided by the customer.") String name, @McpToolParam(description = "The desired product color specified by the customer.") String color, @McpToolParam(description = "The exact model or variant of the product, such as 'Pro', 'Pro Max', 'Ultra', or similar.") String model) {
        return productMapper.toResponseDto(productRepository.findByNameAndColorAndModel(name,color,model));
    }

    @Override
    @McpTool(description = "Search for products using the product name and a specific model. Use this tool when the customer provides a product name along with its model or variant.")
    public List<ProductResponseDto> getByNameAndModel(@McpToolParam(description = "The product name or brand provided by the customer.") String name, @McpToolParam(description = "The exact product model or variant, such as 'Pro', 'Ultra', 'Max', or similar.") String model) {
        return productMapper.toResponseDto(productRepository.findByNameAndModel(name,model));
    }
}
