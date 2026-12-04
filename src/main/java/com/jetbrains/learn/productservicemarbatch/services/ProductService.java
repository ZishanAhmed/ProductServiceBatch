package com.jetbrains.learn.productservicemarbatch.services;

import com.jetbrains.learn.productservicemarbatch.models.Product;

import java.util.List;

public interface ProductService {

    Product getProductById(Long id);

    List<Product> getAllProduct();

    Product replaceProduct(Long id, Product product);
}
