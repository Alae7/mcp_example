package com.adaptive.productservice.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
@ToString
public class ProductRequestDto {

    private String name;

    private String description;

    private String category;

    private int stock;

    private double price;

    private String type;

    private String color;

    private String size;

}
