package com.adaptive.productservice.repository;

import com.adaptive.productservice.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {

    Product findByName(String name);

    List<Product> findByCategory(String category);

    List<Product> findByCategoryAndName(String category,String name);

    List<Product> findByNameAndColor(String name,String color);

    List<Product> findByNameAndColorAndModel(String name,String color,String model);

    List<Product> findByNameAndModel(String name,String model);


}
