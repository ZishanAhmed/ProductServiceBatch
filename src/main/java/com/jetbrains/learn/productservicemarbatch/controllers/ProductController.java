package com.jetbrains.learn.productservicemarbatch.controllers;

import com.jetbrains.learn.productservicemarbatch.exceptions.ProductNotFoundException;
import com.jetbrains.learn.productservicemarbatch.models.Product;
import com.jetbrains.learn.productservicemarbatch.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

// This controller is going to host REST http endpoints
@RestController
@RequestMapping("/products")
public class ProductController {

    private ProductService productService;

    ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") Long id)
            throws ProductNotFoundException {
        Product product = productService.getProductById(id);
        if(product == null)
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        return new ResponseEntity<>(product, HttpStatus.OK);
    }

    @GetMapping()
    public List<Product> getAllProducts(){
        return productService.getAllProduct();
    }

    // create Product
    // delete product
    // update product
    // replace product

    @PutMapping("/{id}")
    public Product replaceProduct(@PathVariable("id") Long id,
                                  @RequestBody Product product){
        return productService.replaceProduct(id, product);
    }

}
