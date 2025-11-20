package com.man.dto;

import lombok.*;

@NoArgsConstructor
@ToString
@AllArgsConstructor
@Getter
@Setter

public class ProductDto {
    private String name;
    private String type;
    private double incomingPrice;
    private double sellingPrice;
    private double mrp;
    private String description;
    private String brand;
    private int quantity;
    private String color;
    private double weight;
    private String manufDate;
    private String warranty;
    private boolean returnPolicy;
}

