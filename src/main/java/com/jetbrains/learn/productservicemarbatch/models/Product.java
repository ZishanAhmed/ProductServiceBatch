package com.jetbrains.learn.productservicemarbatch.models;

import lombok.Getter;
import lombok.Setter;

/**
 * The class {@code Product} represent the product entity
 * as per the prd for ecommerce project
 */
@Getter
@Setter
public class Product {
    private Long id;
    private String title;
    private String description;
    private double price;
    private String image;
    private Category category;
}
